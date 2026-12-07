package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.ComandaDao;
import com.ufg.atlas.dao.MesaDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.LocalizacaoMesa;
import com.ufg.atlas.modelos.Mesa;
import com.ufg.atlas.modelos.StatusComanda;
import com.ufg.atlas.modelos.StatusMesa;
import com.ufg.atlas.services.ComandaService;
import com.ufg.atlas.services.MesaService;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GerenteController {

    @FXML
    private Label totalMesas;

    @FXML
    private Label mesasLivres;

    @FXML
    private Label mesasOcupadas;

    @FXML
    private Label mesasPreConta;

    @FXML
    private TextField campoNumeroMesa;

    @FXML
    private ComboBox<StatusMesa> comboEstados;

    @FXML
    private ComboBox<LocalizacaoMesa> comboLocalizacao;

    @FXML
    private TableView<Mesa> tabelaMesas;

    @FXML
    private TableColumn<Mesa, String> colunaNumero;

    @FXML
    private TableColumn<Mesa, String> colunaLocalizacao;

    @FXML
    private TableColumn<Mesa, String> colunaEstado;

    @FXML
    private TableColumn<Mesa, String> colunaGarcom;

    private Funcionario funcionario;
    private MesaService mesaService;
    private ComandaService comandaService;
    private List<Comanda> comandasAbertas = new ArrayList<>();


    @FXML
    public void initialize() {
        colunaNumero.setCellValueFactory(celula -> new SimpleStringProperty(String.valueOf(celula.getValue().obterNumero())));
        colunaLocalizacao.setCellValueFactory(celula -> new SimpleStringProperty(String.valueOf(celula.getValue().obterLocalizacao())));
        colunaEstado.setCellValueFactory(celula -> new SimpleStringProperty(String.valueOf(celula.getValue().obterStatus())));
        colunaGarcom.setCellValueFactory(celula -> new SimpleStringProperty(nomeGarcom(celula.getValue())));
        comboEstados.getItems().addAll(StatusMesa.values());
        comboLocalizacao.getItems().addAll(LocalizacaoMesa.values());

        tabelaMesas.setOnMouseClicked(evento -> {
            Mesa mesa = tabelaMesas.getSelectionModel().getSelectedItem();
            if (evento.getClickCount() == 2 && mesa != null) {
                abrirMesa(mesa.obterNumero());
            }
        });
    }


    private void abrirMesa(int numero) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Mesas_Gerente.fxml"));
            Parent tela = loader.load();
            MesaController mesaController = loader.getController();
            mesaController.definirFuncionario(funcionario);
            mesaController.carregarMesa(numero);
            tabelaMesas.getScene().setRoot(tela);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    public void definirFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
        try {
            mesaService = new MesaService(new MesaDao(ConexaoBanco.getConexao()));
            comandaService = new ComandaService(new ComandaDao(ConexaoBanco.getConexao()));
            comandasAbertas = comandaService.listarAbertas(funcionario);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        carregarTabela();
        atualizarContadores();
    }


    private String nomeGarcom(Mesa mesa) {
        for (Comanda comanda : comandasAbertas) {
            if (comanda.obterMesa() != null && comanda.obterMesa().obterNumero() == mesa.obterNumero()) {
                return comanda.obterFuncionario().obterNome();
            }
        }
        return "--";
    }


    private void carregarTabela() {
        try {
            List<Mesa> mesas = mesaService.listarTodas(funcionario);
            tabelaMesas.getItems().setAll(mesas);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    private void atualizarContadores() {
        try {
            totalMesas.setText(String.valueOf(mesaService.listarTodas(funcionario).size()));
            mesasLivres.setText(String.valueOf(mesaService.listarMesasLivres(funcionario).size()));
            mesasOcupadas.setText(String.valueOf(mesaService.listarMesasOcupadas(funcionario).size()));
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
        int preConta = 0;
        for (Comanda comanda : comandasAbertas) {
            if (comanda.obterStatus() == StatusComanda.PAGAMENTO_PENDENTE) {
                preConta++;
            }
        }
        mesasPreConta.setText(String.valueOf(preConta));
    }


    @FXML
    private void filtrarPorEstado() {
        aplicarFiltros();
    }


    @FXML
    private void filtrarPorLocalizacao() {
        aplicarFiltros();
    }


    private void aplicarFiltros() {
        if (mesaService == null) {
            mostrarErro("A tela ainda não recebeu o funcionário.");
            return;
        }
        try {
            List<Mesa> mesas = mesaService.listarComFiltros(funcionario, comboEstados.getValue(), comboLocalizacao.getValue());
            tabelaMesas.getItems().setAll(mesas);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    @FXML
    private void buscarMesa() {
        if (mesaService == null) {
            mostrarErro("A tela ainda não recebeu o funcionário.");
            return;
        }
        int numero;
        try {
            numero = Integer.parseInt(campoNumeroMesa.getText().trim());
        } catch (NumberFormatException erro) {
            mostrarErro("O número da mesa deve ser um número inteiro.");
            return;
        }
        try {
            Mesa mesa = mesaService.buscarPorNumero(funcionario, numero);
            if (mesa == null) {
                mostrarAviso("Mesa " + numero + " não encontrada.");
                return;
            }
            tabelaMesas.getItems().setAll(mesa);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    @FXML
    private void limparFiltros() {
        comboEstados.setValue(null);
        comboLocalizacao.setValue(null);
        campoNumeroMesa.clear();
        if (mesaService == null) {
            mostrarErro("A tela ainda não recebeu o funcionário.");
            return;
        }
        carregarTabela();
    }


    @FXML
    private void adicionarMesa() {
        if (mesaService == null) {
            mostrarErro("A tela ainda não recebeu o funcionário.");
            return;
        }
        TextInputDialog dialogo = new TextInputDialog();
        dialogo.setTitle("Adicionar mesa");
        dialogo.setHeaderText(null);
        dialogo.setContentText("Número da nova mesa:");
        Optional<String> resposta = dialogo.showAndWait();
        if (!resposta.isPresent()) {
            return;
        }

        int numero;
        try {
            numero = Integer.parseInt(resposta.get().trim());
        } catch (NumberFormatException erro) {
            mostrarErro("O número da mesa deve ser um número inteiro.");
            return;
        }

        ChoiceDialog<LocalizacaoMesa> dialogoLocalizacao = new ChoiceDialog<>(LocalizacaoMesa.INTERNA, LocalizacaoMesa.values());
        dialogoLocalizacao.setTitle("Adicionar mesa");
        dialogoLocalizacao.setHeaderText(null);
        dialogoLocalizacao.setContentText("Localização da mesa " + numero + ":");
        Optional<LocalizacaoMesa> localizacao = dialogoLocalizacao.showAndWait();
        if (!localizacao.isPresent()) {
            return;
        }
        try {
            mesaService.cadastrarMesa(funcionario, numero, localizacao.get());
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        carregarTabela();
        atualizarContadores();
    }


    @FXML
    private void retirarMesa() {
        if (mesaService == null) {
            mostrarErro("A tela ainda não recebeu o funcionário.");
            return;
        }
        Mesa mesa = tabelaMesas.getSelectionModel().getSelectedItem();
        if (mesa == null) {
            mostrarAviso("Selecione na tabela a mesa que deseja retirar.");
            return;
        }
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Retirar mesa");
        confirmacao.setHeaderText(null);
        confirmacao.setContentText("Retirar a mesa " + mesa.obterNumero() + " do sistema?");
        Optional<ButtonType> resposta = confirmacao.showAndWait();
        if (!resposta.isPresent() || resposta.get() != ButtonType.OK) {
            return;
        }
        try {
            mesaService.excluirMesa(funcionario, mesa.obterNumero());
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        carregarTabela();
        atualizarContadores();
    }


    @FXML
    private void voltarInicio() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Intermediaria_Gerente.fxml"));
            Parent tela = loader.load();
            IntermediariaGerenteController intermediariaController = loader.getController();
            intermediariaController.definirFuncionario(funcionario);
            tabelaMesas.getScene().setRoot(tela);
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
