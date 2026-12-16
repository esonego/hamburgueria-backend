package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.PedidosRequestDto;
import com.esonego.hamburgueria.dto.PedidosResponseDto;
import com.esonego.hamburgueria.model.PedidosModel;
import com.esonego.hamburgueria.repository.PedidosRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Tag(name = "Pedidos", description = "todos os metodos para pedidos")
@RestController
@RequestMapping("/pedidos")
public class PedidosController {

    private final PedidosRepository pedidosRepository;

    public PedidosController(PedidosRepository pedidosRepository) {
        this.pedidosRepository = pedidosRepository;
    }

    @Operation(summary = "Consultar pedidos")
    @GetMapping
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

    @Operation(summary = "Consultar pedido por id")
    @GetMapping("/{id}")
    public PedidosResponseDto getPedidosId(@PathVariable Integer id) {
        return pedidosRepository.findById(id)
                .map(pedido -> {
                    PedidosResponseDto dto = new PedidosResponseDto();
                    dto.setCliente(pedido.getCliente());
                    dto.setDataPedido(pedido.getDataPedido());
                    dto.setId(pedido.getId());
                    return dto;
                })
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pedido não encontrado"
                ));
    }

    @Operation(summary = "Cadastrar pedido")
    @PostMapping
    public PedidosResponseDto postPedidos(@RequestBody PedidosRequestDto pedido) {
        PedidosModel model = new PedidosModel();

        model.setCliente(pedido.getCliente());

        PedidosModel salvo = pedidosRepository.save(model);
        PedidosResponseDto dto = new PedidosResponseDto();

        dto.setCliente(salvo.getCliente());

        return dto;
    }

    @Operation(summary = "Editar pedido")
    @PutMapping("/{id}")
    public PedidosResponseDto putPedidos(@PathVariable Integer id, @RequestBody PedidosRequestDto pedido) {
        PedidosModel model = pedidosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        model.setCliente(pedido.getCliente());
        PedidosModel salvo = pedidosRepository.save(model);
        PedidosResponseDto dto = new PedidosResponseDto();

        dto.setCliente(salvo.getCliente());
        dto.setId(salvo.getId());
        dto.setDataPedido(salvo.getDataPedido());

        return dto;
    }

    @Operation(summary = "Deletar pedido")
    @DeleteMapping("/{id}")
    public void deletePedidos(@PathVariable Integer id) {
        pedidosRepository.deleteById(id);
    }
}