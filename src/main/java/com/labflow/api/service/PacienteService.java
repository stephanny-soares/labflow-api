package com.labflow.api.service;

import com.labflow.api.model.Paciente;
import com.labflow.api.repository.PacienteRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PacienteService {
    private final PacienteRepository pacienteRepository;

    @Transactional
    public Paciente salvar(Paciente paciente) {
        // Exemplo de regra: verificar se já existe o CPF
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
        // Copia os dados, mas ignora o ID para não sobrescrever a chave primária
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