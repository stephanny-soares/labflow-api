package com.labflow.api.repository;

import com.labflow.api.model.ItemMaterialUsado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemMaterialUsadoRepository extends JpaRepository<ItemMaterialUsado, Long> {
}