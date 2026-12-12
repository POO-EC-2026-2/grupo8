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
import com.ufg.atlas.modelos.ItemSolicitado;
import com.ufg.atlas.modelos.Mesa;
import com.ufg.atlas.modelos.Produto;
import com.ufg.atlas.modelos.StatusComanda;
import com.ufg.atlas.services.CardapioService;
import com.ufg.atlas.services.ComandaService;
import com.ufg.atlas.services.ImpressoraService;
import com.ufg.atlas.services.MesaService;
import com.ufg.atlas.services.PedidoService;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.util.ArrayList;
import java.util.List;

public class CardapioGarcomController {

    @FXML
    private TableView<Produto> tabelaComidas;

    @FXML
    private TableColumn<Produto, String> colunaComidaItem;

    @FXML
    private TableColumn<Produto, String> colunaComidaPreco;

    @FXML
    private TableView<Produto> tabelaBebidas;

    @FXML
    private TableColumn<Produto, String> colunaBebidaItem;

    @FXML
    private TableColumn<Produto, String> colunaBebidaPreco;

    @FXML
    private Label resumoEscolhidos;

    private Funcionario funcionario;
    private int numeroMesa;
    private List<Produto> itensEscolhidos = new ArrayList<>();


    @FXML
    public void initialize() {
        colunaComidaItem.setCellValueFactory(celula -> new SimpleStringProperty(celula.getValue().obterNome()));
        colunaComidaPreco.setCellValueFactory(celula -> new SimpleStringProperty(formatarPreco(celula.getValue())));
        colunaBebidaItem.setCellValueFactory(celula -> new SimpleStringProperty(celula.getValue().obterNome()));
        colunaBebidaPreco.setCellValueFactory(celula -> new SimpleStringProperty(formatarPreco(celula.getValue())));

        tabelaComidas.setOnMouseClicked(evento -> {
            if (evento.getClickCount() == 2) {
                escolherProduto(tabelaComidas.getSelectionModel().getSelectedItem());
            }
        });
        tabelaBebidas.setOnMouseClicked(evento -> {
            if (evento.getClickCount() == 2) {
                escolherProduto(tabelaBebidas.getSelectionModel().getSelectedItem());
            }
        });
    }


    public void definirFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
        try {
            AlimentoDao alimentoDao = new AlimentoDao(ConexaoBanco.getConexao());
            BebidaDao bebidaDao = new BebidaDao(ConexaoBanco.getConexao());
            CardapioService cardapioService = new CardapioService(alimentoDao, bebidaDao);

            tabelaComidas.getItems().setAll(cardapioService.listarTodasComidas(funcionario));
            tabelaBebidas.getItems().setAll(cardapioService.listarTodasBebidas(funcionario));
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    public void definirMesa(int numeroMesa) {
        this.numeroMesa = numeroMesa;
    }


    private void escolherProduto(Produto produto) {
        if (produto == null) {
            return;
        }
        itensEscolhidos.add(produto);
        atualizarResumo();
    }


    private void atualizarResumo() {
        if (itensEscolhidos.isEmpty()) {
            resumoEscolhidos.setText("Nenhum item escolhido");
            return;
        }
        double total = 0;
        for (Produto produto : itensEscolhidos) {
            total += produto.obterPreco();
        }
        resumoEscolhidos.setText(itensEscolhidos.size() + " item(ns) escolhido(s) — R$ " + String.format("%.2f", total));
    }


    @FXML
    private void confirmarPedido() {
        if (itensEscolhidos.isEmpty()) {
            mostrarErro("Escolha pelo menos um item antes de confirmar.");
            return;
        }
        try {
            MesaDao mesaDao = new MesaDao(ConexaoBanco.getConexao());
            ItemSolicitadoDao itemSolicitadoDao = new ItemSolicitadoDao(ConexaoBanco.getConexao());
            ComandaDao comandaDao = new ComandaDao(ConexaoBanco.getConexao());
            ComandaService comandaService = new ComandaService(comandaDao, mesaDao, itemSolicitadoDao);

            Comanda comanda = comandaService.buscarComandaAbertaPorMesa(funcionario, numeroMesa);
            if (comanda != null && comanda.obterStatus() == StatusComanda.PAGAMENTO_PENDENTE) {
                mostrarAviso("A mesa " + numeroMesa + " está em pré-conta. Não é possível enviar novos pedidos.");
                return;
            }
            if (comanda == null) {
                if (!(funcionario instanceof Garcom)) {
                    mostrarErro("Somente um garçom pode abrir a comanda desta mesa.");
                    return;
                }
                Mesa mesa = new MesaService(mesaDao).buscarPorNumero(funcionario, numeroMesa);
                if (mesa == null) {
                    mostrarErro("Mesa " + numeroMesa + " não encontrada.");
                    return;
                }
                comanda = comandaService.abrirComanda((Garcom) funcionario, mesa);
            }

            List<ItemSolicitado> itensDoPedido = new ArrayList<>();
            for (Produto produto : itensEscolhidos) {
                itensDoPedido.add(comandaService.adicionarItem(funcionario, comanda, produto, 1));
            }
            new PedidoService(comandaDao, itemSolicitadoDao).enviarParaCozinha(comanda.obterId());
            try {
                new ImpressoraService(itemSolicitadoDao).imprimirPedidoCozinha(comanda, itensDoPedido);
            } catch (Exception erroImpressao) {
                mostrarAviso("O pedido foi registrado, mas não foi possível imprimir a comanda da cozinha: "
                        + erroImpressao.getMessage());
            }
            itensEscolhidos.clear();
            atualizarResumo();
        } catch (Exception erro) {
            mostrarErro(erro.getMessage() == null ? "Não foi possível enviar o pedido." : erro.getMessage());
            return;
        }
        voltarMesa();
    }


    @FXML
    private void voltarMesa() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Mobile_Mesas.fxml"));
            Parent tela = loader.load();
            MesaMobileController mesaController = loader.getController();
            mesaController.definirFuncionario(funcionario);
            mesaController.carregarMesa(numeroMesa);
            tabelaComidas.getScene().setRoot(tela);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    private String formatarPreco(Produto produto) {
        return "R$ " + String.format("%.2f", produto.obterPreco());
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
