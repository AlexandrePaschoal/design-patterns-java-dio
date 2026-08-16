package one.digitalinnovation.gof.pedido.factory;

import one.digitalinnovation.gof.pedido.payment.PagamentoBoleto;
import one.digitalinnovation.gof.pedido.payment.PagamentoCartao;
import one.digitalinnovation.gof.pedido.payment.PagamentoPix;
import one.digitalinnovation.gof.pedido.payment.PagamentoStrategy;

public final class PagamentoFactory {

    private PagamentoFactory() {
    }

    public static PagamentoStrategy criar(String metodo) {
        if (metodo == null) {
            throw new IllegalArgumentException("Método de pagamento é obrigatório.");
        }

        return switch (metodo.trim().toUpperCase()) {
            case "PIX" -> new PagamentoPix();
            case "CARTAO", "CARTÃO" -> new PagamentoCartao();
            case "BOLETO" -> new PagamentoBoleto();
            default -> throw new IllegalArgumentException(
                    "Método de pagamento não suportado: " + metodo
            );
        };
    }
}
