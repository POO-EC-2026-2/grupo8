package com.ufg.atlas.modelos;

import com.j256.ormlite.field.DataType;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "itens_solicitados_comanda")
public class ItemSolicitado {

    @DatabaseField(generatedId = true)
    private int id;

    @DatabaseField(foreign = true, foreignAutoRefresh = true, canBeNull = false)
    private Produto produto;

    @DatabaseField(foreign = true, foreignAutoRefresh = false, canBeNull = false)
    private Comanda comanda;

    @DatabaseField(canBeNull = false, dataType = DataType.INTEGER)
    private int quantidade;

    public ItemSolicitado() {
    }

    public ItemSolicitado(Produto produto, int quantidade) {
        if (produto == null) {
            throw new IllegalArgumentException("O produto solicitado não pode ser nulo.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade solicitada deve ser maior que zero.");
        }
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public ItemSolicitado(Comanda comanda, Produto produto, int quantidade) {
        this(produto, quantidade);
        if (comanda == null) {
            throw new IllegalArgumentException("A comanda associada ao item não pode ser nula.");
        }
        this.comanda = comanda;
    }

    public ItemSolicitado(Produto produto, Comanda comanda, int quantidade, Object o) {
        this(comanda, produto, quantidade);
    }

    public int obterId() {
        return id;
    }

    public Produto obterProduto() {
        return produto;
    }

    public void definirProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("O produto solicitado não pode ser nulo.");
        }
        this.produto = produto;
    }

    public Comanda obterComanda() {
        return comanda;
    }

    public void definirComanda(Comanda comanda) {
        this.comanda = comanda;
    }

    public int obterQuantidade() {
        return quantidade;
    }

    public void definirQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade solicitada deve ser maior que zero.");
        }
        this.quantidade = quantidade;
    }

    public double calcularTotal() {
        if (produto == null) {
            return 0.0;
        }
        return produto.getPreco() * quantidade;
    }
}
