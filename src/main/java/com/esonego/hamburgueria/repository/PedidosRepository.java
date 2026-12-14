package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.PedidosModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidosRepository extends JpaRepository<PedidosModel, Integer> {
}