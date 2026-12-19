package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.PedidosRequestDto;
import com.esonego.hamburgueria.dto.PedidosResponseDto;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.PedidosModel;
import com.esonego.hamburgueria.repository.PedidosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidosService {

    private final PedidosRepository pedidosRepository;

    public PedidosService(PedidosRepository pedidosRepository) {
        this.pedidosRepository = pedidosRepository;
    }

    public List<PedidosResponseDto> getPedidos() {
        return pedidosRepository.findAll()
                .stream()
                .map(pedido -> {
                    PedidosResponseDto dto = new PedidosResponseDto();
                    dto.setCliente(pedido.getCliente());
                    dto.setDataPedido(pedido.getDataPedido());
                    dto.setId(pedido.getId());
                    return dto;
                })
                .toList();
    }

    public PedidosResponseDto getPedidosId(Integer id) {
        return pedidosRepository.findById(id)
                .map(pedido -> {
                    PedidosResponseDto dto = new PedidosResponseDto();
                    dto.setCliente(pedido.getCliente());
                    dto.setDataPedido(pedido.getDataPedido());
                    dto.setId(pedido.getId());
                    return dto;
                })
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado."));
    }

    public PedidosResponseDto postPedidos(PedidosRequestDto pedido) {
        PedidosModel model = new PedidosModel();

        model.setCliente(pedido.getCliente());

        PedidosModel salvo = pedidosRepository.save(model);
        PedidosResponseDto dto = new PedidosResponseDto();

        dto.setCliente(salvo.getCliente());

        return dto;
    }

    public PedidosResponseDto putPedidos(Integer id, PedidosRequestDto pedido) {
        PedidosModel model = pedidosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado."));

        model.setCliente(pedido.getCliente());
        PedidosModel salvo = pedidosRepository.save(model);
        PedidosResponseDto dto = new PedidosResponseDto();

        dto.setCliente(salvo.getCliente());
        dto.setId(salvo.getId());
        dto.setDataPedido(salvo.getDataPedido());

        return dto;
    }

    public void deletePedidos(Integer id) {

        if(!pedidosRepository.existsById(id)) {
            throw new ResourceNotFoundException("Pedido não encontrado.");
        }

        pedidosRepository.deleteById(id);
    }
}