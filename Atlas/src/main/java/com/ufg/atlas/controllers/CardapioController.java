package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.AlimentoDao;
import com.ufg.atlas.dao.BebidaDao;
import com.ufg.atlas.dao.ComandaDao;
import com.ufg.atlas.dao.ItemSolicitadoDao;
import com.ufg.atlas.dao.MesaDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.Garcom;
import com.ufg.atlas.modelos.Mesa;
import com.ufg.atlas.modelos.Produto;
import com.ufg.atlas.services.CardapioService;
import com.ufg.atlas.services.ComandaService;
import com.ufg.atlas.services.PedidoService;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

public class CardapioController {

    @FXML
    private VBox listaComidas;

    @FXML
    private VBox listaBebidas;

    @FXML
    private Label quantidadeItens;

    @FXML
    private Label valorParcial;

    private Funcionario funcionario;
    private CardapioService cardapioService;
    private ComandaService comandaService;
    private PedidoService pedidoService;
    private List<Produto> itensEscolhidos = new ArrayList<>();
    private int numeroMesa;


    public void definirFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
        try {
            AlimentoDao alimentoDao = new AlimentoDao(ConexaoBanco.getConexao());
            BebidaDao bebidaDao = new BebidaDao(ConexaoBanco.getConexao());
            ComandaDao comandaDao = new ComandaDao(ConexaoBanco.getConexao());
            ItemSolicitadoDao itemSolicitadoDao = new ItemSolicitadoDao(ConexaoBanco.getConexao());
            MesaDao mesaDao = new MesaDao(ConexaoBanco.getConexao());
            cardapioService = new CardapioService(alimentoDao, bebidaDao);
            comandaService = new ComandaService(comandaDao, mesaDao, itemSolicitadoDao);
            pedidoService = new PedidoService(comandaDao, itemSolicitadoDao);

            List<Produto> comidas = cardapioService.listarTodasComidas(funcionario);
            List<Produto> bebidas = cardapioService.listarTodasBebidas(funcionario);

          
            listaComidas.getChildren().clear();
            for (Produto produto : comidas) {
                listaComidas.getChildren().add(criarBotaoProduto(produto));
            }
            listaBebidas.getChildren().clear();
            for (Produto produto : bebidas) {
                listaBebidas.getChildren().add(criarBotaoProduto(produto));
            }
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    public void definirMesa(int numero) {
        this.numeroMesa = numero;
    }


    @FXML
    private void voltarMesa() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Mesas.fxml"));
            Parent tela = loader.load();
            MesaController mesaController = loader.getController();
            mesaController.definirFuncionario(funcionario);
            mesaController.carregarMesa(numeroMesa);
            listaComidas.getScene().setRoot(tela);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }



    private Button criarBotaoProduto(Produto produto) {
        Button botao = new Button(produto.getNome() + " — R$ " + String.format("%.2f", produto.getPreco()));
        botao.setMaxWidth(Double.MAX_VALUE);
        botao.setPrefHeight(55.0);
        botao.setOnAction(evento -> adicionarProduto(produto));
        return botao;
    }

    private void adicionarProduto(Produto produto) {
        itensEscolhidos.add(produto);
        atualizarResumo();
    }

    private void atualizarResumo() {
        double soma = 0;
        for (Produto produto : itensEscolhidos) {
            soma += produto.getPreco();
        }
        quantidadeItens.setText(String.valueOf(itensEscolhidos.size()));
        valorParcial.setText("R$ " + String.format("%.2f", soma));
    }

    @FXML
    private void confirmarPedido() {
        if (itensEscolhidos.isEmpty()) {
            mostrarErro("Selecione pelo menos um item antes de confirmar.");
            return;
        }
        try {
            Comanda comanda = comandaService.buscarComandaAbertaPorMesa(funcionario, numeroMesa);
            if (comanda == null) {
                if (!(funcionario instanceof Garcom garcom)) {
                    mostrarErro("Somente um garçom pode abrir a comanda desta mesa.");
                    return;
                }
                Mesa mesa = null;
                for (Mesa mesaCadastrada : new MesaDao(ConexaoBanco.getConexao()).listAll()) {
                    if (mesaCadastrada.obterNumero() == numeroMesa) {
                        mesa = mesaCadastrada;
                        break;
                    }
                }
                if (mesa == null) {
                    mostrarErro("Mesa " + numeroMesa + " não encontrada.");
                    return;
                }
                comanda = comandaService.abrirComanda(garcom, mesa);
            }

            for (Produto produto : itensEscolhidos) {
                comandaService.adicionarItem(funcionario, comanda, produto, 1);
            }
            pedidoService.enviarParaCozinha(comanda.obterId());
            itensEscolhidos.clear();
            atualizarResumo();
        } catch (Exception erro) {
            mostrarErro(erro.getMessage() == null ? "Não foi possível enviar o pedido." : erro.getMessage());
        }
    }



    private void mostrarErro(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Erro");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}
