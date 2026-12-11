package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.ComandaDao;
import com.ufg.atlas.dao.ItemSolicitadoDao;
import com.ufg.atlas.dao.MesaDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.services.ComandaService;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DescontoController {

    @FXML
    private TextField campoDesconto;

    private Funcionario funcionario;
    private Comanda comanda;
    private ComandaService comandaService;


    public void definirComanda(Funcionario funcionario, Comanda comanda) {
        this.funcionario = funcionario;
        this.comanda = comanda;
        if (comanda.obterDesconto() > 0) {
            campoDesconto.setText(String.valueOf(comanda.obterDesconto()));
        }
        try {
            comandaService = new ComandaService(new ComandaDao(ConexaoBanco.getConexao()), new MesaDao(ConexaoBanco.getConexao()), new ItemSolicitadoDao(ConexaoBanco.getConexao()));
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    @FXML
    private void confirmar() {
        double porcentagem;
        try {
            porcentagem = Double.parseDouble(campoDesconto.getText().trim().replace(",", "."));
        } catch (NumberFormatException erro) {
            mostrarErro("Digite um número de 0 a 100.");
            return;
        }
        if (porcentagem < 0 || porcentagem > 100) {
            mostrarErro("O desconto deve ficar entre 0 e 100%.");
            return;
        }
        try {
            comandaService.aplicarDesconto(funcionario, comanda, porcentagem);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        fecharJanela();
    }


    @FXML
    private void cancelar() {
        fecharJanela();
    }


    private void fecharJanela() {
        Stage janela = (Stage) campoDesconto.getScene().getWindow();
        janela.close();
    }


    private void mostrarErro(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Erro");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}
