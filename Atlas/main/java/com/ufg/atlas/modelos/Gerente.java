package com.ufg.atlas.modelos;

import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "gerentes")
public class Gerente extends Funcionario {

    public Gerente() {
        super();
        this.nivel = NivelAcesso.NIVEL_3;
    }

    public Gerente(String nome) {
        super(nome, NivelAcesso.NIVEL_3);
    }

    public Gerente(int id, String nome) {
        super(id, nome, NivelAcesso.NIVEL_3);
    }
}
