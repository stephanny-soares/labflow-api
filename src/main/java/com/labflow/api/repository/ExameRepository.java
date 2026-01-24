package com.labflow.api.repository;

import com.labflow.api.model.Exame;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ExameRepository extends JpaRepository<Exame, Long> {
    // Método necessário para encontrar o exame pelo mnemônico (ex: HEMO)
    Optional<Exame> findByMnemonico(String mnemonico);
}