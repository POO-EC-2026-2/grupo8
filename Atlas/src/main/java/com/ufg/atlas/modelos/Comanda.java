package com.ufg.atlas.modelos;

import java.util.ArrayList;

import com.j256.ormlite.field.DataType;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "comandas")
public class Comanda {

    private static int proximoId = 1;

    @DatabaseField(generatedId = true)
    private int id;

    @DatabaseField(foreign = true, foreignAutoRefresh = true, canBeNull = false)
    private Mesa mesa;

    @DatabaseField(foreign = true, foreignAutoRefresh = true, canBeNull = false)
    private Funcionario funcionario;

    @DatabaseField(canBeNull = false, dataType = DataType.ENUM_STRING)
    private StatusComanda status;

    @DatabaseField(canBeNull = false, defaultValue = "0")
    private long enviadaCozinhaEm;

    @DatabaseField(dataType = DataType.ENUM_STRING)
    private StatusPedidoCozinha statusCozinha;

    @DatabaseField(canBeNull = false, defaultValue = "0")
    private double desconto;

    private ArrayList<ItemSolicitado> itens;

    public Comanda() {
        this.itens = new ArrayList<>();
    }

    public Comanda(Mesa mesa, Funcionario funcionario) {
        if (mesa == null) {
            throw new IllegalArgumentException("A mesa não pode ser nula.");
        }
        if (funcionario == null) {
            throw new IllegalArgumentException("O funcionário responsável não pode ser nulo.");
        }
        NivelAcesso nivel = funcionario.obterNivel();
        if (nivel == null || nivel.ordinal() < NivelAcesso.NIVEL_2.ordinal()) {
            throw new SecurityException("Apenas funcionários de NIVEL_2 ou superior podem abrir/assumir uma comanda.");
        }

        this.id = proximoId++;
        this.mesa = mesa;
        this.funcionario = funcionario;
        this.itens = new ArrayList<>();
        this.status = StatusComanda.ABERTA;
        this.statusCozinha = StatusPedidoCozinha.AGUARDANDO;
    }

    public void adicionarItem(ItemSolicitado item) {
        if (item == null) {
            throw new IllegalArgumentException("O item solicitado não pode ser nulo.");
        }
        if (this.itens == null) {
            this.itens = new ArrayList<>();
        }
        if (item.obterComanda() == null) {
            item.definirComanda(this);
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

    public double calcularTotal() {
        if (this.itens == null) {
            return 0.0;
        }
        double total = 0.0;
        for (ItemSolicitado item : this.itens) {
            if (item != null) {
                total += item.calcularTotal();
            }
        }
        return total;
    }

    public StatusComanda obterStatus() {
        return status;
    }

    public void definirStatus(StatusComanda status) {
        if (status == null) {
            throw new IllegalArgumentException("O status da comanda não pode ser nulo.");
        }
        this.status = status;
    }

    public void fechar() {
        this.status = StatusComanda.FECHADA;
    }

    public Mesa obterMesa() {
        return mesa;
    }

    public Funcionario obterFuncionario() {
        return funcionario;
    }

    public int obterId() {
        return id;
    }

    public long obterEnviadaCozinhaEm() {
        return enviadaCozinhaEm;
    }

    public void definirEnviadaCozinhaEm(long enviadaCozinhaEm) {
        if (enviadaCozinhaEm < 0) {
            throw new IllegalArgumentException("O horário de envio para a cozinha não pode ser negativo.");
        }
        this.enviadaCozinhaEm = enviadaCozinhaEm;
    }

    public void definirStatusCozinha(StatusPedidoCozinha statusPedidoCozinha) {
        if (statusPedidoCozinha == null) {
            throw new IllegalArgumentException("O status da cozinha não pode ser nulo.");
        }
        this.statusCozinha = statusPedidoCozinha;
    }

    public StatusPedidoCozinha obterStatusCozinha() {
        return statusCozinha;
    }

    public double obterDesconto() {
        return desconto;
    }

    public void definirDesconto(double desconto) {
        if (desconto < 0 || desconto > 100) {
            throw new IllegalArgumentException("O desconto deve ficar entre 0 e 100%.");
        }
        this.desconto = desconto;
    }
}
