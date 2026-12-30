package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.ItemPedidosRequestDto;
import com.esonego.hamburgueria.dto.ItemPedidosResponseDto;
import com.esonego.hamburgueria.service.ItemPedidosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
    public List<ItemPedidosResponseDto> getItemPedidos() {
        return itemPedidosService.getItemPedidos();
    }

    @Operation(summary = "Consultar item pedido")
    @GetMapping("/{id}")
    public ItemPedidosResponseDto getItemPedidosId(@PathVariable Integer id) {
        return itemPedidosService.getItemPedidosId(id);
    }

    @Operation(summary = "Cadastrar item pedido")
    @PostMapping
    public ItemPedidosResponseDto postItemPedidos(@RequestBody ItemPedidosRequestDto itemPedido) {
        return itemPedidosService.postItemPedidos(itemPedido);
    }

    @Operation(summary = "Editar item pedido")
    @PutMapping
    public ItemPedidosResponseDto postItemPedidos(@PathVariable Integer id, @RequestBody ItemPedidosRequestDto itemPedido) {
        return itemPedidosService.postItemPedidos(id, itemPedido);
    }

    @Operation(summary = "Deletar item pedido")
    @DeleteMapping
    public void deleteItemPedidos(@PathVariable Integer id) {
        itemPedidosService.deleteItemPedidos(id);
    }
}