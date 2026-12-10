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
import com.ufg.atlas.modelos.StatusComanda;
import com.ufg.atlas.services.CardapioService;
import com.ufg.atlas.services.ComandaService;
import com.ufg.atlas.services.PedidoService;
import com.ufg.atlas.modelos.NivelAcesso;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.TilePane;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CardapioController {

    @FXML
    private TilePane listaComidas;

    @FXML
    private TilePane listaBebidas;

    @FXML
    private Label valorParcial;

    @FXML
    private Label identificacaoMesa;

    @FXML
    private TableView<Produto> tabelaEscolhidos;

    @FXML
    private TableColumn<Produto, String> colunaItem;

    @FXML
    private TableColumn<Produto, String> colunaValor;

    @FXML
    private Button botaoAdicionarProduto;

    @FXML 
    private Button botaoRemoverProduto;

    @FXML 
    private Button botaoRemoverItem;

    @FXML
    private Button botaoConfirmarPedido;


    private Funcionario funcionario;
    private CardapioService cardapioService;
    private ComandaService comandaService;
    private PedidoService pedidoService;
    private List<Produto> itensEscolhidos = new ArrayList<>();
    private int numeroMesa;
    private boolean modoGerenciamento;
    private Produto produtoSelecionado;
    private CardItemCardapioController cardSelecionado;


    @FXML
    public void initialize() {
        colunaItem.setCellValueFactory(celula -> new SimpleStringProperty(celula.getValue().getNome()));
        colunaValor.setCellValueFactory(celula -> new SimpleStringProperty("R$ " + String.format("%.2f", celula.getValue().getPreco())));
    }

    public void ConfigurarModo(boolean gerenciamento){
        this.modoGerenciamento = gerenciamento;
        identificacaoMesa.setText("Gerenciamento do catálogo");

        botaoAdicionarProduto.setDisable(gerenciamento == false);
        botaoRemoverProduto.setDisable(gerenciamento == false);
        botaoRemoverItem.setDisable(gerenciamento == true);
        botaoConfirmarPedido.setDisable(gerenciamento == true);
        tabelaEscolhidos.setDisable(gerenciamento == true);

        if (gerenciamento == true){
            identificacaoMesa.setText("Gerenciamento do catálogo");
        }
    }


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
                listaComidas.getChildren().add(criarCardProduto(produto));
            }
            listaBebidas.getChildren().clear();
            for (Produto produto : bebidas) {
                listaBebidas.getChildren().add(criarCardProduto(produto));
            }
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    public void definirMesa(int numero) {
        this.numeroMesa = numero;
        identificacaoMesa.setText("Mesa " + numero);
        try {
            Mesa mesa = buscarMesa();
            if (mesa != null) {
                identificacaoMesa.setText("Mesa " + numero + " — " + mesa.obterLocalizacao());
            }
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    private Mesa buscarMesa() throws Exception {
        for (Mesa mesaCadastrada : new MesaDao(ConexaoBanco.getConexao()).listAll()) {
            if (mesaCadastrada.obterNumero() == numeroMesa) {
                return mesaCadastrada;
            }
        }
        return null;
    }


    @FXML
    private void voltarMesa() {
        try {
            if (modoGerenciamento == true){
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Intermediaria_Gerente.fxml"));
                Parent tela = loader.load();
                IntermediariaGerenteController controller = loader.getController();
                controller.definirFuncionario(funcionario);
                listaComidas.getScene().setRoot(tela);
            }
            else{
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Mesas_Gerente.fxml"));
                Parent tela = loader.load();
                MesaController mesaController = loader.getController();
                mesaController.definirFuncionario(funcionario);
                mesaController.carregarMesa(numeroMesa);
                listaComidas.getScene().setRoot(tela);
            }
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }

    private void atualizarCardapio(){
        try{
            List<Produto> comidas = cardapioService.listarTodasComidas(funcionario);
            List<Produto> bebidas = cardapioService.listarTodasBebidas(funcionario);
            listaComidas.getChildren().clear();
            listaBebidas.getChildren().clear();

            for (Produto produto : comidas) {
            listaComidas.getChildren().add(criarCardProduto(produto));
            }

            for (Produto produto : bebidas) {
            listaBebidas.getChildren().add(criarCardProduto(produto));
            }
        }
        catch(Exception erro){
            mostrarErro(erro.getMessage());
        }
    }

    @FXML
    private void removerProduto(){
        if (produtoSelecionado == null){
            mostrarErro("Selecione um produto para remover");
            return;
        }
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Remover produto");
        confirmacao.setHeaderText("Deseja remover este produto?");
        confirmacao.setContentText(produtoSelecionado.getNome());
        Optional<ButtonType> resultado = confirmacao.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK){
            try{
                cardapioService.removerProduto(funcionario, produtoSelecionado.getId());
                produtoSelecionado = null;
                cardSelecionado = null;
                atualizarCardapio();
            }
            catch(Exception erro){
                mostrarErro(erro.getMessage());
            }
        }

    }



    private Node criarCardProduto(Produto produto) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Card_Itens_Cardapio_Gerente.fxml"));
        Node card = loader.load();
        CardItemCardapioController cardController = loader.getController();
        cardController.exibirProduto(produto);
        cardController.setAcaoClique(produtoClicado -> {
            if (cardSelecionado != null){
                cardSelecionado.setSelecionado(false);
            }
            produtoSelecionado = produtoClicado;
            cardSelecionado = cardController;
            cardSelecionado.setSelecionado(true);
            adicionarProduto(produtoClicado);
        });
        return card;
    }

    private void adicionarProduto(Produto produto) {
        itensEscolhidos.add(produto);
        atualizarResumo();
    }

    private void atualizarResumo() {
        double soma = 0;
        tabelaEscolhidos.getItems().clear();
        for (Produto produto : itensEscolhidos) {
            soma += produto.getPreco();
            tabelaEscolhidos.getItems().add(produto);
        }
        valorParcial.setText(itensEscolhidos.size() + " itens — R$ " + String.format("%.2f", soma));
    }

    @FXML
    private void abrirCadastrarProduto(){
        try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Cadastro_Produtos.fxml"));
        Parent tela = loader.load();
        CadastroProdutoController controller = loader.getController();
        controller.definirFuncionario(funcionario);
        Stage janela = new Stage();
        janela.setTitle("Cadastrar produto");
        janela.initModality(Modality.APPLICATION_MODAL);
        janela.setScene(new Scene(tela));
        janela.showAndWait();
        atualizarCardapio();
        }
        catch(Exception erro){
            mostrarErro(erro.getMessage());
        }
    }

    @FXML
    private void removerItem() {
        int posicao = tabelaEscolhidos.getSelectionModel().getSelectedIndex();
        if (posicao < 0) {
            mostrarAviso("Selecione na tabela o item que deseja remover.");
            return;
        }
        itensEscolhidos.remove(posicao);
        atualizarResumo();
    }

    @FXML
    private void confirmarPedido() {
        if (itensEscolhidos.isEmpty()) {
            mostrarErro("Selecione pelo menos um item antes de confirmar.");
            return;
        }
        try {
            Comanda comanda = comandaService.buscarComandaAbertaPorMesa(funcionario, numeroMesa);
            if (comanda != null && comanda.obterStatus() == StatusComanda.PAGAMENTO_PENDENTE) {
                mostrarAviso("A mesa " + numeroMesa + " está em pré-conta. Não é possível enviar novos pedidos.");
                return;
            }
            if (comanda == null) {
                if (funcionario == null || funcionario.obterNivel() == null
                        || funcionario.obterNivel().ordinal() < NivelAcesso.NIVEL_2.ordinal()) {
                    mostrarErro("O funcionário não possui o nível de acesso necessário (NIVEL_2 ou superior) para abrir a comanda desta mesa.");
                    return;
                }
                Mesa mesa = buscarMesa();
                if (mesa == null) {
                    mostrarErro("Mesa " + numeroMesa + " não encontrada.");
                    return;
                }
                comanda = comandaService.abrirComanda(funcionario, mesa);
            }

            for (Produto produto : itensEscolhidos) {
                comandaService.adicionarItem(funcionario, comanda, produto, 1);
            }
            pedidoService.enviarParaCozinha(comanda.obterId());
            itensEscolhidos.clear();
            atualizarResumo();
        } catch (Exception erro) {
            mostrarErro(erro.getMessage() == null ? "Não foi possível enviar o pedido." : erro.getMessage());
            return;
        }
        voltarMesa();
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
