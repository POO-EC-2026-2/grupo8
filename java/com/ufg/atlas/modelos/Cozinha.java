package com.ufg.atlas.modelos;

import java.util.ArrayList;

public class Cozinha {

    private ArrayList<PedidoCozinha> pedidos;
    private StatusPedidoCozinha statusPedidoCozinha;

    public Cozinha() {
        this.pedidos = new ArrayList<>();
        this.statusPedidoCozinha = StatusPedidoCozinha.AGUARDANDO;
    }

    public void adicionarPedido(PedidoCozinha pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException("O pedido de cozinha não pode ser nulo.");
        }
        if (this.pedidos == null) {
            this.pedidos = new ArrayList<>();
        }
        this.pedidos.add(pedido);
    }

    public void removerPedido(PedidoCozinha pedido) {
        if (this.pedidos != null && pedido != null) {
            this.pedidos.remove(pedido);
        }
    }

    public ArrayList<PedidoCozinha> obterPedidos() {
        if (this.pedidos == null) {
            this.pedidos = new ArrayList<>();
        }
        return this.pedidos;
    }

    public StatusPedidoCozinha obterStatusPedidoCozinha() {
        return statusPedidoCozinha;
    }

    public void definirStatusPedidoCozinha(StatusPedidoCozinha statusPedidoCozinha) {
        this.statusPedidoCozinha = statusPedidoCozinha;
    }
}
