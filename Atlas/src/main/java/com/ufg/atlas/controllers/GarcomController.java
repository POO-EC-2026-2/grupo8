package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.ComandaDao;
import com.ufg.atlas.dao.FuncionarioDao;
import com.ufg.atlas.dao.MesaDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.LocalizacaoMesa;
import com.ufg.atlas.modelos.Mesa;
import com.ufg.atlas.modelos.StatusComanda;
import com.ufg.atlas.modelos.StatusMesa;
import com.ufg.atlas.services.AutenticacaoService;
import com.ufg.atlas.services.ComandaService;
import com.ufg.atlas.services.MesaService;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

public class GarcomController {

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
    private Timeline atualizacao;
    private Integer mesaBuscada;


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
        iniciarAtualizacao();
    }


    private void iniciarAtualizacao() {
        atualizacao = new Timeline(new KeyFrame(Duration.seconds(10), evento -> Platform.runLater(() -> recarregarComandas())));
        atualizacao.setCycleCount(Timeline.INDEFINITE);
        atualizacao.play();
    }


    private void recarregarComandas() {
        if (tabelaMesas.getScene() == null || tabelaMesas.getScene().getWindow() == null
                || !tabelaMesas.getScene().getWindow().isShowing()) {
            pararAtualizacao();
            return;
        }
        try {
            comandasAbertas = comandaService.listarAbertas(funcionario);
            tabelaMesas.getItems().setAll(listarMesasDaTela());
        } catch (Exception erro) {
            pararAtualizacao();
            mostrarErro(erro.getMessage());
            return;
        }
        atualizarContadores();
    }


    private List<Mesa> listarMesasDaTela() throws Exception {
        if (mesaBuscada != null) {
            List<Mesa> encontrada = new ArrayList<>();
            Mesa mesa = mesaService.buscarPorNumero(funcionario, mesaBuscada);
            if (mesa != null) {
                encontrada.add(mesa);
            }
            return encontrada;
        }
        if (comboEstados.getValue() != null || comboLocalizacao.getValue() != null) {
            return mesaService.listarComFiltros(funcionario, comboEstados.getValue(), comboLocalizacao.getValue());
        }
        return mesaService.listarTodas(funcionario);
    }


    public void pararAtualizacao() {
        if (atualizacao != null) {
            atualizacao.stop();
        }
    }


    private void carregarTabela() {
        try {
            List<Mesa> mesas = mesaService.listarTodas(funcionario);
            tabelaMesas.getItems().setAll(mesas);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    private String nomeGarcom(Mesa mesa) {
        for (Comanda comanda : comandasAbertas) {
            if (comanda.obterMesa() != null && comanda.obterMesa().obterNumero() == mesa.obterNumero()) {
                return comanda.obterFuncionario().obterNome();
            }
        }
        return "--";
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
        mesaBuscada = null;
        campoNumeroMesa.clear();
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
            mesaBuscada = numero;
            tabelaMesas.getItems().setAll(mesa);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    @FXML
    private void limparFiltros() {
        mesaBuscada = null;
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
    private void abrirCelular() {
        if (funcionario == null) {
            mostrarErro("A tela ainda não recebeu o funcionário.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Mobile_Garcom.fxml"));
            Parent tela = loader.load();
            GarcomMobileController mobileController = loader.getController();
            mobileController.definirFuncionario(funcionario);
            Stage janela = new Stage();
            janela.setTitle("Atlas — Celular");
            janela.setScene(new Scene(tela, 360, 650));
            janela.show();
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    @FXML
    private void sair() {
        pararAtualizacao();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Login.fxml"));
            Parent tela = loader.load();
            LoginGarcomController loginController = loader.getController();
            AutenticacaoService autenticacaoService = new AutenticacaoService(new FuncionarioDao(ConexaoBanco.getConexao()));
            autenticacaoService.sair(funcionario);
            loginController.definirAutenticacaoService(autenticacaoService);
            fecharJanelasDoCelular();
            ((Stage) tabelaMesas.getScene().getWindow()).setTitle("Atlas — Login");
            tabelaMesas.getScene().setRoot(tela);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    private void fecharJanelasDoCelular() {
        Window janelaPrincipal = tabelaMesas.getScene().getWindow();
        for (Window janela : new ArrayList<>(Window.getWindows())) {
            if (janela != janelaPrincipal && janela instanceof Stage) {
                ((Stage) janela).close();
            }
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
