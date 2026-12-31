package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.*;
import com.esonego.hamburgueria.exception.*;
import com.esonego.hamburgueria.model.*;
import com.esonego.hamburgueria.repository.ClientesRepository;
import com.esonego.hamburgueria.repository.PedidosRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@Service
public class PedidosService {

    private final PedidosRepository pedidosRepository;
    private final ClientesRepository clientesRepository;
    private final ItemPedidosService itemPedidosService;

    public PedidosService(PedidosRepository pedidosRepository, ClientesRepository clientesRepository,
                          ItemPedidosService itemPedidosService) {
        this.pedidosRepository = pedidosRepository;
        this.clientesRepository = clientesRepository;
        this.itemPedidosService = itemPedidosService;
    }

    @Transactional(readOnly = true)
    public List<PedidosResponseDto> getPedidos() {
        return getPedidos(null, null);
    }

    @Transactional(readOnly = true)
    public List<PedidosResponseDto> getPedidos(Integer clienteId, LocalDate data) {
        List<PedidosModel> pedidos;
        if (data != null) {
            ZoneId zona = ZoneId.systemDefault();
            Date inicio = Date.from(data.atStartOfDay(zona).toInstant());
            Date fim = Date.from(data.plusDays(1).atStartOfDay(zona).toInstant());
            pedidos = clienteId == null
                    ? pedidosRepository.findByDataPedidoGreaterThanEqualAndDataPedidoLessThan(inicio, fim)
                    : pedidosRepository.findByClienteIdAndDataPedidoGreaterThanEqualAndDataPedidoLessThan(clienteId, inicio, fim);
        } else {
            pedidos = clienteId == null ? pedidosRepository.findAll() : pedidosRepository.findByClienteId(clienteId);
        }
        return pedidos.stream().map(this::resposta).toList();
    }

    @Transactional(readOnly = true)
    public PedidosResponseDto getPedidosId(Integer id) {
        return resposta(pedidosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado.")));
    }

    @Transactional(readOnly = true)
    public PedidosResumoDto getPedidosResumo(Integer id) {
        PedidosResumoDto resumo = new PedidosResumoDto();
        resumo.setPedido(getPedidosId(id));
        List<ItemPedidosResponseDto> itens = itemPedidosService.getItemPedidos(id, null);
        resumo.setItens(itens);
        BigDecimal total = BigDecimal.ZERO;
        for (ItemPedidosResponseDto item : itens) {
            total = total.add(item.getValorTotal());
        }
        resumo.setTotalPedido(total);
        return resumo;
    }

    @Transactional
    public PedidosResponseDto postPedidos(PedidosRequestDto entrada) {
        PedidosModel model = new PedidosModel();
        model.setCliente(buscarCliente(entrada));
        model.setDataPedido(new Date());
        PedidosModel salvo = pedidosRepository.save(model);
        adicionarItens(salvo, entrada.getItens());
        return resposta(salvo);
    }

    @Transactional
    public PedidosResponseDto putPedidos(Integer id, PedidosRequestDto entrada) {
        PedidosModel model = buscarAberto(id);
        model.setCliente(buscarCliente(entrada));
        if (entrada.getItens() != null) {
            itemPedidosService.removerItensPedido(id);
            adicionarItens(model, entrada.getItens());
        }
        return resposta(pedidosRepository.save(model));
    }

    @Transactional
    public PedidosResponseDto finalizarPedidos(Integer id) {
        PedidosModel model = pedidosRepository.buscarParaAlterar(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado."));
        if (!model.isFinalizado()) {
            if (itemPedidosService.getItemPedidos(id, null).isEmpty()) {
                throw new InvalidRequestException("Pedido sem itens não pode ser finalizado.");
            }
            model.setFinalizado(true);
            pedidosRepository.save(model);
        }
        return resposta(model);
    }

    @Transactional
    public void deletePedidos(Integer id) {
        PedidosModel model = buscarAberto(id);
        itemPedidosService.removerItensPedido(id);
        pedidosRepository.delete(model);
    }

    private void adicionarItens(PedidosModel pedido, List<ItemPedidosRequestDto> itens) {
        if (itens == null) return;
        for (ItemPedidosRequestDto item : itens) {
            if (item == null || (item.getPedido() != null && !pedido.getId().equals(item.getPedido().getId()))) {
                throw new InvalidRequestException("Item inválido para o pedido.");
            }
            item.setPedido(pedido);
            itemPedidosService.postItemPedidos(item);
        }
    }

    private PedidosModel buscarAberto(Integer id) {
        PedidosModel model = pedidosRepository.buscarParaAlterar(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado."));
        if (model.isFinalizado()) throw new PedidoFinalizadoException();
        return model;
    }

    private ClientesModel buscarCliente(PedidosRequestDto entrada) {
        if (entrada.getCliente() == null) return null;
        if (entrada.getCliente().getId() == null) throw new InvalidRequestException("ID do cliente é obrigatório.");
        return clientesRepository.findById(entrada.getCliente().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado."));
    }

    private PedidosResponseDto resposta(PedidosModel model) {
        PedidosResponseDto dto = new PedidosResponseDto();
        dto.setId(model.getId());
        dto.setCliente(model.getCliente());
        dto.setDataPedido(model.getDataPedido());
        dto.setFinalizado(model.isFinalizado());
        return dto;
    }
}
