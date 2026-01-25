package com.labflow.api.repository;

import com.labflow.api.model.MaterialColeta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;


@Repository
public interface MaterialColetaRepository extends JpaRepository<MaterialColeta, Long> {
    Optional<MaterialColeta> findByNome(String nome);
    List<MaterialColeta> findByAtivoTrue();
}