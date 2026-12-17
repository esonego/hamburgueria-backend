package com.esonego.hamburgueria.controller;

import com.esonego.hamburgueria.dto.ItemPedidosRequestDto;
import com.esonego.hamburgueria.dto.ItemPedidosResponseDto;
import com.esonego.hamburgueria.model.ItemPedidosModel;
import com.esonego.hamburgueria.repository.ItemPedidosRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Tag(name = "Item pedidos", description = "todos os metodos para item pedidos")
public class ItemPedidosController {

    private final ItemPedidosRepository itemPedidosRepository;

    public ItemPedidosController(ItemPedidosRepository itemPedidosRepository) {
        this.itemPedidosRepository = itemPedidosRepository;
    }

    @Operation(summary = "Consultar item pedidos")
    @GetMapping
    public List<ItemPedidosResponseDto> getItemPedidos() {
        return itemPedidosRepository.findAll()
                .stream()
                .map(itemPedido -> {
                    ItemPedidosResponseDto dto = new ItemPedidosResponseDto();
                    dto.setBebida(itemPedido.getBebida());
                    dto.setLanche(itemPedido.getLanche());
                    dto.setPedido(itemPedido.getPedido());
                    dto.setId(itemPedido.getId());
                    return dto;
                })
                .toList();
    }

    @Operation(summary = "Consultar item pedido")
    @GetMapping("/{id}")
    public ItemPedidosResponseDto getItemPedidosId(@PathVariable Integer id) {
        return itemPedidosRepository.findById(id)
                .map(itemPedido -> {
                    ItemPedidosResponseDto dto = new ItemPedidosResponseDto();
                    dto.setBebida(itemPedido.getBebida());
                    dto.setLanche(itemPedido.getLanche());
                    dto.setPedido(itemPedido.getPedido());
                    dto.setId(itemPedido.getId());
                    return dto;
                })
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "item pedido não encontrado"
                ));
    }

    @Operation(summary = "Cadastrar item pedido")
    @PostMapping
    public ItemPedidosResponseDto postItemPedidos(@RequestBody ItemPedidosRequestDto itemPedido) {
        ItemPedidosModel model = new ItemPedidosModel();

        model.setBebida(itemPedido.getBebida());
        model.setLanche(itemPedido.getLanche());
        model.setPedido(itemPedido.getPedido());

        ItemPedidosModel salvo = itemPedidosRepository.save(model);
        ItemPedidosResponseDto dto = new ItemPedidosResponseDto();

        dto.setBebida(salvo.getBebida());
        dto.setLanche(salvo.getLanche());
        dto.setPedido(salvo.getPedido());
        dto.setId(salvo.getId());

        return dto;
    }

    @Operation(summary = "Editar item pedido")
    @PutMapping
    public ItemPedidosResponseDto postItemPedidos(@PathVariable Integer id, @RequestBody ItemPedidosRequestDto itemPedido) {
        ItemPedidosModel model = itemPedidosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("item pedido não encontrado"));

        model.setBebida(itemPedido.getBebida());
        model.setLanche(itemPedido.getLanche());
        model.setPedido(itemPedido.getPedido());

        ItemPedidosModel salvo = itemPedidosRepository.save(model);
        ItemPedidosResponseDto dto = new ItemPedidosResponseDto();

        dto.setBebida(salvo.getBebida());
        dto.setLanche(salvo.getLanche());
        dto.setPedido(salvo.getPedido());
        dto.setId(salvo.getId());

        return dto;
    }

    @Operation(summary = "Deletar item pedido")
    @DeleteMapping
    public void deleteItemPedidos(@PathVariable Integer id) {
        itemPedidosRepository.deleteById(id);
    }
}