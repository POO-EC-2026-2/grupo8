package com.ufg.atlas.modelos;

import com.j256.ormlite.field.DataType;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "itens_solicitados_comanda")
public class ItemSolicitado {

    @DatabaseField(generatedId = true)
    private int id;

    @DatabaseField(foreign = true, foreignAutoRefresh = true)
    private Alimento alimento;

    @DatabaseField(foreign = true, foreignAutoRefresh = true)
    private Bebida bebida;

    @DatabaseField(columnName = "produto_id", canBeNull = false)
    private int idProduto;

    @DatabaseField(foreign = true, foreignAutoRefresh = false, canBeNull = false)
    private Comanda comanda;

    @DatabaseField(canBeNull = false, dataType = DataType.INTEGER)
    private int quantidade;

    @DatabaseField(canBeNull = false, defaultValue = "0")
    private long enviadoCozinhaEm;

    public ItemSolicitado() {
    }

    public ItemSolicitado(Produto produto, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade solicitada deve ser maior que zero.");
        }
        definirProduto(produto);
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
        if (alimento != null) {
            return alimento;
        }
        return bebida;
    }

    public void definirProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("O produto solicitado não pode ser nulo.");
        }
        if (produto instanceof Alimento) {
            this.alimento = (Alimento) produto;
            this.bebida = null;
        } else if (produto instanceof Bebida) {
            this.bebida = (Bebida) produto;
            this.alimento = null;
        } else {
            throw new IllegalArgumentException("O produto solicitado deve ser uma comida ou uma bebida.");
        }
        this.idProduto = produto.obterId();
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

    public long obterEnviadoCozinhaEm() {
        return enviadoCozinhaEm;
    }

    public void definirEnviadoCozinhaEm(long enviadoCozinhaEm) {
        if (enviadoCozinhaEm < 0) {
            throw new IllegalArgumentException("O horário de envio para a cozinha não pode ser negativo.");
        }
        this.enviadoCozinhaEm = enviadoCozinhaEm;
    }

    public double calcularTotal() {
        Produto produto = obterProduto();
        if (produto == null) {
            return 0.0;
        }
        return produto.obterPreco() * quantidade;
    }
}
