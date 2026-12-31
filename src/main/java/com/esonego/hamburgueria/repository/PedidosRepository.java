package com.esonego.hamburgueria.repository;

import com.esonego.hamburgueria.model.PedidosModel;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface PedidosRepository extends JpaRepository<PedidosModel, Integer> {

    List<PedidosModel> findByClienteId(Integer clienteId);

    List<PedidosModel> findByDataPedidoGreaterThanEqualAndDataPedidoLessThan(Date inicio, Date fim);

    List<PedidosModel> findByClienteIdAndDataPedidoGreaterThanEqualAndDataPedidoLessThan(Integer clienteId, Date inicio, Date fim);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from PedidosModel p where p.id = :id")
    Optional<PedidosModel> buscarParaAlterar(@Param("id") Integer id);
}
