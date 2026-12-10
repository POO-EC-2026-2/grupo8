package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.FuncionarioDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.services.AutenticacaoService;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class IntermediariaGerenteController {

    @FXML
    private Label nomeGerente;

    private Funcionario funcionario;


    public void definirFuncionario(Funcionario funcionario) {
        if (funcionario == null) {
            mostrarErro("O funcionário não pode ser nulo.");
            return;
        }
        this.funcionario = funcionario;
        nomeGerente.setText(funcionario.obterNome());
    }


    @FXML
    private void consultarMesas() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Principal_Gerente.fxml"));
            Parent tela = loader.load();
            GerenteController gerenteController = loader.getController();
            gerenteController.definirFuncionario(funcionario);
            nomeGerente.getScene().setRoot(tela);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    @FXML
    private void abrirQuadroFuncionarios() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_QuadroF.fxml"));
            Parent tela = loader.load();
            QuadroFuncionariosController quadroController = loader.getController();
            quadroController.definirFuncionario(funcionario);
            nomeGerente.getScene().setRoot(tela);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }

    @FXML
    private void abrirCardapio(){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Cardapio_Gerente.fxml"));
            Parent tela = loader.load();
            CardapioController cardapioController = loader.getController();
            cardapioController.definirFuncionario(funcionario);
            cardapioController.ConfigurarModo(true);
            nomeGerente.getScene().setRoot(tela);
        }
        catch(Exception erro){
            mostrarErro(erro.getMessage());
        }
    }


    @FXML
    private void sair() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Login.fxml"));
            Parent tela = loader.load();
            LoginGarcomController loginController = loader.getController();
            AutenticacaoService autenticacaoService = new AutenticacaoService(new FuncionarioDao(ConexaoBanco.getConexao()));
            autenticacaoService.sair(funcionario);
            loginController.definirAutenticacaoService(autenticacaoService);
            ((Stage) nomeGerente.getScene().getWindow()).setTitle("Atlas — Login");
            nomeGerente.getScene().setRoot(tela);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    private void mostrarErro(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Erro");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}
