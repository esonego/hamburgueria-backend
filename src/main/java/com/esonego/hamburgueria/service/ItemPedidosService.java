package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.ItemPedidoAdicionalDto;
import com.esonego.hamburgueria.dto.ItemPedidosRequestDto;
import com.esonego.hamburgueria.dto.ItemPedidosResponseDto;
import com.esonego.hamburgueria.exception.InvalidRequestException;
import com.esonego.hamburgueria.exception.PedidoFinalizadoException;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.*;
import com.esonego.hamburgueria.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;

@Service
public class ItemPedidosService {

    private final ItemPedidosRepository itemPedidosRepository;
    private final PedidosRepository pedidosRepository;
    private final LanchesRepository lanchesRepository;
    private final BebidasRepository bebidasRepository;
    private final AdicionaisRepository adicionaisRepository;

    public ItemPedidosService(ItemPedidosRepository itemPedidosRepository, PedidosRepository pedidosRepository,
                              LanchesRepository lanchesRepository, BebidasRepository bebidasRepository,
                              AdicionaisRepository adicionaisRepository) {
        this.itemPedidosRepository = itemPedidosRepository;
        this.pedidosRepository = pedidosRepository;
        this.lanchesRepository = lanchesRepository;
        this.bebidasRepository = bebidasRepository;
        this.adicionaisRepository = adicionaisRepository;
    }

    @Transactional(readOnly = true)
    public List<ItemPedidosResponseDto> getItemPedidos() {
        return getItemPedidos(null, null);
    }

