package com.ufg.atlas.controllers;

import com.ufg.atlas.modelos.ItemSolicitado;
import com.ufg.atlas.modelos.PedidoCozinha;
import com.ufg.atlas.modelos.StatusPedidoCozinha;
import com.ufg.atlas.services.PedidoService;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;

public class CardCozinhaBarController {

    @FXML
    private VBox cardPedido;

    @FXML
    private Label lblMesa;

    @FXML
    private Label lblQuantidadeItens;

    @FXML
    private Label lblStatus;

    @FXML
    private TableView<ItemSolicitado> tabelaItens;

    @FXML
    private TableColumn<ItemSolicitado, String> colunaProduto;

    @FXML
    private TableColumn<ItemSolicitado, String> colunaQuantidade;

    private PedidoCozinha pedido;
    private PedidoService pedidoService;


    @FXML
    public void initialize() {
        colunaProduto.setCellValueFactory(celula -> new SimpleStringProperty(celula.getValue().obterProduto().obterNome()));
        colunaQuantidade.setCellValueFactory(celula -> new SimpleStringProperty(String.valueOf(celula.getValue().obterQuantidade())));
    }


    public void definirPedidoService(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }


    public void exibirPedido(PedidoCozinha pedido) {
        this.pedido = pedido;
        lblMesa.setText(String.valueOf(pedido.obterNumeroMesa()));
        int quantidade = 0;
        for (ItemSolicitado item : pedido.obterItens()) {
            quantidade += item.obterQuantidade();
        }
        lblQuantidadeItens.setText(String.valueOf(quantidade));
        lblStatus.setText(String.valueOf(pedido.obterStatus()));
        tabelaItens.getItems().setAll(pedido.obterItens());
        atualizarCorStatus();
    }


    @FXML
    private void marcarEmPreparo() {
        mudarStatus(StatusPedidoCozinha.EM_PREPARO);
    }


    @FXML
    private void marcarPronto() {
        mudarStatus(StatusPedidoCozinha.PRONTO);
    }


    private void mudarStatus(StatusPedidoCozinha novoStatus) {
        if (pedido == null || pedidoService == null) {
            return;
        }
        try {
            pedidoService.definirStatus(pedido.obterId(), novoStatus);
            pedido.definirStatus(novoStatus);
            lblStatus.setText(String.valueOf(novoStatus));
            atualizarCorStatus();
        } catch (Exception erro) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro");
            alerta.setHeaderText(null);
            alerta.setContentText("Não foi possível mudar o status do pedido da mesa " + pedido.obterNumeroMesa() + ".");
            alerta.showAndWait();
        }
    }

    private void atualizarCorStatus() {
        StatusPedidoCozinha status = pedido.obterStatus();
        String corFundo;
        String corTexto;
        switch (status) {
            case PRONTO -> {
                corFundo = "#2E7D32";
                corTexto = "#FFFFFF";
            }
            case CANCELADO -> {
                corFundo = "#B71C1C";
                corTexto = "#FFFFFF";
            }
            case EM_PREPARO, EM_PRODUCAO -> {
                corFundo = "#1565C0";
                corTexto = "#FFFFFF";
            }
            case PEDIDO, AGUARDANDO -> {
                corFundo = "#F9A825";
                corTexto = "#171717";
            }
            default -> {
                corFundo = "#F9A825";
                corTexto = "#171717";
            }
        }
        cardPedido.setStyle("-fx-background-color: " + corFundo
                + "; -fx-border-radius: 10; -fx-background-radius: 10;");
        lblStatus.setStyle("-fx-text-fill: " + corTexto
                + "; -fx-font-weight: bold; -fx-font-size: 12px;");
    }
}
