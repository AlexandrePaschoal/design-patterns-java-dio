package one.digitalinnovation.gof.pedido.facade;

import one.digitalinnovation.gof.pedido.config.AppConfig;
import one.digitalinnovation.gof.pedido.factory.PagamentoFactory;
import one.digitalinnovation.gof.pedido.model.Pedido;
import one.digitalinnovation.gof.pedido.model.StatusPedido;
import one.digitalinnovation.gof.pedido.observer.NotificacaoObserver;
import one.digitalinnovation.gof.pedido.payment.PagamentoStrategy;

public class PedidoFacade {

    private static int proximoId = 1000;

    public Pedido processarPedido(
            String cliente,
            String produto,
            double valor,
            String metodoPagamento
    ) {
        System.out.println("\nAplicação: " + AppConfig.getInstancia().getNomeAplicacao());

        Pedido pedido = criarPedido(cliente, produto, valor);
        pedido.adicionarObserver(new NotificacaoObserver());

        PagamentoStrategy pagamento = PagamentoFactory.criar(metodoPagamento);

        if (!pagamento.pagar(pedido)) {
            pedido.alterarStatus(StatusPedido.CANCELADO);
            return pedido;
        }

        pedido.alterarStatus(StatusPedido.PAGAMENTO_APROVADO);
        pedido.alterarStatus(StatusPedido.PROCESSANDO);
        pedido.alterarStatus(StatusPedido.CONCLUIDO);

        System.out.printf("Pedido #%d processado com sucesso.%n", pedido.getId());

        return pedido;
    }

    private Pedido criarPedido(String cliente, String produto, double valor) {
        Pedido pedido = new Pedido(++proximoId, cliente, produto, valor);
        System.out.printf(
                "Pedido criado: #%d | Cliente: %s | Produto: %s | Valor: R$ %.2f%n",
                pedido.getId(),
                pedido.getCliente(),
                pedido.getProduto(),
                pedido.getValor()
        );
        return pedido;
    }
}
