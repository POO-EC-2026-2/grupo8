package com.ufg.atlas.modelos;

import com.j256.ormlite.field.DataType;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "funcionarios")
public class Funcionario {

    @DatabaseField(generatedId = true)
    protected int id;

    @DatabaseField(canBeNull = false, dataType = DataType.ENUM_STRING)
    protected NivelAcesso nivel;

    @DatabaseField(canBeNull = false, dataType = DataType.STRING)
    protected String nome;

    public Funcionario() {
    }

    public Funcionario(String nome) {
        this(nome, NivelAcesso.NIVEL_1);
    }

    public Funcionario(String nome, NivelAcesso nivel) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do funcionário não pode ser vazio.");
        }
        if (nivel == null) {
            throw new IllegalArgumentException("O nível de acesso do funcionário não pode ser nulo.");
        }
        this.nome = nome.trim();
        this.nivel = nivel;
    }

    public Funcionario(int id, String nome, NivelAcesso nivel) {
        this(nome, nivel);
        this.id = id;
    }

    public Funcionario(String trim, String emailNormalizado, String s, NivelAcesso nivel) {
    }

    public int obterId() {
        return id;
    }

    public void definirId(int id) {
        this.id = id;
    }

    public String obterNome() {
        return nome;
    }

    public void definirNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do funcionário não pode ser vazio.");
        }
        this.nome = nome.trim();
    }

    public NivelAcesso obterNivel() {
        return nivel;
    }

    public void definirNivel(NivelAcesso nivel) {
        if (nivel == null) {
            throw new IllegalArgumentException("O nível de acesso do funcionário não pode ser nulo.");
        }
        this.nivel = nivel;
    }

    public String obterSenhaHash() {
        return "";
    }
}
