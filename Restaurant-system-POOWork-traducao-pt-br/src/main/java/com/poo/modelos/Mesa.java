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

    public Mesa() {
    }

    public Mesa(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("O número da mesa deve ser maior que zero.");
        }
        this.numero = numero;
        this.status = StatusMesa.LIVRE;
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
}
