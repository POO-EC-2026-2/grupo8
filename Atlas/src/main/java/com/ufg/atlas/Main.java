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
            alimentoDao.criar(new Alimento("Camarões na Mostarda e Mel", "Camarões com molho de mostarda e mel", 115.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Salmão ao Maracujá", "Salmão servido com molho de maracujá", 130.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Filé ao Brie", "Filé acompanhado de queijo brie", 98.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Fraldinha ao Iogurte", "Fraldinha servida com molho de iogurte", 98.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Frango a La Kiev", "Frango preparado à moda Kiev", 95.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Medalhão à Parisienne", "Medalhão grelhado com molho francês de ervas, arroz de cebolas caramelizadas, alho-poró e batatas noisette", 125.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Medalhão Gratin", "Medalhão gratinado", 125.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Medalhão Box", "Medalhão servido com acompanhamentos", 125.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Picanha ao Biro-Biro", "Picanha acompanhada de arroz biro-biro", 150.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Picanha Oswaldo Aranha", "Picanha preparada à moda Oswaldo Aranha", 275.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Medalhão à Piamontesa", "Medalhão servido à moda piamontesa", 250.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Filé Mignon de Sol", "Filé mignon preparado ao estilo carne de sol", 250.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Filé à Parmegiana", "Filé empanado com molho e queijo gratinado", 250.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Bacalhau do Chef", "Bacalhau preparado à moda do chef", 185.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Bacalhau ao Forno", "Bacalhau assado no forno", 330.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Salmão Trufado", "Salmão com toque de trufas", 125.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Robalo ao Jade", "Robalo servido com molho Jade", 134.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Peixe na Telha", "Peixe assado e servido na telha", 230.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Moqueca Robalo e Camarão", "Moqueca de robalo com camarões", 299.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Rigatoni a la Vodka", "Massa rigatoni com molho à base de vodka", 120.00, CategoriaAlimento.PASTAS, 1));
            alimentoDao.criar(new Alimento("Ravioli de Mussarela de Búfala", "Ravioli recheado com mussarela de búfala", 89.00, CategoriaAlimento.PASTAS, 1));
            alimentoDao.criar(new Alimento("Farfalle ao Grana Padano", "Massa farfalle com queijo Grana Padano", 115.00, CategoriaAlimento.PASTAS, 1));
            alimentoDao.criar(new Alimento("Filetto ao Brie", "Filé servido com queijo brie", 115.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Fettuccine ao Vinho", "Fettuccine preparado com molho ao vinho", 125.00, CategoriaAlimento.PASTAS, 1));
            alimentoDao.criar(new Alimento("Risotto do Cerrado", "Risoto inspirado em ingredientes do cerrado", 210.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Risotto de Camarão", "Risoto com camarões", 310.00, CategoriaAlimento.PRATOS, 1));
            
            alimentoDao.criar(new Alimento("Carpaccio Clássico", "Finas fatias de carne servidas como aperitivo", 97.00, CategoriaAlimento.FRIOS, 1));
            alimentoDao.criar(new Alimento("Ceviche de Tilápia", "Tilápia marinada e servida fria", 74.00, CategoriaAlimento.FRIOS, 1));
            alimentoDao.criar(new Alimento("Burrata com Pesto & Parma", "Burrata com pesto e presunto Parma", 120.00, CategoriaAlimento.FRIOS, 1));
            alimentoDao.criar(new Alimento("Steak Tartare", "Carne bovina crua temperada e servida fria", 114.00, CategoriaAlimento.FRIOS, 1));
            alimentoDao.criar(new Alimento("Salada Caprese", "Salada de tomate, mussarela e manjericão", 62.00, CategoriaAlimento.FRIOS, 1));
            
            alimentoDao.criar(new Alimento("Couvert", "Seleção de acompanhamentos para iniciar a refeição", 40.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Guioza de Porco", "Pastéis orientais recheados com carne suína", 60.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Bolinho de Bacalhau", "Bolinho frito de bacalhau", 89.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Coxinha de rabada (10 unidades)", "Coxinhas recheadas com rabada", 86.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Bolinho de Carne de Sol com Catupiry", "Bolinho de carne de sol recheado com Catupiry", 90.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Pastelzinho", "Pastéis pequenos servidos como aperitivo", 74.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Linguiça de Costela - 6 unidades", "Porção de linguiças de costela", 80.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Pancetta com Mel Picante", "Pancetta servida com mel picante", 65.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("A Palito na Chapa (Com Cebola e Tomate)", "Carne servida na chapa com cebola e tomate", 260.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Aberta e Grelhada na Chapa", "Carne aberta e grelhada na chapa", 260.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("A Palito à Francesa", "Carne servida à moda francesa", 260.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Ao Creme de Grana Padano com Amêndoas", "Carne ao creme de Grana Padano com amêndoas", 140.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Filé aos Três Queijos", "Filé servido com molho de três queijos", 140.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Parmegiana a Palito", "Tiras de carne empanadas com molho e queijo", 140.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Carré de Cordeiro com Crosta de Pistache", "Carré de cordeiro com crosta de pistache", 250.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Carré de Cordeiro em Mostarda e Mel", "Carré de cordeiro com molho de mostarda e mel", 250.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Bacalhau Assado no Forno", "Bacalhau assado no forno", 320.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Bacalhau em Natas Gratinado", "Bacalhau com natas, gratinado", 320.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Surubim ao Molho Jade", "Surubim servido com molho Jade", 140.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Camarão ao Brie & Camembert", "Camarões com queijos brie e camembert", 180.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Iscas de Peixe à Milanesa com Molho Tártaro", "Iscas de peixe empanadas com molho tártaro", 130.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Panelinha de Frutos do Mar", "Seleção de frutos do mar servida na panelinha", 220.00, CategoriaAlimento.PRATOS, 1));
            alimentoDao.criar(new Alimento("Focaccia de Parmesão", "Focaccia com queijo parmesão", 74.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Calzone de Mignon", "Calzone recheado com filé mignon", 97.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Burrata Crocante", "Burrata preparada com cobertura crocante", 90.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Provoleta", "Queijo provolone grelhado", 80.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Berinjela da Forneria", "Berinjela preparada na forneria", 58.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Alcachofra da Forneria", "Alcachofra preparada na forneria", 75.00, CategoriaAlimento.PETISCO, 1));
            alimentoDao.criar(new Alimento("Mix de Bruschettas (6 un - Baguette parisiense)", "Seis bruschettas em baguete parisiense", 67.00, CategoriaAlimento.PETISCO, 1));
            
            alimentoDao.criar(new Alimento("Quatro Queijos", "Pizza com combinação de quatro queijos", 110.00, CategoriaAlimento.PIZZA, 1));
            alimentoDao.criar(new Alimento("Marguerita", "Pizza com tomate, queijo e manjericão", 101.00, CategoriaAlimento.PIZZA, 1));
            alimentoDao.criar(new Alimento("Calabresa", "Pizza com calabresa", 110.00, CategoriaAlimento.PIZZA, 1));
            alimentoDao.criar(new Alimento("Frango com Catupiry", "Pizza de frango com Catupiry", 101.00, CategoriaAlimento.PIZZA, 1));
            alimentoDao.criar(new Alimento("Pizza Portuguesa", "Pizza com cobertura à portuguesa", 120.00, CategoriaAlimento.PIZZA, 1));
            alimentoDao.criar(new Alimento("Pizza Especial", "Pizza com cobertura especial da casa", 134.00, CategoriaAlimento.PIZZA, 1));
            alimentoDao.criar(new Alimento("Pecorino", "Pizza com queijo pecorino", 150.00, CategoriaAlimento.PIZZA, 1));
            alimentoDao.criar(new Alimento("Gustini", "Pizza Gustini", 101.00, CategoriaAlimento.PIZZA, 1));
            
            alimentoDao.criar(new Alimento("Filé ao Grana Padano", "Sanduíche de filé com queijo Grana Padano", 55.00, CategoriaAlimento.HAMBURGUER, 1));
            alimentoDao.criar(new Alimento("Filé Especial", "Sanduíche de filé com acompanhamentos especiais", 55.00, CategoriaAlimento.HAMBURGUER, 1));
            alimentoDao.criar(new Alimento("Cheese Mignon", "Sanduíche de filé mignon com queijo", 55.00, CategoriaAlimento.HAMBURGUER, 1));
            alimentoDao.criar(new Alimento("Filé da Maria", "Sanduíche de filé da Maria", 55.00, CategoriaAlimento.HAMBURGUER, 1));
            alimentoDao.criar(new Alimento("Filé ao Catupiry", "Sanduíche de filé com Catupiry", 55.00, CategoriaAlimento.HAMBURGUER, 1));
            alimentoDao.criar(new Alimento("Filé ao Trio de Cogumelos", "Sanduíche de filé com trio de cogumelos", 58.00, CategoriaAlimento.HAMBURGUER, 1));
            
            alimentoDao.criar(new Alimento("Petit Gateau", "Sobremesa com sorvete, chocolate e maracujá", 30.00, CategoriaAlimento.SOBREMESAS, 1));
            alimentoDao.criar(new Alimento("Petit Havana", "Sobremesa com sorvete, doce de leite e frutas vermelhas", 28.00, CategoriaAlimento.SOBREMESAS, 1));
            alimentoDao.criar(new Alimento("Creme Brûlée", "Sobremesa", 26.00, CategoriaAlimento.SOBREMESAS, 1));
            alimentoDao.criar(new Alimento("Creme de Mamão Papaya", "Sobremesa", 25.00, CategoriaAlimento.SOBREMESAS, 1));
        }

        BebidaDao bebidaDao = new BebidaDao(ConexaoBanco.getConexao());
        if (bebidaDao.ListarTodos().isEmpty()) {
            bebidaDao.criar(new Bebida("Coca-Cola lata", "350 ml", 9.00, CategoriaBebida.REFRIGERANTE));
            bebidaDao.criar(new Bebida("Coca-Cola Zero lata", "350 ml", 9.00, CategoriaBebida.REFRIGERANTE));
            bebidaDao.criar(new Bebida("Guaraná lata", "350 ml", 8.50, CategoriaBebida.REFRIGERANTE));
            bebidaDao.criar(new Bebida("Guaraná Zero lata", "350 ml", 8.50, CategoriaBebida.REFRIGERANTE));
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
            
            bebidaDao.criar(new Bebida("Aperol Spritz", "Espumante, Aperol e Água com gás", 23.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Piña Colada", "Creme de Leite, Suco de Abacaxi, Rum, Leite de Coco e Coco Ralado", 25.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Mojito", "Rum, Limão, Hortelã e Água gaseificada", 22.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Dry Martini", "Martini Seco, Gin e Azeitona", 19.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Negroni", "Campari, Gin, Laranja e Vermute Rosso", 25.00, CategoriaBebida.DRINK));
            bebidaDao.criar(new Bebida("Caipirinha", "Cachaça, Limão e Açúcar", 20.00, CategoriaBebida.DRINK));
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
            bebidaDao.criar(new Bebida("Vistalba Corte A", "Argentino, Safra: 2018", 588.00, CategoriaBebida.VINHO_TINTO));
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
