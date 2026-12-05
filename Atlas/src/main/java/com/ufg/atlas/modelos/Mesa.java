package com.ufg.atlas.modelos;

import com.j256.ormlite.field.DataType;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "mesas")
public class Mesa {

    @DatabaseField(id = true, canBeNull = false, dataType = DataType.INTEGER)
    private int numero;

    @DatabaseField(canBeNull = false, dataType = DataType.ENUM_STRING)
    private StatusMesa status;

    @DatabaseField(canBeNull = false, dataType = DataType.ENUM_STRING, defaultValue = "INTERNA")
    private LocalizacaoMesa localizacao;

    public Mesa() {
    }

    public Mesa(int numero) {
        this(numero, LocalizacaoMesa.INTERNA);
    }

    public Mesa(int numero, LocalizacaoMesa localizacao) {
        if (numero <= 0) {
            throw new IllegalArgumentException("O número da mesa deve ser maior que zero.");
        }
        if (localizacao == null) {
            throw new IllegalArgumentException("A localização da mesa não pode ser nula.");
        }
        this.numero = numero;
        this.status = StatusMesa.LIVRE;
        this.localizacao = localizacao;
    }

    public StatusMesa obterStatus() {
        return status;
    }

    public void definirStatus(StatusMesa status) {
        if (status == null) {
            throw new IllegalArgumentException("O status da mesa não pode ser nulo.");
        }
        this.status = status;
    }

    public int obterNumero() {
        return numero;
    }

    public void definirNumero(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("O número da mesa deve ser maior que zero.");
        }
        this.numero = numero;
    }

    public int obterId() {
        return numero;
    }

    public LocalizacaoMesa obterLocalizacao() {
        return localizacao;
    }

    public void definirLocalizacao(LocalizacaoMesa localizacao) {
        if (localizacao == null) {
            throw new IllegalArgumentException("A localização da mesa não pode ser nula.");
        }
        this.localizacao = localizacao;
    }
}
