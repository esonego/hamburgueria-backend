package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.IngredientesModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IngredientesRepository extends JpaRepository<IngredientesModel, Integer> {

    List<IngredientesModel> findByLancheId(Integer lancheId);

    List<IngredientesModel> findByIngredientesContainingIgnoreCase(String ingredientes);

    List<IngredientesModel> findByLancheIdAndIngredientesContainingIgnoreCase(Integer lancheId, String ingredientes);
}