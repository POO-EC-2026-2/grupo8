package com.ufg.atlas.controllers;

import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Mesa;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.function.Consumer;

public class IconeMesaController {

    @FXML
    private Label lblStatus;

    @FXML
    private Label lblMesa;

    @FXML
    private Label lblValor;

    @FXML
    private Label lblGarcom;

    @FXML
    private Label lblId;

    private Mesa mesa;
    private Consumer<Integer> acaoClique;


    public void definirAcaoClique(Consumer<Integer> acaoClique) {
        this.acaoClique = acaoClique;
    }


    public void exibirMesa(Mesa mesa, Comanda comanda, double total) {
        this.mesa = mesa;
        lblMesa.setText("Mesa " + mesa.obterNumero());
        lblStatus.setText(String.valueOf(mesa.obterStatus()));
        lblValor.setText("R$ " + String.format("%.2f", total));
        if (comanda != null) {
            lblGarcom.setText(comanda.obterFuncionario().obterNome());
            lblId.setText("Comanda #" + comanda.obterId());
        } else {
            lblGarcom.setText("--");
            lblId.setText("--");
        }
    }


    @FXML
    private void clicarIcone() {
        if (mesa != null && acaoClique != null) {
            acaoClique.accept(mesa.obterNumero());
        }
    }
}
