package com.ufg.atlas.modelos;

import com.j256.ormlite.field.DataType;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "alimentos")
public class Alimento extends Produto {

    @DatabaseField(canBeNull = false, dataType = DataType.ENUM_STRING)
    private CategoriaAlimento categoria;

    @DatabaseField
    private int quantidadePessoasAtendidas;

    protected Alimento() {
    }

    public Alimento(String nome, String descricao, double preco,
                    CategoriaAlimento categoria, int quantidadePessoasAtendidas) {
        super(nome, descricao, preco);
        this.categoria = categoria;
        this.quantidadePessoasAtendidas = quantidadePessoasAtendidas;
    }

    public Alimento(int id, String nome, String descricao, double preco,
                    CategoriaAlimento categoria, int quantidadePessoasAtendidas) {
        super(id, nome, descricao, preco);
        this.categoria = categoria;
        this.quantidadePessoasAtendidas = quantidadePessoasAtendidas;
    }

    public CategoriaAlimento obterCategoria() {
        return categoria;
    }

    public void definirCategoria(CategoriaAlimento categoria) {
        this.categoria = categoria;
    }

    public int obterQuantidadePessoasAtendidas() {
        return quantidadePessoasAtendidas;
    }

    public void definirQuantidadePessoasAtendidas(int quantidadePessoasAtendidas) {
        this.quantidadePessoasAtendidas = quantidadePessoasAtendidas;
    }
}
