package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.ComandaDao;
import com.ufg.atlas.dao.FuncionarioDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.NivelAcesso;
import com.ufg.atlas.services.FuncionarioService;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.List;
import java.util.Optional;

public class QuadroFuncionariosController {

    @FXML
    private Label lblTotal;

    @FXML
    private Label lblLogados;

    @FXML
    private Label lblAusentes;

    @FXML
    private TextField campoBusca;

    @FXML
    private ComboBox<String> comboCargo;

    @FXML
    private ComboBox<String> comboSituacao;

    @FXML
    private TableView<Funcionario> tabelaFuncionarios;

    @FXML
    private TableColumn<Funcionario, String> colunaNome;

    @FXML
    private TableColumn<Funcionario, String> colunaCodigo;

    @FXML
    private TableColumn<Funcionario, String> colunaLocalizacao;

    @FXML
    private TableColumn<Funcionario, String> colunaSituacao;

    private Funcionario funcionario;
    private FuncionarioService funcionarioService;


    @FXML
    public void initialize() {
        comboCargo.getItems().addAll("Cozinha", "Garçom", "Gerente");
        comboSituacao.getItems().addAll("Logado", "Ausente");
        colunaNome.setCellValueFactory(celula -> new SimpleStringProperty(celula.getValue().obterNome()));
        colunaCodigo.setCellValueFactory(celula -> new SimpleStringProperty(String.valueOf(celula.getValue().obterId())));
        colunaLocalizacao.setCellValueFactory(celula -> new SimpleStringProperty(nomeCargo(celula.getValue().obterNivel())));
        colunaSituacao.setCellValueFactory(celula -> new SimpleStringProperty(celula.getValue().estaLogado() ? "Logado" : "Ausente"));
    }


    public void definirFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
        try {
            funcionarioService = new FuncionarioService(new FuncionarioDao(ConexaoBanco.getConexao()),
                    new ComandaDao(ConexaoBanco.getConexao()));
            lblTotal.setText(String.valueOf(funcionarioService.listarTodos(funcionario).size()));
            lblLogados.setText(String.valueOf(funcionarioService.contarLogados(funcionario)));
            lblAusentes.setText(String.valueOf(funcionarioService.contarAusentes(funcionario)));
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        buscar();
    }


    @FXML
    private void buscar() {
        if (funcionarioService == null) {
            return;
        }
        try {
            List<Funcionario> encontrados = funcionarioService.buscar(funcionario, campoBusca.getText());
            tabelaFuncionarios.getItems().clear();
            for (Funcionario item : encontrados) {
                if (passaNosFiltros(item)) {
                    tabelaFuncionarios.getItems().add(item);
                }
            }
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    private boolean passaNosFiltros(Funcionario item) {
        String cargo = comboCargo.getValue();
        if (cargo != null && !cargo.equals(nomeCargo(item.obterNivel()))) {
            return false;
        }
        String situacao = comboSituacao.getValue();
        if (situacao != null) {
            if (situacao.equals("Logado") && !item.estaLogado()) {
                return false;
            }
            if (situacao.equals("Ausente") && item.estaLogado()) {
                return false;
            }
        }
        return true;
    }


    private String nomeCargo(NivelAcesso nivel) {
        if (nivel == NivelAcesso.NIVEL_1) {
            return "Cozinha";
        }
        if (nivel == NivelAcesso.NIVEL_2) {
            return "Garçom";
        }
        if (nivel == NivelAcesso.NIVEL_3) {
            return "Gerente";
        }
        return "Sem acesso";
    }


    @FXML
    private void limpar() {
        campoBusca.clear();
        comboCargo.setValue(null);
        comboSituacao.setValue(null);
        buscar();
    }


    @FXML
    private void abrirCadastroFuncionario() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Cadastro_Funcionario.fxml"));
            Parent tela = loader.load();
            CadastroFuncionarioController cadastroController = loader.getController();
            cadastroController.definirFuncionario(funcionario);
            Stage janela = new Stage();
            janela.setTitle("Atlas — Cadastrar funcionário");
            janela.initOwner(tabelaFuncionarios.getScene().getWindow());
            janela.initModality(Modality.WINDOW_MODAL);
            janela.setScene(new Scene(tela));
            janela.showAndWait();
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        definirFuncionario(funcionario);
    }


    @FXML
    private void excluirFuncionario() {
        if (funcionarioService == null) {
            mostrarErro("A tela ainda não recebeu o funcionário.");
            return;
        }
        Funcionario selecionado = tabelaFuncionarios.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            mostrarAviso("Selecione um funcionário na tabela.");
            return;
        }
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Excluir funcionário");
        confirmacao.setHeaderText(null);
        if (selecionado.estaLogado()) {
            confirmacao.setContentText(selecionado.obterNome() + " aparece como logado no sistema. Excluir o cadastro mesmo assim?");
        } else {
            confirmacao.setContentText("Excluir o cadastro de " + selecionado.obterNome() + "?");
        }
        Optional<ButtonType> resposta = confirmacao.showAndWait();
        if (!resposta.isPresent() || resposta.get() != ButtonType.OK) {
            return;
        }
        try {
            funcionarioService.excluir(funcionario, selecionado);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        definirFuncionario(funcionario);
    }


    @FXML
    private void voltar() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Intermediaria_Gerente.fxml"));
            Parent tela = loader.load();
            IntermediariaGerenteController controller = loader.getController();
            controller.definirFuncionario(funcionario);
            tabelaFuncionarios.getScene().setRoot(tela);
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


    private void mostrarAviso(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Aviso");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}