    @Transactional(readOnly = true)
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
        return itens.stream().map(this::resposta).toList();
    }

    @Transactional(readOnly = true)
    public ItemPedidosResponseDto getItemPedidosId(Integer id) {
        return resposta(buscar(id));
    }

    @Transactional
    public ItemPedidosResponseDto postItemPedidos(ItemPedidosRequestDto entrada) {
        if (entrada == null || entrada.getPedido() == null || entrada.getPedido().getId() == null) {
            throw new InvalidRequestException("ID do pedido é obrigatório.");
        }
        PedidosModel pedido = buscarPedidoAberto(entrada.getPedido().getId());
        ItemPedidosModel model = new ItemPedidosModel();
        model.setPedido(pedido);
        preencher(model, entrada);
        return resposta(itemPedidosRepository.save(model));
    }

    @Transactional
    public ItemPedidosResponseDto putItemPedidos(Integer id, ItemPedidosRequestDto entrada) {
        ItemPedidosModel model = buscar(id);
        PedidosModel pedido = buscarPedidoAberto(model.getPedido().getId());
        if (entrada != null && entrada.getPedido() != null &&
                !pedido.getId().equals(entrada.getPedido().getId())) {
            throw new InvalidRequestException("O item não pertence ao pedido informado.");
        }
        preencher(model, entrada);
        return resposta(itemPedidosRepository.save(model));
    }

    @Transactional
    public void deleteItemPedidos(Integer id) {
        ItemPedidosModel model = buscar(id);
        buscarPedidoAberto(model.getPedido().getId());
        itemPedidosRepository.delete(model);
    }

    @Transactional
    public void removerItensPedido(Integer pedidoId) {
        buscarPedidoAberto(pedidoId);
        itemPedidosRepository.deleteAll(itemPedidosRepository.findByPedidoId(pedidoId));
        itemPedidosRepository.flush();
    }

    private ItemPedidosModel buscar(Integer id) {
        return itemPedidosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item pedidos não encontrado."));
    }

    private PedidosModel buscarPedidoAberto(Integer id) {
        PedidosModel pedido = pedidosRepository.buscarParaAlterar(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado."));
        if (pedido.isFinalizado()) {
            throw new PedidoFinalizadoException();
        }
        return pedido;
    }

    private void preencher(ItemPedidosModel model, ItemPedidosRequestDto entrada) {
        if (entrada == null || (entrada.getLanche() == null) == (entrada.getBebida() == null)) {
            throw new InvalidRequestException("Informe exatamente um lanche ou uma bebida.");
        }
        int quantidade = entrada.getQuantidade() == null ? 1 : entrada.getQuantidade();
        if (quantidade < 1) {
            throw new InvalidRequestException("Quantidade deve ser maior que zero.");
        }
        LanchesModel lanche = null;
        BebidasModel bebida = null;
        if (entrada.getLanche() != null) {
            if (entrada.getLanche().getId() == null) throw new InvalidRequestException("ID do lanche é obrigatório.");
            lanche = lanchesRepository.findById(entrada.getLanche().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Lanche não encontrado."));
        } else {
            if (entrada.getBebida().getId() == null) throw new InvalidRequestException("ID da bebida é obrigatório.");
            bebida = bebidasRepository.findById(entrada.getBebida().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Bebida não encontrada."));
        }

        boolean mesmoProduto = model.getPrecoUnitario() != null &&
                Objects.equals(model.getLanche() == null ? null : model.getLanche().getId(), lanche == null ? null : lanche.getId()) &&
                Objects.equals(model.getBebida() == null ? null : model.getBebida().getId(), bebida == null ? null : bebida.getId());

        Set<Integer> ids = entrada.getAdicionais() == null ? new LinkedHashSet<>() : new LinkedHashSet<>(entrada.getAdicionais());
        if (entrada.getAdicionais() != null && ids.size() != entrada.getAdicionais().size()) {
            throw new InvalidRequestException("Adicionais repetidos.");
        }
        Map<Integer, AdicionaisModel> selecionados = new LinkedHashMap<>();
        for (Integer id : ids) {
            if (id == null) throw new InvalidRequestException("ID do adicional é obrigatório.");
            AdicionaisModel adicional = adicionaisRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Adicional não encontrado."));
            if (adicional.getLanche() != null && (lanche == null || !adicional.getLanche().getId().equals(lanche.getId()))) {
                throw new InvalidRequestException("Adicional indisponível para o produto.");
            }
            selecionados.put(id, adicional);
        }

        model.setLanche(lanche);
        model.setBebida(bebida);
        model.setQuantidade(quantidade);
        if (!mesmoProduto) model.setPrecoUnitario(lanche != null ? lanche.getPrecoVenda() : bebida.getPrecoVenda());
        model.getAdicionais().removeIf(vinculo -> !selecionados.containsKey(vinculo.getAdicional().getId()));
        Set<Integer> existentes = new HashSet<>();
        for (ItemPedidoAdicionaisModel vinculo : model.getAdicionais()) existentes.add(vinculo.getAdicional().getId());
        for (AdicionaisModel adicional : selecionados.values()) {
            if (!existentes.contains(adicional.getId())) {
                ItemPedidoAdicionaisModel vinculo = new ItemPedidoAdicionaisModel();
                vinculo.setItemPedido(model);
                vinculo.setAdicional(adicional);
                vinculo.setPrecoUnitario(adicional.getPreco());
                model.getAdicionais().add(vinculo);
            }
        }
    }

    private ItemPedidosResponseDto resposta(ItemPedidosModel model) {
        ItemPedidosResponseDto dto = new ItemPedidosResponseDto();
        dto.setId(model.getId());
        dto.setPedido(model.getPedido());
        dto.setLanche(model.getLanche());
        dto.setBebida(model.getBebida());
        dto.setQuantidade(model.getQuantidade());
        dto.setPrecoUnitario(model.getPrecoUnitario());
        dto.setAdicionais(model.getAdicionais().stream().map(vinculo -> {
            ItemPedidoAdicionalDto adicional = new ItemPedidoAdicionalDto();
            adicional.setId(vinculo.getAdicional().getId());
            adicional.setNome(vinculo.getAdicional().getNome());
            adicional.setPrecoUnitario(vinculo.getPrecoUnitario());
            return adicional;
        }).toList());
        return dto;
    }
}
