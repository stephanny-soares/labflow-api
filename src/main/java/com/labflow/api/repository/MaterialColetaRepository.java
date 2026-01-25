package com.labflow.api.repository;

import com.labflow.api.model.MaterialColeta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MaterialColetaRepository extends JpaRepository<MaterialColeta, Long> {
    List<MaterialColeta> findByAtivoTrue();
}