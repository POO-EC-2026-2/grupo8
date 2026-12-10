package com.ufg.atlas;

import com.j256.ormlite.table.TableUtils;
import com.ufg.atlas.controllers.LoginGarcomController;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.dao.FuncionarioDao;
import com.ufg.atlas.dao.AlimentoDao;
import com.ufg.atlas.dao.BebidaDao;
import com.ufg.atlas.dao.MesaDao;
import com.ufg.atlas.modelos.Alimento;
import com.ufg.atlas.modelos.Bebida;
import com.ufg.atlas.modelos.CategoriaAlimento;
import com.ufg.atlas.modelos.CategoriaBebida;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.ItemSolicitado;
import com.ufg.atlas.modelos.LocalizacaoMesa;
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
        ConexaoBanco.atualizarTabelaMesa();

        FuncionarioDao funcionarioDao = new FuncionarioDao(ConexaoBanco.getConexao());
        AutenticacaoService autenticacaoService = new AutenticacaoService(funcionarioDao);
        criarContasDemonstracao(autenticacaoService, funcionarioDao);
        criarMesasIniciais();
        criarProdutosIniciais();

        for (int i = 0; i < 3; i++) {
            Stage janela = i == 0 ? stage : new Stage();
            abrirJanelaLogin(janela, autenticacaoService);
        }
    }

    private void abrirJanelaLogin(Stage stage, AutenticacaoService autenticacaoService)
            throws Exception {
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/com/ufg/atlas/views/Interface_Login.fxml"));
        Scene scene = new Scene(loader.load());
        LoginGarcomController controller = loader.getController();
        controller.definirAutenticacaoService(autenticacaoService);

        stage.setTitle("Atlas — Login");
        stage.setScene(scene);
        stage.setMinWidth(420);
        stage.setMinHeight(360);
        stage.show();
    }

    private void criarContasDemonstracao(AutenticacaoService autenticacaoService,
                                         FuncionarioDao funcionarioDao) throws Exception {
        if (funcionarioDao.acharPeloEmail("cozinha@atlas.local") == null) {
            autenticacaoService.cadastrarFuncionario("Cozinha", "cozinha@atlas.local",
                    "Cozinha123!", NivelAcesso.NIVEL_1);
        }
        if (funcionarioDao.acharPeloEmail("garcom@atlas.local") == null) {
            autenticacaoService.cadastrarFuncionario("Garçom", "garcom@atlas.local",
                    "Garcom123!", NivelAcesso.NIVEL_2);
        }
        if (funcionarioDao.acharPeloEmail("gerente@atlas.local") == null) {
            autenticacaoService.cadastrarFuncionario("Gerente", "gerente@atlas.local",
                    "Gerente123!", NivelAcesso.NIVEL_3);
        }
    }

    private void criarMesasIniciais() throws Exception {
        MesaDao mesaDao = new MesaDao(ConexaoBanco.getConexao());
        if (!mesaDao.ListarTodos().isEmpty()) {
            return;
        }
        for (int numero = 1; numero <= 10; numero++) {
            LocalizacaoMesa localizacao = LocalizacaoMesa.INTERNA;
            if (numero >= 9) {
                localizacao = LocalizacaoMesa.EMPORIO;
            } else if (numero >= 5) {
                localizacao = LocalizacaoMesa.EXTERNA;
            }
            mesaDao.criar(new Mesa(numero, localizacao));
        }
    }

    private void criarProdutosIniciais() throws Exception {
        AlimentoDao alimentoDao = new AlimentoDao(ConexaoBanco.getConexao());
        if (alimentoDao.ListarTodos().isEmpty()) {
            alimentoDao.criar(new Alimento("Hambúrguer da casa", "Pão, carne, queijo e salada",
                    32.90, CategoriaAlimento.HAMBURGUER, 1));
            alimentoDao.criar(new Alimento("Hambúrguer duplo", "Duas carnes e queijo cheddar",
                    39.90, CategoriaAlimento.HAMBURGUER, 1));
            alimentoDao.criar(new Alimento("Hambúrguer de frango", "Frango empanado e maionese",
                    29.90, CategoriaAlimento.HAMBURGUER, 1));
            alimentoDao.criar(new Alimento("Hambúrguer vegetariano", "Grão-de-bico e legumes",
                    34.90, CategoriaAlimento.HAMBURGUER, 1));
        }

        BebidaDao bebidaDao = new BebidaDao(ConexaoBanco.getConexao());
        if (bebidaDao.ListarTodos().isEmpty()) {
            bebidaDao.criar(new Bebida("Refrigerante lata", "350 ml", 7.00, CategoriaBebida.REFRIGERANTE));
            bebidaDao.criar(new Bebida("Água mineral", "500 ml", 5.00, CategoriaBebida.AGUA));
            bebidaDao.criar(new Bebida("Suco de laranja", "Natural, 400 ml", 10.00, CategoriaBebida.SUCO_NATURAL));
            bebidaDao.criar(new Bebida("Cerveja long neck", "355 ml", 12.00, CategoriaBebida.ALCOOLICA));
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
