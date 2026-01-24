package com.labflow.api.repository;

import com.labflow.api.model.ExameMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExameMaterialRepository extends JpaRepository<ExameMaterial, Long> {
}