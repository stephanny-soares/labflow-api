package com.labflow.api.repository;

import com.labflow.api.model.ItemAtendimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemAtendimentoRepository extends JpaRepository<ItemAtendimento, Long> {
}