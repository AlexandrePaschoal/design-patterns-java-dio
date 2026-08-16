package one.digitalinnovation.gof.pedido.model;

import java.util.ArrayList;
import java.util.List;

import one.digitalinnovation.gof.pedido.observer.PedidoObserver;

public class Pedido {

    private final int id;
    private final String cliente;
    private final String produto;
    private final double valor;

    private StatusPedido status;
    private final List<PedidoObserver> observers = new ArrayList<>();

    public Pedido(int id, String cliente, String produto, double valor) {
        if (cliente == null || cliente.isBlank()) {
            throw new IllegalArgumentException("Cliente é obrigatório.");
        }
        if (produto == null || produto.isBlank()) {
            throw new IllegalArgumentException("Produto é obrigatório.");
        }
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser maior que zero.");
        }

        this.id = id;
        this.cliente = cliente;
        this.produto = produto;
        this.valor = valor;
        this.status = StatusPedido.CRIADO;
    }

    public void adicionarObserver(PedidoObserver observer) {
        if (observer != null) {
            observers.add(observer);
        }
    }

    public void alterarStatus(StatusPedido novoStatus) {
        this.status = novoStatus;
        notificarObservers();
    }

    private void notificarObservers() {
        for (PedidoObserver observer : observers) {
            observer.atualizar(this);
        }
    }

    public int getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public String getProduto() {
        return produto;
    }

    public double getValor() {
        return valor;
    }

    public StatusPedido getStatus() {
        return status;
    }
}
