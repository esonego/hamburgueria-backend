package com.esonego.hamburgueria.exception;

public class PedidoFinalizadoException extends RuntimeException {

    public PedidoFinalizadoException() {
        super("Pedido finalizado não pode ser alterado ou excluído.");
    }
}
