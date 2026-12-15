package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.IngredientesModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IngredientesRepository extends JpaRepository<IngredientesModel, Integer> {
}