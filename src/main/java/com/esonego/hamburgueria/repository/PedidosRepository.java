package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.PedidosModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface PedidosRepository extends JpaRepository<PedidosModel, Integer> {

    List<PedidosModel> findByClienteId(Integer clienteId);

    List<PedidosModel> findByDataPedidoGreaterThanEqualAndDataPedidoLessThan(Date inicio, Date fim);

    List<PedidosModel> findByClienteIdAndDataPedidoGreaterThanEqualAndDataPedidoLessThan(Integer clienteId, Date inicio, Date fim);
}