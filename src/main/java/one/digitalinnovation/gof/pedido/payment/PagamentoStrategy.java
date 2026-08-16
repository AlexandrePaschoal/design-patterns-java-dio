package one.digitalinnovation.gof.pedido.payment;

import one.digitalinnovation.gof.pedido.model.Pedido;

public interface PagamentoStrategy {
    boolean pagar(Pedido pedido);
    String getMetodo();
}
