package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.PedidosRequestDto;
import com.esonego.hamburgueria.dto.PedidosResponseDto;
import com.esonego.hamburgueria.dto.PedidosResumoDto;
import com.esonego.hamburgueria.service.PedidosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Pedidos", description = "todos os metodos para pedidos")
@RestController
@RequestMapping("/pedidos")
public class PedidosController {

    private final PedidosService pedidosService;

    public PedidosController(PedidosService pedidosService) {
        this.pedidosService = pedidosService;
    }

    @Operation(summary = "Consultar pedidos")
    @GetMapping
    public List<PedidosResponseDto> getPedidos(@RequestParam(required = false) Integer clienteId,
                                               @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        if (clienteId == null && data == null) {
            return pedidosService.getPedidos();
        }
        return pedidosService.getPedidos(clienteId, data);
    }

    @Operation(summary = "Consultar pedido por id")
    @GetMapping("/{id}")
    public PedidosResponseDto getPedidosId(@PathVariable Integer id) {
        return pedidosService.getPedidosId(id);
    }

    @Operation(summary = "Consultar resumo do pedido com preços atuais")
    @GetMapping("/{id}/resumo")
    public PedidosResumoDto getPedidosResumo(@PathVariable Integer id) {
        return pedidosService.getPedidosResumo(id);
    }

    @Operation(summary = "Cadastrar pedido")
    @PostMapping
    public PedidosResponseDto postPedidos(@Valid @RequestBody PedidosRequestDto pedido) {
        return pedidosService.postPedidos(pedido);
    }

    @Operation(summary = "Editar pedido")
    @PutMapping("/{id}")
    public PedidosResponseDto putPedidos(@PathVariable Integer id, @Valid @RequestBody PedidosRequestDto pedido) {
        return pedidosService.putPedidos(id, pedido);
    }

    @Operation(summary = "Finalizar pedido")
    @PatchMapping("/{id}/finalizar")
    public PedidosResponseDto finalizarPedidos(@PathVariable Integer id) {
        return pedidosService.finalizarPedidos(id);
    }

    @Operation(summary = "Deletar pedido")
    @DeleteMapping("/{id}")
    public void deletePedidos(@PathVariable Integer id) {
        pedidosService.deletePedidos(id);
    }
}