package one.digitalinnovation.gof.pedido.payment;

import one.digitalinnovation.gof.pedido.model.Pedido;

public class PagamentoPix implements PagamentoStrategy {

    @Override
    public boolean pagar(Pedido pedido) {
        System.out.printf("Pagamento PIX aprovado para o pedido #%d: R$ %.2f%n",
                pedido.getId(), pedido.getValor());
        return true;
    }

    @Override
    public String getMetodo() {
        return "PIX";
    }
}
