package com.ufg.atlas.controllers;

import com.ufg.atlas.modelos.Produto;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.util.function.Consumer;

public class CardItemCardapioController {

    @FXML
    private VBox cartao;

    @FXML
    private Label nomeItem;

    @FXML
    private Label valorItem;

    private Produto produto;
    private Consumer<Produto> acaoClique;


    public void setAcaoClique(Consumer<Produto> acaoClique) {
        this.acaoClique = acaoClique;
    }


    public void exibirProduto(Produto produto) {
        this.produto = produto;
        nomeItem.setText(produto.getNome());
        valorItem.setText("R$ " + String.format("%.2f", produto.getPreco()));
    }


    @FXML
    private void clicarCard() {
        if (produto != null && acaoClique != null) {
            acaoClique.accept(produto);
        }
    }

    public void setSelecionado(boolean selecionado){
        if (selecionado == true){
            cartao.setStyle("-fx-background-color: #292929; " + "-fx-background-radius: 10; " + "-fx-border-color: #D6A52B; " + "-fx-border-width: 2; " +"-fx-border-radius: 10; " +"-fx-cursor: hand;");
        }
        else{
            cartao.setStyle("-fx-background-color: #292929; " +"-fx-background-radius: 10; " +"-fx-border-color: #9E2638; " +"-fx-border-radius: 10; " +"-fx-cursor: hand;");
        }
    }
}
