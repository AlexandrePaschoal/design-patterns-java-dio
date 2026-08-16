package one.digitalinnovation.gof.pedido.observer;

import one.digitalinnovation.gof.pedido.model.Pedido;

public interface PedidoObserver {
    void atualizar(Pedido pedido);
}
