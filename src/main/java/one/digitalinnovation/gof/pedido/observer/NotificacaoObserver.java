package one.digitalinnovation.gof.pedido.observer;

import one.digitalinnovation.gof.pedido.model.Pedido;

public class NotificacaoObserver implements PedidoObserver {

    @Override
    public void atualizar(Pedido pedido) {
        System.out.printf(
                "[NOTIFICAÇÃO] Cliente %s — Pedido #%d: status %s%n",
                pedido.getCliente(),
                pedido.getId(),
                pedido.getStatus()
        );
    }
}
