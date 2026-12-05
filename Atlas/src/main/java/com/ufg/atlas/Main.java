package com.ufg.atlas;

import com.j256.ormlite.table.TableUtils;
import com.ufg.atlas.controllers.LoginGarcomController;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.dao.FuncionarioDao;
import com.ufg.atlas.modelos.Alimento;
import com.ufg.atlas.modelos.Bebida;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.ItemSolicitado;
import com.ufg.atlas.modelos.Mesa;
import com.ufg.atlas.modelos.Produto;
import com.ufg.atlas.modelos.NivelAcesso;
import com.ufg.atlas.services.AutenticacaoService;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        ConexaoBanco.conectar();
        criarTabelas();
        ConexaoBanco.atualizarTabelaFuncionario();
        ConexaoBanco.atualizarTabelaComanda();
        ConexaoBanco.atualizarTabelaItemSolicitado();

        FuncionarioDao funcionarioDao = new FuncionarioDao(ConexaoBanco.getConexao());
        AutenticacaoService autenticacaoService = new AutenticacaoService(funcionarioDao);
        criarContasDemonstracao(autenticacaoService, funcionarioDao);

        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/com/ufg/atlas/views/Interface_Login.fxml"));
        Scene scene = new Scene(loader.load());
        LoginGarcomController controller = loader.getController();
        controller.setAutenticacaoService(autenticacaoService);

        stage.setTitle("Atlas — Login");
        stage.setScene(scene);
        stage.setMinWidth(420);
        stage.setMinHeight(360);
        stage.show();
    }

    private void criarContasDemonstracao(AutenticacaoService autenticacaoService,
                                         FuncionarioDao funcionarioDao) throws Exception {
        if (funcionarioDao.findByEmail("cozinha@atlas.local") == null) {
            autenticacaoService.cadastrarFuncionario("Cozinha", "cozinha@atlas.local",
                    "Cozinha123!", NivelAcesso.NIVEL_1);
        }
        if (funcionarioDao.findByEmail("garcom@atlas.local") == null) {
            autenticacaoService.cadastrarFuncionario("Garçom", "garcom@atlas.local",
                    "Garcom123!", NivelAcesso.NIVEL_2);
        }
        if (funcionarioDao.findByEmail("gerente@atlas.local") == null) {
            autenticacaoService.cadastrarFuncionario("Gerente", "gerente@atlas.local",
                    "Gerente123!", NivelAcesso.NIVEL_3);
        }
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
        ConexaoBanco.fechar();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
