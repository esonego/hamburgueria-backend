package com.esonego.hamburgueria.service;

import com.esonego.hamburgueria.dto.PedidosRequestDto;
import com.esonego.hamburgueria.dto.PedidosResponseDto;
import com.esonego.hamburgueria.dto.PedidosResumoDto;
import com.esonego.hamburgueria.dto.ItemPedidosResponseDto;
import com.esonego.hamburgueria.exception.InvalidRequestException;
import com.esonego.hamburgueria.exception.ResourceNotFoundException;
import com.esonego.hamburgueria.model.ClientesModel;
import com.esonego.hamburgueria.model.PedidosModel;
import com.esonego.hamburgueria.repository.ClientesRepository;
import com.esonego.hamburgueria.repository.PedidosRepository;
import org.springframework.stereotype.Service;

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

    public PedidosService(PedidosRepository pedidosRepository, ClientesRepository clientesRepository, ItemPedidosService itemPedidosService) {
        this.itemPedidosService = itemPedidosService;
        this.pedidosRepository = pedidosRepository;
        this.clientesRepository = clientesRepository;
    }

    public List<PedidosResponseDto> getPedidos() {
        return getPedidos(null, null);
    }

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

        return pedidos.stream()
                .map(pedido -> {
                    PedidosResponseDto dto = new PedidosResponseDto();
                    dto.setId(pedido.getId());
                    dto.setCliente(pedido.getCliente());
                    dto.setDataPedido(pedido.getDataPedido());
                    return dto;
                })
                .toList();
    }

    public PedidosResponseDto getPedidosId(Integer id) {
        return pedidosRepository.findById(id)
                .map(pedido -> {
                    PedidosResponseDto dto = new PedidosResponseDto();
                    dto.setId(pedido.getId());
                    dto.setCliente(pedido.getCliente());
                    dto.setDataPedido(pedido.getDataPedido());
                    return dto;
                })
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado."));
    }

    public PedidosResumoDto getPedidosResumo(Integer id) {
        PedidosResponseDto pedido = getPedidosId(id);
        List<ItemPedidosResponseDto> itens = itemPedidosService.getItemPedidos(id, null);
        BigDecimal totalAtual = BigDecimal.ZERO;
        for (ItemPedidosResponseDto item : itens) {
            if (item.getValorAtual() == null) {
                totalAtual = null;
                break;
            }
            totalAtual = totalAtual.add(item.getValorAtual());
        }

        PedidosResumoDto resumo = new PedidosResumoDto();
        resumo.setPedido(pedido);
        resumo.setItens(itens);
        resumo.setTotalAtual(totalAtual);
        return resumo;
    }

    public PedidosResponseDto postPedidos(PedidosRequestDto pedido) {
        PedidosModel model = new PedidosModel();
        ClientesModel cliente = buscarCliente(pedido);

        Date dataPedido = new Date();

        model.setCliente(cliente);
        model.setDataPedido(dataPedido);

        PedidosModel salvo = pedidosRepository.save(model);

        PedidosResponseDto dto = new PedidosResponseDto();
        dto.setId(salvo.getId());
        dto.setCliente(salvo.getCliente());
        dto.setDataPedido(salvo.getDataPedido());

        return dto;
    }

    public PedidosResponseDto putPedidos(Integer id, PedidosRequestDto pedido) {
        PedidosModel model = pedidosRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado."));

        ClientesModel cliente = buscarCliente(pedido);

        model.setCliente(cliente);
        PedidosModel salvo = pedidosRepository.save(model);
        PedidosResponseDto dto = new PedidosResponseDto();

        dto.setId(salvo.getId());
        dto.setCliente(salvo.getCliente());
        dto.setDataPedido(salvo.getDataPedido());

        return dto;
    }

    private ClientesModel buscarCliente(PedidosRequestDto pedido) {
        if (pedido.getCliente() == null || pedido.getCliente().getId() == null) {
            throw new InvalidRequestException("ID do cliente é obrigatório.");
        }

        return clientesRepository.findById(pedido.getCliente().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado."));
    }

    public void deletePedidos(Integer id) {

        if(!pedidosRepository.existsById(id)) {
            throw new ResourceNotFoundException("Pedido não encontrado.");
        }

        pedidosRepository.deleteById(id);
    }
}