package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.ComandaDao;
import com.ufg.atlas.dao.ItemSolicitadoDao;
import com.ufg.atlas.dao.MesaDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Alimento;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.Gerente;
import com.ufg.atlas.modelos.ItemSolicitado;
import com.ufg.atlas.modelos.Mesa;
import com.ufg.atlas.modelos.StatusComanda;
import com.ufg.atlas.services.ComandaService;
import com.ufg.atlas.services.ImpressoraService;
import com.ufg.atlas.services.MesaService;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.Optional;

public class MesaController {

    @FXML
    private Label nMesa;

    @FXML
    private Label localizacao;

    @FXML
    private Label estadoMesa;

    @FXML
    private Label nomeG;

    @FXML
    private TableView<ItemSolicitado> tabelaCozinha;

    @FXML
    private TableColumn<ItemSolicitado, String> colunaCozinhaProduto;

    @FXML
    private TableColumn<ItemSolicitado, String> colunaCozinhaQuantidade;

    @FXML
    private TableColumn<ItemSolicitado, String> colunaCozinhaSubtotal;

    @FXML
    private TableView<ItemSolicitado> tabelaBar;

    @FXML
    private TableColumn<ItemSolicitado, String> colunaBarProduto;

    @FXML
    private TableColumn<ItemSolicitado, String> colunaBarQuantidade;

    @FXML
    private TableColumn<ItemSolicitado, String> colunaBarSubtotal;

    @FXML
    private Label valorTotal;

    @FXML
    private Button botaoFecharComanda;

    @FXML
    private Button botaoDesconto;

    private Funcionario funcionario;
    private MesaService mesaService;
    private ComandaService comandaService;
    private ItemSolicitadoDao itemSolicitadoDao;
    private int numeroMesa;


    @FXML
    public void initialize() {
        configurarColunas(colunaCozinhaProduto, colunaCozinhaQuantidade, colunaCozinhaSubtotal);
        configurarColunas(colunaBarProduto, colunaBarQuantidade, colunaBarSubtotal);
    }


    private void configurarColunas(TableColumn<ItemSolicitado, String> colunaProduto,
                                   TableColumn<ItemSolicitado, String> colunaQuantidade,
                                   TableColumn<ItemSolicitado, String> colunaSubtotal) {
        colunaProduto.setCellValueFactory(celula -> new SimpleStringProperty(celula.getValue().obterProduto().obterNome()));
        colunaQuantidade.setCellValueFactory(celula -> new SimpleStringProperty(String.valueOf(celula.getValue().obterQuantidade())));
        colunaSubtotal.setCellValueFactory(celula -> new SimpleStringProperty(formatarValor(celula.getValue().calcularTotal())));
    }


