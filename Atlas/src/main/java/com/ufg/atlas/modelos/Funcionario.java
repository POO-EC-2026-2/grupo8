package com.ufg.atlas.modelos;

import com.j256.ormlite.field.DataType;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "funcionarios")
public class Funcionario
{

    @DatabaseField(generatedId = true)
    protected int id;

    @DatabaseField(canBeNull = false, dataType = DataType.ENUM_STRING)
    protected NivelAcesso nivel;
    
    @DatabaseField(canBeNull = false, dataType = DataType.STRING)
    protected String nome;

    @DatabaseField(dataType = DataType.STRING)
    protected String email;

    @DatabaseField(dataType = DataType.STRING)
    protected String senhaHash;

    public Funcionario(){}

    public Funcionario( String nome) {
        this.nome = nome;
    }

    public Funcionario(String nome, String email, String senhaHash, NivelAcesso nivel) {
        this.nome = nome;
        this.email = email;
        this.senhaHash = senhaHash;
        this.nivel = nivel;
    }

    public String obterNome() {
        return nome;
    }

    public void definirNome(String nome) {
        this.nome = nome;
    }

    public NivelAcesso obterNivel() {
        return nivel;
    }

    public String obterEmail() {
        return email;
    }

    public void definirEmail(String email) {
        this.email = email;
    }

    public String obterSenhaHash() {
        return senhaHash;
    }

    public void definirSenhaHash(String senhaHash) {
        this.senhaHash = senhaHash;
    }
}
