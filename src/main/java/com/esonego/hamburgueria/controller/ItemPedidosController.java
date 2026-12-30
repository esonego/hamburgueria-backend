package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.ItemPedidosRequestDto;
import com.esonego.hamburgueria.dto.ItemPedidosResponseDto;
import com.esonego.hamburgueria.service.ItemPedidosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Item pedidos", description = "todos os metodos para item pedidos")
@RestController
@RequestMapping("/itemPedidos")
public class ItemPedidosController {

    private final ItemPedidosService itemPedidosService;

    public ItemPedidosController(ItemPedidosService itemPedidosService) {
        this.itemPedidosService = itemPedidosService;
    }

    @Operation(summary = "Consultar item pedidos")
    @GetMapping
    public List<ItemPedidosResponseDto> getItemPedidos(@RequestParam(required = false) Integer pedidoId,
                                                       @RequestParam(required = false) Integer lancheId) {
        if (pedidoId == null && lancheId == null) {
            return itemPedidosService.getItemPedidos();
        }
        return itemPedidosService.getItemPedidos(pedidoId, lancheId);
    }

    @Operation(summary = "Consultar item pedido")
    @GetMapping("/{id}")
    public ItemPedidosResponseDto getItemPedidosId(@PathVariable Integer id) {
        return itemPedidosService.getItemPedidosId(id);
    }

    @Operation(summary = "Cadastrar item pedido")
    @PostMapping
    public ItemPedidosResponseDto postItemPedidos(@Valid @RequestBody ItemPedidosRequestDto itemPedido) {
        return itemPedidosService.postItemPedidos(itemPedido);
    }

    @Operation(summary = "Editar item pedido")
    @PutMapping("/{id}")
    public ItemPedidosResponseDto putItemPedidos(@PathVariable Integer id, @Valid @RequestBody ItemPedidosRequestDto itemPedido) {
        return itemPedidosService.putItemPedidos(id, itemPedido);
    }

    @Operation(summary = "Deletar item pedido")
    @DeleteMapping("/{id}")
    public void deleteItemPedidos(@PathVariable Integer id) {
        itemPedidosService.deleteItemPedidos(id);
    }
}