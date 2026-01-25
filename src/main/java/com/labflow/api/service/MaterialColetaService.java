package com.labflow.api.service;

import com.labflow.api.dto.MaterialColetaDTO;
import com.labflow.api.model.MaterialColeta;
import com.labflow.api.repository.MaterialColetaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaterialColetaService {

    private final MaterialColetaRepository repository;

    @Transactional
    public MaterialColeta criar(MaterialColetaDTO dto) {
        MaterialColeta material = new MaterialColeta();
        BeanUtils.copyProperties(dto, material);
        return repository.save(material);
    }

    @Transactional(readOnly = true)
    public List<MaterialColeta> listarAtivos() {
        return repository.findByAtivoTrue();
    }

    @Transactional(readOnly = true)
    public MaterialColeta buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Material de coleta não encontrado com ID: " + id));
    }

    @Transactional
    public MaterialColeta atualizar(Long id, MaterialColetaDTO dto) {
        MaterialColeta material = buscarPorId(id);
        BeanUtils.copyProperties(dto, material, "id");
        return repository.save(material);
    }

    @Transactional
    public void deletar(Long id) {
        MaterialColeta material = buscarPorId(id);
        material.setAtivo(false); // Soft Delete
        repository.save(material);
    }
}