    public void definirFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
        botaoFecharComanda.setVisible(funcionario instanceof Gerente);
        botaoFecharComanda.setManaged(funcionario instanceof Gerente);
        botaoDesconto.setVisible(funcionario instanceof Gerente);
        botaoDesconto.setManaged(funcionario instanceof Gerente);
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
        if (mesaService == null || comandaService == null) {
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
            localizacao.setText(String.valueOf(mesa.obterLocalizacao()));
            estadoMesa.setText(String.valueOf(mesa.obterStatus()));

            Comanda comanda = comandaService.buscarComandaAbertaPorMesa(funcionario, numero);
            if (comanda != null) {
                nomeG.setText(comanda.obterFuncionario().obterNome());
                if (comanda.obterStatus() == StatusComanda.PAGAMENTO_PENDENTE) {
                    estadoMesa.setText(mesa.obterStatus() + " (pré-conta)");
                }
            } else {
                nomeG.setText("--");
            }
            carregarItens(comanda);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    private void carregarItens(Comanda comanda) throws Exception {
        tabelaCozinha.getItems().clear();
        tabelaBar.getItems().clear();
        if (comanda == null) {
            valorTotal.setText(formatarValor(0));
            return;
        }
        for (ItemSolicitado item : itemSolicitadoDao.ListarPorComanda(comanda.obterId())) {
            if (item.obterProduto() instanceof Alimento) {
                tabelaCozinha.getItems().add(item);
            } else {
                tabelaBar.getItems().add(item);
            }
        }
        valorTotal.setText(formatarValor(comandaService.calcularTotal(funcionario, comanda)));
        if (comanda.obterDesconto() > 0) {
            valorTotal.setText(valorTotal.getText() + " (desconto de " + comanda.obterDesconto() + "%)");
        }
    }


    @FXML
    private void solicitarPreConta() {
        try {
            Comanda comanda = comandaService.buscarComandaAbertaPorMesa(funcionario, numeroMesa);
            if (comanda == null) {
                mostrarAviso("A mesa não tem comanda aberta.");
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
    private void fecharComanda() {
        if (!(funcionario instanceof Gerente)) {
            mostrarAviso("Somente o gerente pode fechar a comanda.");
            return;
        }
        try {
            Comanda comanda = comandaService.buscarComandaAbertaPorMesa(funcionario, numeroMesa);
            if (comanda == null) {
                mostrarAviso("A mesa não tem comanda aberta.");
                return;
            }
            Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacao.setTitle("Fechar comanda");
            confirmacao.setHeaderText(null);
            confirmacao.setContentText("Fechar a comanda da mesa " + numeroMesa + "? Total: "
                    + formatarValor(comandaService.calcularTotal(funcionario, comanda)));
            Optional<ButtonType> resposta = confirmacao.showAndWait();
            if (!resposta.isPresent() || resposta.get() != ButtonType.OK) {
                return;
            }
            comandaService.fecharComanda(funcionario, comanda);
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        carregarMesa(numeroMesa);
    }


    @FXML
    private void aplicarDesconto() {
        if (!(funcionario instanceof Gerente)) {
            mostrarAviso("Somente o gerente pode aplicar desconto.");
            return;
        }
        try {
            Comanda comanda = comandaService.buscarComandaAbertaPorMesa(funcionario, numeroMesa);
            if (comanda == null) {
                mostrarAviso("A mesa não tem comanda aberta.");
                return;
            }
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Desconto_Gerente.fxml"));
            Parent tela = loader.load();
            DescontoController descontoController = loader.getController();
            descontoController.definirComanda(funcionario, comanda);
            Stage janela = new Stage();
            janela.setTitle("Atlas — Desconto");
            janela.initModality(Modality.APPLICATION_MODAL);
            janela.setScene(new Scene(tela));
            janela.showAndWait();
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
            return;
        }
        carregarMesa(numeroMesa);
    }


    @FXML
    private void voltarLista() {
        try {
            if (funcionario instanceof Gerente) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Principal_Gerente.fxml"));
                Parent tela = loader.load();
                GerenteController gerenteController = loader.getController();
                gerenteController.definirFuncionario(funcionario);
                nMesa.getScene().setRoot(tela);
            } else {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Principal.fxml"));
                Parent tela = loader.load();
                GarcomController garcomController = loader.getController();
                garcomController.definirFuncionario(funcionario);
                nMesa.getScene().setRoot(tela);
            }
        } catch (Exception erro) {
            mostrarErro(erro.getMessage());
        }
    }


    private String formatarValor(double valor) {
        return "R$ " + String.format("%.2f", valor);
    }


    @FXML
    private void abrirCardapio() {
        if (numeroMesa == 0) {
            mostrarErro("Nenhuma mesa foi carregada.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Cardapio_Gerente.fxml"));
            Parent tela = loader.load();
            CardapioController cardapioController = loader.getController();
            cardapioController.definirFuncionario(funcionario);
            cardapioController.definirMesa(numeroMesa);
            cardapioController.ConfigurarModo(false);
            nMesa.getScene().setRoot(tela);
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
