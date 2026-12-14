package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.ItemPedidosModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemPedidosRepository extends JpaRepository<ItemPedidosModel, Integer> {
}