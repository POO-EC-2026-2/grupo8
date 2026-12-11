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
            bebidaDao.criar(new Bebida("Coca Cola lata", "350 ml", 9.00, CategoriaBebida.REFRIGERANTE));
            bebidaDao.criar(new Bebida("Coca Cola Zero lata", "350 ml", 9.00, CategoriaBebida.REFRIGERANTE));
            bebidaDao.criar(new Bebida("Guarana lata", "350 ml", 8.50, CategoriaBebida.REFRIGERANTE));
            bebidaDao.criar(new Bebida("Guarana Zero lata", "350 ml", 8.50, CategoriaBebida.REFRIGERANTE));
            bebidaDao.criar(new Bebida("Fanta Laranja lata", "350 ml", 7.50, CategoriaBebida.REFRIGERANTE));
            bebidaDao.criar(new Bebida("Fanta Uva lata", "350 ml", 7.50, CategoriaBebida.REFRIGERANTE));
            
            bebidaDao.criar(new Bebida("Água sem gás", "500 ml", 7.00, CategoriaBebida.AGUA));
            bebidaDao.criar(new Bebida("Água com gás", "500 ml", 7.00, CategoriaBebida.AGUA));
            bebidaDao.criar(new Bebida("H2O", "350 ml", 8.00, CategoriaBebida.AGUA));
            bebidaDao.criar(new Bebida("H2O Zero", "350 ml", 8.00, CategoriaBebida.AGUA));
            
            bebidaDao.criar(new Bebida("Suco de laranja", "Natural, 400 ml", 10.00, CategoriaBebida.SUCO_NATURAL));
            bebidaDao.criar(new Bebida("Suco de Uva", "Natural, 400 ml", 10.00, CategoriaBebida.SUCO_NATURAL));
            bebidaDao.criar(new Bebida("Suco de Morango", "Natural, 400 ml", 10.00, CategoriaBebida.SUCO_NATURAL));
            bebidaDao.criar(new Bebida("Suco de Limão", "Natural, 400 ml", 10.00, CategoriaBebida.SUCO_NATURAL));
            bebidaDao.criar(new Bebida("Suco de Frutas Vermelhas", "Natural, 400 ml", 10.00, CategoriaBebida.SUCO_NATURAL));
            bebidaDao.criar(new Bebida("Suco de Tomate", "Natural, 400 ml", 10.00, CategoriaBebida.SUCO_NATURAL));
            bebidaDao.criar(new Bebida("Suco de Acerola", "Natural, 400 ml", 10.00, CategoriaBebida.SUCO_NATURAL));
            bebidaDao.criar(new Bebida("Suco de Abacaxi", "Natural, 400 ml", 10.00, CategoriaBebida.SUCO_NATURAL));
            bebidaDao.criar(new Bebida("Suco de Abacaxi com Hortelã", "Natural, 400 ml", 10.00, CategoriaBebida.SUCO_NATURAL));
            bebidaDao.criar(new Bebida("Suco de Maracujá", "Natural, 400 ml", 10.00, CategoriaBebida.SUCO_NATURAL));
            bebidaDao.criar(new Bebida("Suco de Caju", "Natural, 400 ml", 10.00, CategoriaBebida.SUCO_NATURAL));
            bebidaDao.criar(new Bebida("Suco de Melancia", "Natural, 400 ml", 10.00, CategoriaBebida.SUCO_NATURAL));
            
            bebidaDao.criar(new Bebida("Heineken", "600 ml", 19.00, CategoriaBebida.ALCOOLICA));
            bebidaDao.criar(new Bebida("Amstel", "600 ml", 18.00, CategoriaBebida.ALCOOLICA));
            bebidaDao.criar(new Bebida("Heineken long neck", "350 ml", 14.00, CategoriaBebida.ALCOOLICA));
            bebidaDao.criar(new Bebida("Sol long neck", "350 ml", 12.00, CategoriaBebida.ALCOOLICA));
            bebidaDao.criar(new Bebida("Amstel long neck", "350 ml", 13.00, CategoriaBebida.ALCOOLICA));
            bebidaDao.criar(new Bebida("Heineken Zero", "350 ml", 14.00, CategoriaBebida.ALCOOLICA));
            bebidaDao.criar(new Bebida("Amstel Zero", "350 ml", 13.00, CategoriaBebida.ALCOOLICA));
            bebidaDao.criar(new Bebida("Chopp Amstel", "400 ml", 14.00, CategoriaBebida.ALCOOLICA));
            bebidaDao.criar(new Bebida("Chopp Heineken", "400 ml", 15.00, CategoriaBebida.ALCOOLICA));
            
            bebidaDao.criar(new Bebida("Aperol Splitz", "Espumante, Aperol e Água com gás", 23.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Piña Colada", "Creme de Leite, Suco de Abacaxi, Rum, Leite de Coco e Coco Ralado", 25.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Mojito", "Rum, Limão, Hortelã e Água gaseificada", 22.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Dry Martini", "Martini Seco, Gin e Azeitona", 19.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Negroni", "Campari, Gin, Laranja e Vermuth Rasso", 25.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Caipirinha", "Limonada e Vodka", 20.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Moscow Mule", "Vodka, Limão, Xarope e Espuma de Gengibre e Simple Syrup", 25.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Amora Mule", "Vodka, Amora, Xarope e Espuma de Gengibre e Simple Syrup", 25.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Maracujá Mule", "Vodka, Maracujá, Xarope e Espuma de Gengibre e Simple Syrup", 25.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Gin Tônica", "Gin e Água Tônica", 35.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Gin Tropical", "Gin, Água Tônica, Polpa de Maracujá e Cítricos", 35.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Fitzgerald", "Gin Tanqueray, Limão Siciliano e Bitter Angostura", 37.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Tanqueray Rose", "Gin Tanqueray, Morango, Laranja, Alecrim e Tônica Rose", 36.00, CategoriaBebida.DRINK));

            bebidaDao.criar(new Bebida("Temporada Chardonnay", "Argentino, Safra: 2024", 117.00, CategoriaBebida.VINHO_BRANCO));
            bebidaDao.criar(new Bebida("Otra Piel Gen Del Alma Chardonnay", "Argentino, Safra: 2023", 464.00, CategoriaBebida.VINHO_BRANCO));
            bebidaDao.criar(new Bebida("JIJIJI CHENIN BLANC", "Argentino, Safra: 2022", 200.00, CategoriaBebida.VINHO_BRANCO));
            
            bebidaDao.criar(new Bebida("Crua Chan Malbec", "Argentino, Safra: 2020", 365.00, CategoriaBebida.VINHO_TINTO));
            bebidaDao.criar(new Bebida("Vistalba Corte A", "Argentino, Safra 2018", 588.00, CategoriaBebida.VINHO_TINTO));
            bebidaDao.criar(new Bebida("La Consulta Malbec", "Argentino, Safra: 2024", 126.00, CategoriaBebida.VINHO_TINTO));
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
