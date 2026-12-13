package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.ComandaDao;
import com.ufg.atlas.dao.ItemSolicitadoDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.Garcom;
import com.ufg.atlas.modelos.Gerente;
import com.ufg.atlas.modelos.NivelAcesso;
import com.ufg.atlas.services.AutenticacaoService;
import com.ufg.atlas.services.PedidoService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginGarcomController {

    @FXML
    private TextField campoEmail;

    @FXML
    private PasswordField campoSenha;

    @FXML
    private Label mensagemErro;

    private AutenticacaoService autenticacaoService;

    public void definirAutenticacaoService(AutenticacaoService autenticacaoService) {
        this.autenticacaoService = autenticacaoService;
    }

    @FXML
    private void confirmarLogin() {
        mensagemErro.setText("");
        if (autenticacaoService == null) {
            mensagemErro.setText("O serviço de login não foi inicializado.");
            return;
        }

        try {
            Funcionario funcionario = autenticacaoService.autenticar(
                    campoEmail.getText(), campoSenha.getText());
            if (funcionario == null) {
                mensagemErro.setText("E-mail ou senha inválidos.");
                campoSenha.clear();
                return;
            }
            abrirTelaDoFuncionario(funcionario);
        } catch (Exception erro) {
            mostrarErro("Não foi possível realizar o login.", erro);
        }
    }

    @FXML
    private void limparCampos() {
        campoEmail.clear();
        campoSenha.clear();
        mensagemErro.setText("");
    }

    private void abrirTelaDoFuncionario(Funcionario funcionario) throws Exception {
        Stage stage = (Stage) campoEmail.getScene().getWindow();
        switch (funcionario.obterNivel()) {
            case NIVEL_1 -> abrirCozinha(funcionario);
            case NIVEL_2 -> abrirInterface(
                    "/com/ufg/atlas/views/Interface_Principal.fxml",
                    "Atlas — Garçom",
                    controller -> ((GarcomController) controller)
                            .definirFuncionario(new Garcom(funcionario.obterId(), funcionario.obterNome())));
            case NIVEL_3 -> abrirInterface(
                    "/com/ufg/atlas/views/Interface_Intermediaria_Gerente.fxml",
                    "Atlas — Gerente",
                    controller -> ((IntermediariaGerenteController) controller)
                            .definirFuncionario(new Gerente(funcionario.obterId(), funcionario.obterNome())));
            case NIVEL_0 -> {
                autenticacaoService.sair(funcionario);
                mensagemErro.setText("Este funcionário ainda não tem acesso ao sistema.");
                return;
            }
        }
        registrarFechamento(stage, funcionario);
    }

    private void registrarFechamento(Stage stage, Funcionario funcionario) {
        stage.setOnCloseRequest(evento -> {
            if (stage.getScene() != null && stage.getScene().lookup("#campoEmail") != null) {
                return;
            }
            try {
                autenticacaoService.sair(funcionario);
            } catch (Exception erro) {
                mostrarErro("Não foi possível registrar a saída do funcionário.", erro);
            }
        });
    }

    private void abrirCozinha(Funcionario funcionario) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(
                "/com/ufg/atlas/views/Interface_Inicial_Cozinha.fxml"));
        Parent tela = loader.load();
        CozinhaController controller = loader.getController();
        controller.definirFuncionario(funcionario);
        controller.definirPedidoService(new PedidoService(
                new ComandaDao(ConexaoBanco.getConexao()),
                new ItemSolicitadoDao(ConexaoBanco.getConexao())));

        Stage stage = (Stage) campoEmail.getScene().getWindow();
        stage.setTitle("Atlas — Cozinha");
        stage.setScene(new Scene(tela));
        stage.setMinWidth(800);
        stage.setMinHeight(500);
        stage.setOnHidden(evento -> controller.pararAtualizacao());
    }

    private void abrirInterface(String caminho, String titulo,
                                java.util.function.Consumer<Object> configurarController)
            throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(caminho));
        Parent tela = loader.load();
        configurarController.accept(loader.getController());

        Stage stage = (Stage) campoEmail.getScene().getWindow();
        stage.setTitle(titulo);
        stage.setScene(new Scene(tela));
        stage.setMinWidth(600);
        stage.setMinHeight(400);
    }

    private void mostrarErro(String mensagem, Exception erro) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Erro de login");
        alerta.setHeaderText(mensagem);
        alerta.setContentText(erro.getMessage() == null ? "Tente novamente." : erro.getMessage());
        alerta.showAndWait();
    }
}
