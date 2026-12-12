package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.ComandaDao;
import com.ufg.atlas.dao.ItemSolicitadoDao;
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

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.FlowPane;
import javafx.util.Duration;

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
    private FlowPane painelMesas;

    private Funcionario funcionario;
    private MesaService mesaService;
    private ComandaService comandaService;
    private List<Comanda> comandasAbertas = new ArrayList<>();
    private Timeline atualizacao;
    private Integer mesaBuscada;


    @FXML
    public void initialize() {
        comboEstados.getItems().addAll(StatusMesa.values());
        comboLocalizacao.getItems().addAll(LocalizacaoMesa.values());
    }


    private void abrirMesa(int numero) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Mesas_Gerente.fxml"));
            Parent tela = loader.load();
            MesaController mesaController = loader.getController();
            mesaController.definirFuncionario(funcionario);
            mesaController.carregarMesa(numero);
            painelMesas.getScene().setRoot(tela);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    public void definirFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
        try {
            mesaService = new MesaService(new MesaDao(ConexaoBanco.getConexao()));
            comandaService = new ComandaService(new ComandaDao(ConexaoBanco.getConexao()), new MesaDao(ConexaoBanco.getConexao()), new ItemSolicitadoDao(ConexaoBanco.getConexao()));
            comandasAbertas = comandaService.listarAbertas(funcionario);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        carregarMesas();
        iniciarAtualizacao();
    }


    private void iniciarAtualizacao() {
        atualizacao = new Timeline(new KeyFrame(Duration.seconds(10), evento -> Platform.runLater(() -> recarregarComandas())));
        atualizacao.setCycleCount(Timeline.INDEFINITE);
        atualizacao.play();
    }


    private void recarregarComandas() {
        if (painelMesas.getScene() == null || painelMesas.getScene().getWindow() == null
                || !painelMesas.getScene().getWindow().isShowing()) {
            pararAtualizacao();
            return;
        }
        try {
            comandasAbertas = comandaService.listarAbertas(funcionario);
            mostrarIcones(listarMesasDaTela());
        } catch (Exception erro) {
            pararAtualizacao();
            mostrarErro(erro.getMessage());
        }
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


    private Comanda buscarComandaDaMesa(Mesa mesa) {
        for (Comanda comanda : comandasAbertas) {
            if (comanda.obterMesa() != null && comanda.obterMesa().obterNumero() == mesa.obterNumero()) {
                return comanda;
            }
        }
        return null;
    }


    private void carregarMesas() {
        try {
            List<Mesa> mesas = mesaService.listarTodas(funcionario);
            mostrarIcones(mesas);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    private void mostrarIcones(List<Mesa> mesas) {
        painelMesas.getChildren().clear();
        for (Mesa mesa : mesas) {
            try {
                painelMesas.getChildren().add(criarIcone(mesa));
            } catch (Exception erro) {
                mostrarErro(erro.getMessage());
                return;
            }
        }
        atualizarContadores();
    }


    private Node criarIcone(Mesa mesa) throws Exception {
        String arquivo = "Icone_Mesas_Internas_Gerente.fxml";
        if (mesa.obterLocalizacao() == LocalizacaoMesa.EXTERNA) {
            arquivo = "Icone_Mesas_Externas_Gerente.fxml";
        } else if (mesa.obterLocalizacao() == LocalizacaoMesa.EMPORIO) {
            arquivo = "Icone_Mesas_Emporio_Gerente.fxml";
        }
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/" + arquivo));
        Node icone = loader.load();
        IconeMesaController iconeController = loader.getController();
        Comanda comanda = buscarComandaDaMesa(mesa);
        double total = 0;
        if (comanda != null) {
            total = comandaService.calcularTotal(funcionario, comanda);
        }
        iconeController.exibirMesa(mesa, comanda, total);
        iconeController.definirAcaoClique(numero -> abrirMesa(numero));
        return icone;
    }


    private void atualizarContadores() {
        List<Mesa> mesas;
        try {
            mesas = mesaService.listarTodas(funcionario);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        int livres = 0;
        int ocupadas = 0;
        int preConta = 0;
        for (Mesa mesa : mesas) {
            if (mesa.obterStatus() == StatusMesa.LIVRE) {
                livres++;
            }
            if (mesa.obterStatus() == StatusMesa.OCUPADA) {
                ocupadas++;
            }
            Comanda comanda = buscarComandaDaMesa(mesa);
            if (comanda != null && comanda.obterStatus() == StatusComanda.PAGAMENTO_PENDENTE) {
                preConta++;
            }
        }
        totalMesas.setText(String.valueOf(mesas.size()));
        mesasLivres.setText(String.valueOf(livres));
        mesasOcupadas.setText(String.valueOf(ocupadas));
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
            mostrarIcones(mesas);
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
            List<Mesa> encontrada = new ArrayList<>();
            encontrada.add(mesa);
            mostrarIcones(encontrada);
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
        carregarMesas();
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
        carregarMesas();
    }


    @FXML
    private void retirarMesa() {
        if (mesaService == null) {
            mostrarErro("A tela ainda não recebeu o funcionário.");
            return;
        }
        TextInputDialog dialogo = new TextInputDialog();
        dialogo.setTitle("Retirar mesa");
        dialogo.setHeaderText(null);
        dialogo.setContentText("Número da mesa que deseja retirar:");
        Optional<String> numeroDigitado = dialogo.showAndWait();
        if (!numeroDigitado.isPresent()) {
            return;
        }

        int numero;
        try {
            numero = Integer.parseInt(numeroDigitado.get().trim());
        } catch (NumberFormatException erro) {
            mostrarErro("O número da mesa deve ser um número inteiro.");
            return;
        }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Retirar mesa");
        confirmacao.setHeaderText(null);
        confirmacao.setContentText("Retirar a mesa " + numero + " do sistema?");
        Optional<ButtonType> resposta = confirmacao.showAndWait();
        if (!resposta.isPresent() || resposta.get() != ButtonType.OK) {
            return;
        }
        try {
            mesaService.excluirMesa(funcionario, numero);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        carregarMesas();
    }


    @FXML
    private void voltarInicio() {
        pararAtualizacao();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Intermediaria_Gerente.fxml"));
            Parent tela = loader.load();
            IntermediariaGerenteController intermediariaController = loader.getController();
            intermediariaController.definirFuncionario(funcionario);
            painelMesas.getScene().setRoot(tela);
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
