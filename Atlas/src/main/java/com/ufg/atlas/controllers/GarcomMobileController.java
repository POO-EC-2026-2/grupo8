package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.MesaDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.LocalizacaoMesa;
import com.ufg.atlas.modelos.Mesa;
import com.ufg.atlas.services.MesaService;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.List;

public class GarcomMobileController {

    @FXML
    private TextField txtBuscarMesa;

    @FXML
    private Label qtdInterna;

    @FXML
    private Label qtdExterna;

    @FXML
    private Label qtdEmporio;

    @FXML
    private TilePane cardsInterna;

    @FXML
    private TilePane cardsExterna;

    @FXML
    private TilePane cardsEmporio;

    @FXML
    private VBox exemploInterna;

    @FXML
    private VBox exemploExterna;

    @FXML
    private VBox exemploEmporio;

    private Funcionario funcionario;


    @FXML
    public void inicializar() {
        exemploInterna.setVisible(false);
        exemploExterna.setVisible(false);
        exemploEmporio.setVisible(false);
    }


    public void definirFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
        carregarMesas();
    }


    private void carregarMesas() {
        if (funcionario == null) {
            mostrarErro("A tela ainda não recebeu o funcionário.");
            return;
        }
        try {
            MesaService mesaService = new MesaService(new MesaDao(ConexaoBanco.getConexao()));
            mostrarMesas(mesaService.listarComFiltros(funcionario, null, LocalizacaoMesa.INTERNA),
                    qtdInterna, cardsInterna, "Interface_Card_Mobile_Mesa_Interna.fxml");
            mostrarMesas(mesaService.listarComFiltros(funcionario, null, LocalizacaoMesa.EXTERNA),
                    qtdExterna, cardsExterna, "Interface_Card_Mobile_Mesa_Externa.fxml");
            mostrarMesas(mesaService.listarComFiltros(funcionario, null, LocalizacaoMesa.EMPORIO),
                    qtdEmporio, cardsEmporio, "Interface_Card_Mobile_Mesa_Emporio.fxml");
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    private void mostrarMesas(List<Mesa> mesas, Label quantidade, TilePane cards, String arquivoCard) throws Exception {
        quantidade.setText(String.valueOf(mesas.size()));
        cards.getChildren().clear();
        for (Mesa mesa : mesas) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/" + arquivoCard));
            Parent card = loader.load();
            CardMesaMobileController cardController = loader.getController();
            cardController.exibirMesa(mesa);
            int numero = mesa.obterNumero();
            card.setOnMouseClicked(evento -> abrirMesaDoCard(numero));
            cards.getChildren().add(card);
        }
    }


    private void abrirMesaDoCard(int numero) {
        try {
            abrirTelaMesa(numero);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    @FXML
    private void buscarMesa() {
        if (funcionario == null) {
            mostrarErro("A tela ainda não recebeu o funcionário.");
            return;
        }
        try {
            int numero = Integer.parseInt(txtBuscarMesa.getText().trim());
            MesaService mesaService = new MesaService(new MesaDao(ConexaoBanco.getConexao()));
            if (mesaService.buscarPorNumero(funcionario, numero) == null) {
                mostrarErro("Mesa " + numero + " não encontrada.");
                return;
            }
            abrirTelaMesa(numero);
        } catch (NumberFormatException erro) {
            mostrarErro("Digite o número da mesa.");
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    @FXML
    private void abrirTeclado() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Teclado_Virtual.fxml"));
            Parent tela = loader.load();
            TecladoVirtualController tecladoController = loader.getController();
            tecladoController.definirCampoDestino(txtBuscarMesa);

            Stage janela = new Stage();
            janela.setTitle("Atlas — Teclado");
            janela.initModality(Modality.WINDOW_MODAL);
            janela.initOwner(txtBuscarMesa.getScene().getWindow());
            janela.setScene(new Scene(tela));
            janela.showAndWait();

            if (tecladoController.foiConfirmado()) {
                buscarMesa();
            }
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    private void abrirTelaMesa(int numero) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Mobile_Mesas.fxml"));
        Parent tela = loader.load();
        MesaMobileController mesaController = loader.getController();
        mesaController.definirFuncionario(funcionario);
        mesaController.carregarMesa(numero);
        txtBuscarMesa.getScene().setRoot(tela);
    }


    private void mostrarErro(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Erro");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}
