package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.ComandaDao;
import com.ufg.atlas.dao.ItemSolicitadoDao;
import com.ufg.atlas.dao.MesaDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.Garcom;
import com.ufg.atlas.modelos.Mesa;
import com.ufg.atlas.modelos.PedidoCozinha;
import com.ufg.atlas.modelos.StatusComanda;
import com.ufg.atlas.services.ComandaService;
import com.ufg.atlas.services.ImpressoraService;
import com.ufg.atlas.services.MesaService;
import com.ufg.atlas.modelos.NivelAcesso;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;

public class MesaMobileController {

    @FXML
    private Label nMesa;

    @FXML
    private Label estadoMesa;

    @FXML
    private TilePane cardsPedidos;

    @FXML
    private VBox exemploPedido;

    private Funcionario funcionario;
    private MesaService mesaService;
    private ComandaService comandaService;
    private ItemSolicitadoDao itemSolicitadoDao;
    private int numeroMesa;


    @FXML
    public void initialize() {
        exemploPedido.setVisible(false);
    }


    public void definirFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
        try {
            MesaDao mesaDao = new MesaDao(ConexaoBanco.getConexao());
            itemSolicitadoDao = new ItemSolicitadoDao(ConexaoBanco.getConexao());
            mesaService = new MesaService(mesaDao);
            comandaService = new ComandaService(new ComandaDao(ConexaoBanco.getConexao()), mesaDao, itemSolicitadoDao);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    public void carregarMesa(int numero) {
        if (mesaService == null) {
            mostrarErro("A tela ainda não recebeu o funcionário.");
            return;
        }
        try {
            Mesa mesa = mesaService.buscarPorNumero(funcionario, numero);
            if (mesa == null) {
                mostrarErro("Mesa " + numero + " não encontrada.");
                return;
            }
            numeroMesa = numero;
            nMesa.setText("Mesa " + numero);
            estadoMesa.setText(String.valueOf(mesa.obterStatus()));

            Comanda comanda = comandaService.buscarComandaAbertaPorMesa(funcionario, numero);
            if (comanda != null && comanda.obterStatus() == StatusComanda.PAGAMENTO_PENDENTE) {
                estadoMesa.setText(mesa.obterStatus() + " (pré-conta)");
            }
            carregarPedido(comanda);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    private void carregarPedido(Comanda comanda) throws Exception {
        cardsPedidos.getChildren().clear();
        if (comanda == null) {
            return;
        }
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Card_Mobile_Pedidos.fxml"));
        Parent card = loader.load();
        CardPedidoMobileController cardController = loader.getController();
        cardController.exibirPedido(new PedidoCozinha(comanda, itemSolicitadoDao.ListarPorComanda(comanda.obterId())));
        cardsPedidos.getChildren().add(card);
    }


    @FXML
    private void adicionarPedido() {
        if (numeroMesa == 0) {
            mostrarErro("Nenhuma mesa foi carregada.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Cardapio_Garcom.fxml"));
            Parent tela = loader.load();
            CardapioGarcomController cardapioController = loader.getController();
            cardapioController.definirFuncionario(funcionario);
            cardapioController.definirMesa(numeroMesa);
            nMesa.getScene().setRoot(tela);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    @FXML
    private void solicitarPreConta() {
        if (comandaService == null || numeroMesa == 0) {
            mostrarErro("Nenhuma mesa foi carregada.");
            return;
        }
        try {
            Comanda comanda = comandaService.buscarComandaAbertaPorMesa(funcionario, numeroMesa);
            if (comanda == null) {
                mostrarAviso("Esta mesa não tem comanda aberta.");
                return;
            }
            if (comanda.obterStatus() == StatusComanda.PAGAMENTO_PENDENTE) {
                mostrarAviso("A pré-conta desta mesa já foi solicitada.");
                return;
            }
            comandaService.solicitarPreConta(funcionario, comanda);
            try {
                new ImpressoraService(itemSolicitadoDao).imprimirConta(comanda);
            } catch (Exception erroImpressao) {
                mostrarAviso("A pré-conta foi solicitada, mas não foi possível imprimir a conta: "
                        + erroImpressao.getMessage());
            }
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        carregarMesa(numeroMesa);
    }


    @FXML
    private void voltarLista() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Mobile_Garcom.fxml"));
            Parent tela = loader.load();
            GarcomMobileController garcomController = loader.getController();
            garcomController.definirFuncionario(funcionario);
            nMesa.getScene().setRoot(tela);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    @FXML
    private void abrirMesa() {
        if (comandaService == null || numeroMesa == 0) {
            mostrarErro("Nenhuma mesa foi carregada.");
            return;
        }
        if (funcionario == null || funcionario.obterNivel() == null
                || funcionario.obterNivel().ordinal() < NivelAcesso.NIVEL_2.ordinal()) {
            mostrarErro("O funcionário não possui o nível de acesso necessário (NIVEL_2 ou superior) para abrir a mesa.");
            return;
        }
        try {
            Mesa mesa = mesaService.buscarPorNumero(funcionario, numeroMesa);
            if (mesa == null) {
                mostrarErro("Mesa " + numeroMesa + " não encontrada.");
                return;
            }
            comandaService.abrirComanda(funcionario, mesa);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        carregarMesa(numeroMesa);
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
