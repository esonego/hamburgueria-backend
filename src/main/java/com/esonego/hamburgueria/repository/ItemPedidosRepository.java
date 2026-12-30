package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.ItemPedidosModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemPedidosRepository extends JpaRepository<ItemPedidosModel, Integer> {

    List<ItemPedidosModel> findByPedidoId(Integer pedidoId);

    List<ItemPedidosModel> findByLancheId(Integer lancheId);

    List<ItemPedidosModel> findByPedidoIdAndLancheId(Integer pedidoId, Integer lancheId);
}