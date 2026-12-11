package com.ufg.atlas.controllers;

import com.ufg.atlas.modelos.Produto;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.function.Consumer;

public class CardItemCardapioController {

    @FXML
    private Label nomeItem;

    @FXML
    private Label valorItem;

    private Produto produto;
    private Consumer<Produto> acaoClique;


    public void definirAcaoClique(Consumer<Produto> acaoClique) {
        this.acaoClique = acaoClique;
    }


    public void exibirProduto(Produto produto) {
        this.produto = produto;
        nomeItem.setText(produto.obterNome());
        valorItem.setText("R$ " + String.format("%.2f", produto.obterPreco()));
    }


    @FXML
    private void clicarCard() {
        if (produto != null && acaoClique != null) {
            acaoClique.accept(produto);
        }
    }
}
