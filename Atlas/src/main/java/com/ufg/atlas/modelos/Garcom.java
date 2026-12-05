package com.ufg.atlas.modelos;

import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "garcons")
public class Garcom extends Funcionario {

    public Garcom() {
        super();
        this.nivel = NivelAcesso.NIVEL_2;
    }

    public Garcom(String nome) {
        super(nome, NivelAcesso.NIVEL_2);
    }

    public Garcom(int id, String nome) {
        super(id, nome, NivelAcesso.NIVEL_2);
    }
}
