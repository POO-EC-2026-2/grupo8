package com.ufg.atlas.controllers;

import com.ufg.atlas.modelos.ItemSolicitado;
import com.ufg.atlas.modelos.PedidoCozinha;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class CardPedidoMobileController {

    @FXML
    private Label lblNumeroPedido;

    @FXML
    private Label lblStatus;

    @FXML
    private TableView<ItemSolicitado> tabelaItens;

    @FXML
    private TableColumn<ItemSolicitado, String> colunaItens;


    @FXML
    public void inicializar() {
        colunaItens.setCellValueFactory(celula -> new SimpleStringProperty(
                celula.getValue().obterQuantidade() + "x " + celula.getValue().obterProduto().obterNome()));
    }


    public void exibirPedido(PedidoCozinha pedido) {
        lblNumeroPedido.setText("Pedido #" + pedido.obterId());
        lblStatus.setText(String.valueOf(pedido.obterStatus()));
        tabelaItens.getItems().setAll(pedido.obterItens());
    }
}
