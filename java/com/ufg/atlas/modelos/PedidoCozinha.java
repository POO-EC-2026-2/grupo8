package com.ufg.atlas.modelos;

import java.util.ArrayList;
import java.util.List;

public class PedidoCozinha {

    private Comanda comanda;
    private ArrayList<ItemSolicitado> itens;
    private StatusPedidoCozinha status;

    protected PedidoCozinha() {
        this.itens = new ArrayList<>();
        this.status = StatusPedidoCozinha.AGUARDANDO;
    }

    public PedidoCozinha(Comanda comanda) {
        if (comanda == null) {
            throw new IllegalArgumentException("A comanda do pedido de cozinha não pode ser nula.");
        }
        this.comanda = comanda;
        this.itens = new ArrayList<>();
        this.status = StatusPedidoCozinha.AGUARDANDO;
    }

    public PedidoCozinha(Comanda comanda, List<ItemSolicitado> itens) {
        this(comanda);
        if (itens != null) {
            this.itens.addAll(itens);
        }
        StatusPedidoCozinha statusComanda = comanda.obterStatusCozinha();
        this.status = statusComanda == null ? StatusPedidoCozinha.PEDIDO : statusComanda;
    }

    public void adicionarItem(ItemSolicitado item) {
        if (item == null) {
            throw new IllegalArgumentException("O item do pedido de cozinha não pode ser nulo.");
        }
        if (this.itens == null) {
            this.itens = new ArrayList<>();
        }
        this.itens.add(item);
    }

    public boolean removerItem(ItemSolicitado item) {
        if (this.itens == null || item == null) {
            return false;
        }
        return this.itens.remove(item);
    }

    public ArrayList<ItemSolicitado> obterItens() {
        if (this.itens == null) {
            this.itens = new ArrayList<>();
        }
        return this.itens;
    }

    public StatusPedidoCozinha obterStatus() {
        return status;
    }

    public void definirStatus(StatusPedidoCozinha status) {
        if (status == null) {
            throw new IllegalArgumentException("O status do pedido de cozinha não pode ser nulo.");
        }
        this.status = status;
    }

    public Comanda obterComanda() {
        return comanda;
    }

    public int getId() {
        return comanda == null ? 0 : comanda.obterId();
    }

    public int getNumeroMesa() {
        return comanda == null || comanda.obterMesa() == null ? 0 : comanda.obterMesa().obterNumero();
    }

    public StatusPedidoCozinha getStatus() {
        return status;
    }

    public ArrayList<ItemSolicitado> getItens() {
        return obterItens();
    }

    public long getEnviadaCozinhaEm() {
        return comanda == null ? 0L : comanda.obterEnviadaCozinhaEm();
    }
}
