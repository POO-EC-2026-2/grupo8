package com.ufg.atlas.controllers;

import com.j256.ormlite.support.ConnectionSource;
import com.ufg.atlas.dao.AlimentoDao;
import com.ufg.atlas.dao.BebidaDao;
import com.ufg.atlas.dao.ComandaDao;
import com.ufg.atlas.dao.ItemSolicitadoDao;
import com.ufg.atlas.dao.MesaDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Alimento;
import com.ufg.atlas.modelos.Bebida;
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
import com.ufg.atlas.modelos.CategoriaAlimento;
import com.ufg.atlas.modelos.CategoriaBebida;


import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CadastroProdutoController{
    @FXML
    private TextField campoNome;

    @FXML
    private TextField campoDescricao;

    @FXML
    private TextField campoPreco;

    @FXML
    private ComboBox<String> comboTipo;

    @FXML
    private ComboBox<String> comboCategoria;
    
    @FXML
    private TextField campoPessoasAtendidas;

    @FXML
    private Label labelPessoasAtendidas;

    @FXML
    private Button botaoCadastrar;

    @FXML
    private Button botaoCancelar;

    private Funcionario funcionario;

    private CardapioService cardapioService;

    private void atualizarCampos(){
        boolean alimento = "Alimento".equals(comboTipo.getValue());

        campoPessoasAtendidas.setVisible(alimento == true);
        campoPessoasAtendidas.setManaged(alimento == true);
        labelPessoasAtendidas.setVisible(alimento == true);
        labelPessoasAtendidas.setManaged(alimento == true);

    }

    private void atualizarCategorias(){
        comboCategoria.getItems().clear();
        String tipo = comboTipo.getValue();

        if("Alimento".equals(tipo)){
            for (CategoriaAlimento categoria : CategoriaAlimento.values()){
                comboCategoria.getItems().add(categoria.name());
            }
        }
        else if ("Bebida".equals(tipo)){
            for(CategoriaBebida categoria: CategoriaBebida.values()){
                comboCategoria.getItems().add(categoria.name());
            }
        }
    }

    private Produto construirProduto(){
        String nome = campoNome.getText().trim();
        String descricao = campoDescricao.getText().trim();
        double preco= Double.parseDouble(campoPreco.getText().trim());
        String tipo = comboTipo.getValue();
        String categoria = comboCategoria.getValue();
        
        if ("Alimento".equals(tipo)){
            int pessoas = Integer.parseInt(campoPessoasAtendidas.getText().trim());
            return new Alimento(nome, descricao, preco, CategoriaAlimento.valueOf(categoria), pessoas);
        }

        else if ("Bebida".equals(tipo)){
            return new Bebida(nome, descricao, preco, CategoriaBebida.valueOf(categoria));
        }

        throw new IllegalArgumentException("Selecione o tipo de produto");
    }

    private void fecharJanela(){
        Stage janela = (Stage) botaoCancelar.getScene().getWindow();
        janela.close();
    }

    public void definirFuncionario(Funcionario funcionario){
        this.funcionario = funcionario;
        try{
            AlimentoDao alimentoDao = new AlimentoDao(ConexaoBanco.getConexao());
            BebidaDao bebidaDao = new BebidaDao(ConexaoBanco.getConexao());
            cardapioService = new CardapioService(alimentoDao, bebidaDao);
        }
        catch(Exception erro){
            mostrarErro(erro.getMessage());
        }
    }

    @FXML
    private void initialize(){
        comboTipo.getItems().addAll("Alimento", "Bebida");

        comboTipo.valueProperty().addListener((observable, anterior, atual) -> {atualizarCampos(); atualizarCategorias();});
    }

    @FXML
    private void cadastrarProduto(){
        try{
            Produto produto = construirProduto();

            cardapioService.cadastrarProduto(funcionario, produto);

            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Cadastro realizado");
            alerta.setHeaderText(null);
            alerta.setContentText("Produto cadastrado com sucesso!");
            alerta.showAndWait();
            fecharJanela();
        }
        catch(NumberFormatException erro){
            mostrarErro("Verifique se o preço e a quantidade de induvíduos são numeros válidos");
        }
        catch(Exception erro){
            mostrarErro(erro.getMessage());
        }
    }

    @FXML
    private void cancelarCadastro() {
        fecharJanela();
    }

    private void mostrarErro(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Erro");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}