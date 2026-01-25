package com.labflow.api.service;

import com.labflow.api.model.Paciente;
import com.labflow.api.repository.PacienteRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import com.labflow.api.dto.PacienteDTO;

@Service
@RequiredArgsConstructor
public class PacienteService {
    private final PacienteRepository pacienteRepository;

    @Transactional
    public Paciente salvar(PacienteDTO dto) {
        Paciente paciente = Paciente.builder()
                .nome(dto.getNome())
                .cpfOuId(dto.getCpfOuId())
                .dataNascimento(dto.getDataNascimento())
                .sexo(dto.getSexo())
                .build();

        return pacienteRepository.save(paciente);
    }

    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }

    public Paciente buscarPorId(Long id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Paciente com ID " + id + " não encontrado"));
    }

    @Transactional
    public Paciente atualizar(Long id, Paciente dadosNovos) {
        Paciente pacienteExistente = buscarPorId(id);
        BeanUtils.copyProperties(dadosNovos, pacienteExistente, "id");
        return pacienteRepository.save(pacienteExistente);
    }

    @Transactional
    public void deletar(Long id) {
        if (!pacienteRepository.existsById(id)) {
            throw new EntityNotFoundException("Não é possível deletar: Paciente não encontrado");
        }
        pacienteRepository.deleteById(id);
    }
}