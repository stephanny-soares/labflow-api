package com.labflow.api.service;

import com.labflow.api.dto.AtendimentoDTO;
import com.labflow.api.dto.MapaColetaDTO;
import com.labflow.api.dto.RegistroColetaDTO;
import com.labflow.api.model.Atendimento;
import com.labflow.api.model.Exame;
import com.labflow.api.model.ItemAtendimento;
import com.labflow.api.model.Paciente;
import com.labflow.api.model.enums.StatusAtendimento;
import com.labflow.api.model.enums.StatusItem;
import com.labflow.api.repository.AtendimentoRepository;
import com.labflow.api.repository.ExameRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AtendimentoService {

    private final AtendimentoRepository atendimentoRepository;
    private final PacienteService pacienteService;
    private final ExameService exameService;
    private final ExameRepository exameRepository;

    @Transactional
    public Atendimento criar(AtendimentoDTO dto) {
        Paciente paciente = pacienteService.buscarPorId(dto.pacienteId());

        Atendimento atendimento = new Atendimento();
        atendimento.setPaciente(paciente);
        atendimento.setStatusAtendimento(StatusAtendimento.AGENDADO);
        atendimento.setDataHora(LocalDateTime.now());

        List<ItemAtendimento> itens = new ArrayList<>();

        if (dto.examesIds() != null) {
            dto.examesIds().forEach(id -> {
                Exame exame = exameService.buscarPorId(id);
                itens.add(gerarItemComValidacao(atendimento, exame));
            });
        }

        if (dto.mnemonicos() != null) {
            dto.mnemonicos().forEach(mne -> {
                Exame exame = exameRepository.findByMnemonico(mne.toUpperCase())
                        .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Mnemônico não encontrado: " + mne));
                itens.add(gerarItemComValidacao(atendimento, exame));
            });
        }

        atendimento.setItens(itens);
        return atendimentoRepository.save(atendimento);
    }

    private ItemAtendimento gerarItemComValidacao(Atendimento atendimento, Exame exame) {
        String obs = null;
        if (exame.getTempoJejumHoras() != null && exame.getTempoJejumHoras() > 0) {
            obs = "ATENÇÃO: Este exame exige jejum de " + exame.getTempoJejumHoras() + " horas.";
        }

        return ItemAtendimento.builder()
                .atendimento(atendimento)
                .exame(exame)
                .statusItem(StatusItem.PENDENTE)
                .observacaoTecnica(obs)
                .build();
    }

    @Transactional(readOnly = true)
    public MapaColetaDTO gerarMapaColeta(Long atendimentoId) {
        Atendimento atendimento = buscarPorId(atendimentoId);

        Map<String, List<String>> agrupadoPorTubo = atendimento.getItens().stream()
                .collect(Collectors.groupingBy(
                        item -> (item.getExame().getMaterial() != null)
                                ? item.getExame().getMaterial().getNome()
                                : "Material não definido",
                        Collectors.mapping(item -> item.getExame().getNome(), Collectors.toList())
                ));

        return new MapaColetaDTO(atendimento.getId(), atendimento.getPaciente().getNome(), agrupadoPorTubo);
    }

    @Transactional(readOnly = true)
    public List<Atendimento> listarTodos() {
        return atendimentoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Atendimento buscarPorId(Long id) {
        return atendimentoRepository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Atendimento #" + id + " não encontrado"));
    }

    @Transactional(readOnly = true)
    public List<ItemAtendimento> listarItensParaColeta(Long atendimentoId) {
        Atendimento atendimento = buscarPorId(atendimentoId);
        return atendimento.getItens().stream()
                .filter(item -> item.getStatusItem() == StatusItem.PENDENTE)
                .sorted(Comparator.comparing(item -> item.getExame().getPrioridadeColeta()))
                .collect(Collectors.toList());
    }

    @Transactional
    public void registrarColeta(Long atendimentoId, RegistroColetaDTO dto) {
        Atendimento atendimento = buscarPorId(atendimentoId);

        atendimento.getItens().stream()
                .filter(item -> dto.itensIds().contains(item.getId()))
                .forEach(item -> {
                    item.setStatusItem(StatusItem.COLETADO);
                    item.setDataHoraColeta(LocalDateTime.now());

                    if (dto.ocorrencia() != null && !dto.ocorrencia().isBlank()) {
                        String antigaObs = item.getObservacaoTecnica() != null ? item.getObservacaoTecnica() : "";
                        item.setObservacaoTecnica(antigaObs + " | OCORRÊNCIA NA COLETA: " + dto.ocorrencia());
                    }
                });

        atendimentoRepository.save(atendimento);
    }
}