package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.ItemPedidosRequestDto;
import com.esonego.hamburgueria.dto.ItemPedidosResponseDto;
import com.esonego.hamburgueria.exception.InvalidRequestException;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.ItemPedidosModel;
import com.esonego.hamburgueria.repository.BebidasRepository;
import com.esonego.hamburgueria.repository.ItemPedidosRepository;
import com.esonego.hamburgueria.repository.LanchesRepository;
import com.esonego.hamburgueria.repository.PedidosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemPedidosService {

    private final ItemPedidosRepository itemPedidosRepository;
    private final PedidosRepository pedidosRepository;
    private final LanchesRepository lanchesRepository;
    private final BebidasRepository bebidasRepository;

    public ItemPedidosService(ItemPedidosRepository itemPedidosRepository, PedidosRepository pedidosRepository,
                              LanchesRepository lanchesRepository, BebidasRepository bebidasRepository) {
        this.itemPedidosRepository = itemPedidosRepository;
        this.pedidosRepository = pedidosRepository;
        this.lanchesRepository = lanchesRepository;
        this.bebidasRepository = bebidasRepository;
    }

    public List<ItemPedidosResponseDto> getItemPedidos() {
        return getItemPedidos(null, null);
    }

    public List<ItemPedidosResponseDto> getItemPedidos(Integer pedidoId, Integer lancheId) {
        List<ItemPedidosModel> itens;
        if (pedidoId != null && lancheId != null) {
            itens = itemPedidosRepository.findByPedidoIdAndLancheId(pedidoId, lancheId);
        } else if (pedidoId != null) {
            itens = itemPedidosRepository.findByPedidoId(pedidoId);
        } else if (lancheId != null) {
            itens = itemPedidosRepository.findByLancheId(lancheId);
        } else {
            itens = itemPedidosRepository.findAll();
        }

        return itens.stream()
                .map(itemPedido -> {
                    ItemPedidosResponseDto dto = new ItemPedidosResponseDto();
                    dto.setId(itemPedido.getId());
                    dto.setBebida(itemPedido.getBebida());
                    dto.setLanche(itemPedido.getLanche());
                    dto.setPedido(itemPedido.getPedido());
                    return dto;
                })
                .toList();
    }

    public ItemPedidosResponseDto getItemPedidosId(Integer id) {
        return itemPedidosRepository.findById(id)
                .map(itemPedido -> {
                    ItemPedidosResponseDto dto = new ItemPedidosResponseDto();
                    dto.setId(itemPedido.getId());
                    dto.setBebida(itemPedido.getBebida());
                    dto.setLanche(itemPedido.getLanche());
                    dto.setPedido(itemPedido.getPedido());
                    return dto;
                })
                .orElseThrow(() -> new ResourceNotFoundException("Item pedidos não encontrado."));
    }

    public ItemPedidosResponseDto postItemPedidos(ItemPedidosRequestDto itemPedido) {
        ItemPedidosModel model = new ItemPedidosModel();

        preencherReferencias(model, itemPedido);

        ItemPedidosModel salvo = itemPedidosRepository.save(model);
        ItemPedidosResponseDto dto = new ItemPedidosResponseDto();

        dto.setId(salvo.getId());
        dto.setBebida(salvo.getBebida());
        dto.setLanche(salvo.getLanche());
        dto.setPedido(salvo.getPedido());

        return dto;
    }

    public ItemPedidosResponseDto putItemPedidos(Integer id, ItemPedidosRequestDto itemPedido) {
        ItemPedidosModel model = itemPedidosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item pedidos não encontrado."));

        preencherReferencias(model, itemPedido);

        ItemPedidosModel salvo = itemPedidosRepository.save(model);
        ItemPedidosResponseDto dto = new ItemPedidosResponseDto();

        dto.setId(salvo.getId());
        dto.setBebida(salvo.getBebida());
        dto.setLanche(salvo.getLanche());
        dto.setPedido(salvo.getPedido());

        return dto;
    }

    private void preencherReferencias(ItemPedidosModel model, ItemPedidosRequestDto itemPedido) {
        if (itemPedido.getPedido() == null || itemPedido.getPedido().getId() == null || itemPedido.getLanche() == null || itemPedido.getLanche().getId() == null || itemPedido.getBebida() == null || itemPedido.getBebida().getId() == null) {
            throw new InvalidRequestException("ID de pedido, lanche e bebida é obrigatório.");
        }

        model.setPedido(pedidosRepository.findById(itemPedido.getPedido().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado.")));
        model.setLanche(lanchesRepository.findById(itemPedido.getLanche().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Lanche não encontrado.")));
        model.setBebida(bebidasRepository.findById(itemPedido.getBebida().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Bebida não encontrada.")));
    }

    public void deleteItemPedidos(Integer id) {

        if(!itemPedidosRepository.existsById(id)) {
            throw new ResourceNotFoundException("Item pedidos não encontrado.");
        }

        itemPedidosRepository.deleteById(id);
    }
}