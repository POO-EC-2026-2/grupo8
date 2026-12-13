package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.FuncionarioDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.NivelAcesso;
import com.ufg.atlas.services.FuncionarioService;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.StringConverter;

public class CadastroFuncionarioController {

    @FXML
    private TextField campoNome;

    @FXML
    private TextField campoEmail;

    @FXML
    private PasswordField campoSenha;

    @FXML
    private ComboBox<NivelAcesso> comboCargo;

    private Funcionario funcionario;
    private FuncionarioService funcionarioService;


    @FXML
    public void initialize() {
        comboCargo.getItems().addAll(NivelAcesso.NIVEL_1, NivelAcesso.NIVEL_2, NivelAcesso.NIVEL_3);
        comboCargo.setConverter(new StringConverter<NivelAcesso>() {
            @Override
            public String toString(NivelAcesso nivel) {
                if (nivel == NivelAcesso.NIVEL_1) return "Cozinha";
                if (nivel == NivelAcesso.NIVEL_2) return "Garçom";
                if (nivel == NivelAcesso.NIVEL_3) return "Gerente";
                return "";
            }

            @Override
            public NivelAcesso fromString(String texto) {
                return null;
            }
        });
    }


    public void definirFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
        try {
            funcionarioService = new FuncionarioService(new FuncionarioDao(ConexaoBanco.getConexao()));
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    @FXML
    private void cadastrar() {
        if (funcionarioService == null) {
            mostrarErro("A tela ainda não recebeu o funcionário.");
            return;
        }
        if (comboCargo.getValue() == null) {
            mostrarAviso("Escolha o cargo do funcionário.");
            return;
        }
        try {
            funcionarioService.cadastrar(funcionario, campoNome.getText(), campoEmail.getText(), campoSenha.getText(), comboCargo.getValue());
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        fechar();
    }


    @FXML
    private void cancelar() {
        fechar();
    }


    private void fechar() {
        Stage janela = (Stage) campoNome.getScene().getWindow();
        janela.close();
    }


    private void mostrarErro(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Erro");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }


    private void mostrarAviso(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Aviso");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}
