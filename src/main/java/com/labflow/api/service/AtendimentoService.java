package com.labflow.api.service;

import com.labflow.api.dto.AtendimentoDTO;
import com.labflow.api.dto.MapaColetaDTO;
import com.labflow.api.model.Atendimento;
import com.labflow.api.model.Exame;
import com.labflow.api.model.ItemAtendimento;
import com.labflow.api.model.Paciente;
import com.labflow.api.model.enums.StatusAtendimento;
import com.labflow.api.model.enums.StatusItem;
import com.labflow.api.repository.AtendimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AtendimentoService {

    private final AtendimentoRepository atendimentoRepository;
    private final PacienteService pacienteService;
    private final ExameService exameService;

    @Transactional
    public Atendimento criar(AtendimentoDTO dto) {
        Paciente paciente = pacienteService.buscarPorId(dto.pacienteId());

        Atendimento atendimento = new Atendimento();
        atendimento.setPaciente(paciente);
        atendimento.setStatusAtendimento(StatusAtendimento.AGENDADO);

        List<ItemAtendimento> itens = dto.examesIds().stream().map(exameId -> {
            Exame exame = exameService.buscarPorId(exameId);
            return ItemAtendimento.builder()
                    .atendimento(atendimento)
                    .exame(exame)
                    .statusItem(StatusItem.PENDENTE)
                    .build();
        }).collect(Collectors.toList());

        atendimento.setItens(itens);
        return atendimentoRepository.save(atendimento);
    }

    @Transactional(readOnly = true)
    public MapaColetaDTO gerarMapaColeta(Long atendimentoId) {
        Atendimento atendimento = atendimentoRepository.findById(atendimentoId)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Atendimento não encontrado"));

        Map<String, List<String>> agrupadoPorTubo = atendimento.getItens().stream()
                .collect(Collectors.groupingBy(
                        item -> {
                            if (item.getExame().getMaterial() != null) {
                                return item.getExame().getMaterial().getNome();
                            }
                            return "Material não definido";
                        },
                        Collectors.mapping(item -> item.getExame().getNome(), Collectors.toList())
                ));

        return new MapaColetaDTO(
                atendimento.getId(),
                atendimento.getPaciente().getNome(),
                agrupadoPorTubo
        );
    }

    @Transactional(readOnly = true)
    public List<Atendimento> listarTodos() {
        return atendimentoRepository.findAll();
    }
}