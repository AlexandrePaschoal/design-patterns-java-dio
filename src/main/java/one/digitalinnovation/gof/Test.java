package one.digitalinnovation.gof;

import one.digitalinnovation.gof.facade.Facade;
import one.digitalinnovation.gof.singleton.SingletonEager;
import one.digitalinnovation.gof.singleton.SingletonLazy;
import one.digitalinnovation.gof.singleton.SingletonLazyHolder;
import one.digitalinnovation.gof.strategy.Comportamento;
import one.digitalinnovation.gof.strategy.ComportamentoAgressivo;
import one.digitalinnovation.gof.strategy.ComportamentoDefensivo;
import one.digitalinnovation.gof.strategy.ComportamentoNormal;
import one.digitalinnovation.gof.strategy.Robo;
import one.digitalinnovation.gof.pedido.facade.PedidoFacade;

public class Test {

    public static void main(String[] args) {
        System.out.println("=== DESAFIO DESIGN PATTERNS DIO===");

        System.out.println("\n--- Singleton ---");
        SingletonLazy lazy1 = SingletonLazy.getInstancia();
        SingletonLazy lazy2 = SingletonLazy.getInstancia();
        System.out.println("SingletonLazy mesma instância: " + (lazy1 == lazy2));

        SingletonEager eager1 = SingletonEager.getInstancia();
        SingletonEager eager2 = SingletonEager.getInstancia();
        System.out.println("SingletonEager mesma instância: " + (eager1 == eager2));

        SingletonLazyHolder holder1 = SingletonLazyHolder.getInstancia();
        SingletonLazyHolder holder2 = SingletonLazyHolder.getInstancia();
        System.out.println("SingletonLazyHolder mesma instância: " + (holder1 == holder2));

        System.out.println("\n--- Strategy ---");
        Comportamento defensivo = new ComportamentoDefensivo();
        Comportamento normal = new ComportamentoNormal();
        Comportamento agressivo = new ComportamentoAgressivo();

        Robo robo = new Robo();
        robo.setComportamento(normal);
        robo.mover();
        robo.setComportamento(defensivo);
        robo.mover();
        robo.setComportamento(agressivo);
        robo.mover();

        System.out.println("\n--- Facade ---");
        Facade facade = new Facade();
        facade.migrarCliente("Venilton", "14801788");

        System.out.println("\n--- Sistema de Pedidos ---");
        PedidoFacade pedidoFacade = new PedidoFacade();

        pedidoFacade.processarPedido(
                "Alexandre",
                "Notebook",
                3500.00,
                "PIX"
        );

        pedidoFacade.processarPedido(
                "Maria",
                "Mouse",
                150.00,
                "CARTAO"
        );

        pedidoFacade.processarPedido(
                "Joao",
                "Teclado",
                250.00,
                "BOLETO"
        );
    }
}
