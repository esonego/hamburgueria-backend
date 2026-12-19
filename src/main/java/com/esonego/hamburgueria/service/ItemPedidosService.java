package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.ItemPedidosRequestDto;
import com.esonego.hamburgueria.dto.ItemPedidosResponseDto;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.ItemPedidosModel;
import com.esonego.hamburgueria.repository.ItemPedidosRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ItemPedidosService {

    private final ItemPedidosRepository itemPedidosRepository;

    public ItemPedidosService(ItemPedidosRepository itemPedidosRepository) {
        this.itemPedidosRepository = itemPedidosRepository;
    }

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

    public ItemPedidosResponseDto getItemPedidosId(Integer id) {
        return itemPedidosRepository.findById(id)
                .map(itemPedido -> {
                    ItemPedidosResponseDto dto = new ItemPedidosResponseDto();
                    dto.setBebida(itemPedido.getBebida());
                    dto.setLanche(itemPedido.getLanche());
                    dto.setPedido(itemPedido.getPedido());
                    dto.setId(itemPedido.getId());
                    return dto;
                })
                .orElseThrow(() -> new ResourceNotFoundException("Item pedidos não encontrado."));
    }

    public ItemPedidosResponseDto postItemPedidos(ItemPedidosRequestDto itemPedido) {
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

    public ItemPedidosResponseDto postItemPedidos(Integer id, ItemPedidosRequestDto itemPedido) {
        ItemPedidosModel model = itemPedidosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item pedidos não encontrado."));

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

    public void deleteItemPedidos(Integer id) {

        if(!itemPedidosRepository.existsById(id)) {
            throw new ResourceNotFoundException("Item pedidos não encontrado.");
        }

        itemPedidosRepository.deleteById(id);
    }
}