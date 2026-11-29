package com.ufg.atlas;

import com.j256.ormlite.table.TableUtils;
import com.ufg.atlas.controllers.CozinhaController;
import com.ufg.atlas.dao.ComandaDao;
import com.ufg.atlas.dao.ItemSolicitadoDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Alimento;
import com.ufg.atlas.modelos.Bebida;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.ItemSolicitado;
import com.ufg.atlas.modelos.Mesa;
import com.ufg.atlas.modelos.Produto;
import com.ufg.atlas.services.PedidoService;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private CozinhaController cozinhaController;

    @Override
    public void start(Stage stage) throws Exception {
        ConexaoBanco.conectar();
        criarTabelas();

        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/com/ufg/atlas/views/Interface_Cozinha.fxml"));
        Scene scene = new Scene(loader.load());

        cozinhaController = loader.getController();
        cozinhaController.setPedidoService(new PedidoService(
                new ComandaDao(ConexaoBanco.getConexao()),
                new ItemSolicitadoDao(ConexaoBanco.getConexao())));

        stage.setTitle("Atlas — Cozinha");
        stage.setScene(scene);
        stage.setMinWidth(800);
        stage.setMinHeight(500);
        stage.show();
    }

    private void criarTabelas() throws Exception {
        TableUtils.createTableIfNotExists(ConexaoBanco.getConexao(), Mesa.class);
        TableUtils.createTableIfNotExists(ConexaoBanco.getConexao(), Funcionario.class);
        TableUtils.createTableIfNotExists(ConexaoBanco.getConexao(), Produto.class);
        TableUtils.createTableIfNotExists(ConexaoBanco.getConexao(), Alimento.class);
        TableUtils.createTableIfNotExists(ConexaoBanco.getConexao(), Bebida.class);
        TableUtils.createTableIfNotExists(ConexaoBanco.getConexao(), Comanda.class);
        TableUtils.createTableIfNotExists(ConexaoBanco.getConexao(), ItemSolicitado.class);
    }

    @Override
    public void stop() throws Exception {
        if (cozinhaController != null) {
            cozinhaController.pararAtualizacao();
        }
        ConexaoBanco.fechar();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
