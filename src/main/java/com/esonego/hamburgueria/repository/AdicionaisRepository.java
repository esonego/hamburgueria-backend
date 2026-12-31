package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.AdicionaisModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AdicionaisRepository extends JpaRepository<AdicionaisModel, Integer> {

    @Query("select a from AdicionaisModel a where a.lanche is null or a.lanche.id = :lancheId")
    List<AdicionaisModel> findDisponiveis(@Param("lancheId") Integer lancheId);
}
