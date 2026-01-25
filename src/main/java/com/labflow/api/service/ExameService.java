package com.labflow.api.service;

import com.labflow.api.dto.ExameDTO;
import com.labflow.api.model.Exame;
import com.labflow.api.repository.ExameRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExameService {

    private final ExameRepository exameRepository;

    @Transactional
    public Exame criar(ExameDTO dto) {
        Exame exame = new Exame();
        BeanUtils.copyProperties(dto, exame);
        exame.setAtivo(true); // Garante que nasce ativo
        return exameRepository.save(exame);
    }

    @Transactional(readOnly = true)
    public Exame buscarPorId(Long id) {
        return exameRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Exame ID " + id + " não encontrado"));
    }

    @Transactional(readOnly = true)
    public List<Exame> listar() {
        return exameRepository.findAll().stream()
                .filter(Exame::isAtivo)
                .toList();
    }

    @Transactional
    public Exame atualizar(Long id, ExameDTO dto) {
        Exame exame = buscarPorId(id);
        BeanUtils.copyProperties(dto, exame, "id");
        return exameRepository.save(exame);
    }

    @Transactional
    public void deletar(Long id) {
        Exame exame = buscarPorId(id);
        exame.setAtivo(false); // Soft delete
        exameRepository.save(exame);
    }
}