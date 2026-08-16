package one.digitalinnovation.gof.pedido.payment;

import one.digitalinnovation.gof.pedido.model.Pedido;

public class PagamentoBoleto implements PagamentoStrategy {

    @Override
    public boolean pagar(Pedido pedido) {
        System.out.printf("Boleto gerado para o pedido #%d: R$ %.2f%n",
                pedido.getId(), pedido.getValor());
        return true;
    }

    @Override
    public String getMetodo() {
        return "BOLETO";
    }
}
