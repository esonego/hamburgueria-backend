package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.LanchesModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LanchesRepository extends JpaRepository<LanchesModel, Integer> {
}