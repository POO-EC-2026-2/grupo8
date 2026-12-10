//controller para o display da cozinha

package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.FuncionarioDao;
import com.ufg.atlas.database.ConexaoBanco;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.LocalizacaoMesa;
import com.ufg.atlas.modelos.PedidoCozinha;
import com.ufg.atlas.services.AutenticacaoService;
import com.ufg.atlas.services.PedidoService;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class CozinhaController {

    @FXML
    private TilePane painelPedidos;

    @FXML
    private Label lblUltimoPedido;

    @FXML
    private Label lblPedidosProntos;

    @FXML
    private Label lblPedidosNaFila;

    @FXML
    private Label lblPedidosEmPreparo;

    private PedidoService pedidoService;
    private Funcionario funcionario;
    private Timer timer;
    private boolean atualizacaoIniciada = false;
    private int ultimoIdMostrado = 0;
    
    private ArrayList<Integer> idsCards = new ArrayList<>();
    private ArrayList<Node> nosCards = new ArrayList<>();
    private ArrayList<CardCozinhaBarController> controllersCards = new ArrayList<>();

    public void definirPedidoService(PedidoService pedidoService){
        if (pedidoService == null) {
            throw new IllegalArgumentException("PedidoService nao pode ser nulo.");
        }
        this.pedidoService = pedidoService;
        iniciarAtualizacao();
    }

    public void definirFuncionario(Funcionario funcionario){
        this.funcionario = funcionario;
    }

    public void iniciarAtualizacao(){
        if (pedidoService == null){
            throw new IllegalStateException("Configure o PedidoService antes de iniciar a atualizacao.");
        }
        if (atualizacaoIniciada){
            return;
        }

        atualizacaoIniciada = true;
        timer = new Timer(true);

        TimerTask tarefa = new TimerTask(){
            @Override
            public void run(){
                consultarPedidos();
            }
        };
        timer.schedule(tarefa, 0, 5000);
    }

    private void consultarPedidos(){
        if (pedidoService == null || !atualizacaoIniciada){
            return;
        }

        try{
            List<PedidoCozinha> pedidos = pedidoService.buscarPedidosRecentes();
            Platform.runLater(() -> mostrarPedidos(pedidos));
        }catch (SQLException e){
            e.printStackTrace();
            Platform.runLater(() -> {
                if (lblUltimoPedido != null){
                    lblUltimoPedido.setText("Não foi possível atualizar os pedidos. Tentando novamente");
                }
            });
        } catch (Exception e){
            e.printStackTrace();
            Platform.runLater(() -> {
                if (lblUltimoPedido != null){
                    lblUltimoPedido.setText("Não foi possivel atualizar os pedidos. Tentando novamente");
                }
            });
        }
    }

    private void mostrarPedidos(List<PedidoCozinha> pedidos){
        if (!Platform.isFxApplicationThread()){
            List<PedidoCozinha> pedidosRecebidos = pedidos;
            Platform.runLater(() -> mostrarPedidos(pedidosRecebidos));
            return;
        }
        if (painelPedidos == null){
            return;
        }

        if (pedidos == null){
            pedidos = new ArrayList<>();
        }
        atualizarResumo(pedidos);

        ArrayList<Node> cardsParaMostrar = new ArrayList<>();

        for (int i = 0; i < pedidos.size(); i++){
            PedidoCozinha pedido = pedidos.get(i);
            if (pedido == null) {
                continue;
            }

            int id = pedido.obterId();
            if (id > ultimoIdMostrado){
                ultimoIdMostrado = id;
            }

            int posicaoExistente = -1;
            for (int j = 0; j < idsCards.size(); j++){
                if (idsCards.get(j) == id){
                    posicaoExistente = j;
                    break;
                }
            }

            CardCozinhaBarController cardController = null;
            Node noCard = null;

            if (posicaoExistente == -1){
                try{
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/" + escolherCard(pedido)));
                    noCard = loader.load();
                    cardController = loader.getController();
                    cardController.definirPedidoService(pedidoService);
                    idsCards.add(id);
                    nosCards.add(noCard);
                    controllersCards.add(cardController);
                } catch (IOException e){
                    e.printStackTrace();
                    continue;
                } catch (Exception e){
                    e.printStackTrace();
                    continue;
                }
            }else{
                cardController = controllersCards.get(posicaoExistente);
                noCard = nosCards.get(posicaoExistente);
            }

            cardController.exibirPedido(pedido);
            cardsParaMostrar.add(noCard);
        }
        for (int i = idsCards.size() - 1; i >= 0; i--){
            int idSalvo = idsCards.get(i);
            boolean aindaExiste = false;

            for (int j = 0; j < pedidos.size(); j++){
                PedidoCozinha p = pedidos.get(j);
                if (p != null && p.obterId() == idSalvo){
                    aindaExiste = true;
                    break;
                }
            }

            if (!aindaExiste){
                idsCards.remove(i);
                nosCards.remove(i);
                controllersCards.remove(i);
            }
        }

        painelPedidos.getChildren().clear();
        painelPedidos.getChildren().addAll(cardsParaMostrar);
        atualizarRotulo(pedidos.size());
    }

    private void atualizarResumo(List<PedidoCozinha> pedidos) {
        int prontos = 0;
        int naFila = 0;
        int emPreparo = 0;
        for (PedidoCozinha pedido : pedidos) {
            if (pedido == null || pedido.obterStatus() == null) {
                continue;
            }
            switch (pedido.obterStatus()) {
                case PRONTO -> prontos++;
                case PEDIDO, AGUARDANDO -> naFila++;
                case EM_PREPARO, EM_PRODUCAO -> emPreparo++;
                case CANCELADO -> { }
            }
        }
        lblPedidosProntos.setText(String.valueOf(prontos));
        lblPedidosNaFila.setText(String.valueOf(naFila));
        lblPedidosEmPreparo.setText(String.valueOf(emPreparo));
    }

    private String escolherCard(PedidoCozinha pedido){
        LocalizacaoMesa localizacao = null;
        if (pedido.obterComanda() != null && pedido.obterComanda().obterMesa() != null){
            localizacao = pedido.obterComanda().obterMesa().obterLocalizacao();
        }
        if (localizacao == LocalizacaoMesa.EXTERNA){
            return "Interface_Card_CB_Externo.fxml";
        }
        if (localizacao == LocalizacaoMesa.EMPORIO){
            return "Interface_Card_CB_Emporio.fxml";
        }
        return "Interface_Card_CB_Interno.fxml";
    }

    private void atualizarRotulo(int quantidadeExibida){
        if (lblUltimoPedido == null){
            return;
        }
        if (ultimoIdMostrado == 0){
            lblUltimoPedido.setText("Pedidos da cozinha (" + quantidadeExibida + ")");
        }else{
            lblUltimoPedido.setText("Pedidos da cozinha (" + quantidadeExibida + ") — último número: " + ultimoIdMostrado);
        }
    }

    public void pararAtualizacao(){
        atualizacaoIniciada = false;
        if (timer != null){
            timer.cancel();
        }
    }

    public int getUltimoIdMostrado(){
        return ultimoIdMostrado;
    }

    @FXML
    private void sair(){
        pararAtualizacao();
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Login.fxml"));
            Parent tela = loader.load();
            LoginGarcomController loginController = loader.getController();
            AutenticacaoService autenticacaoService = new AutenticacaoService(new FuncionarioDao(ConexaoBanco.getConexao()));
            autenticacaoService.sair(funcionario);
            loginController.definirAutenticacaoService(autenticacaoService);
            Stage stage = (Stage) painelPedidos.getScene().getWindow();
            stage.setTitle("Atlas — Login");
            painelPedidos.getScene().setRoot(tela);
        }catch (Exception erro){
            mostrarErro(erro.getMessage());
        }
    }

    private void mostrarErro(String mensagem){
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Erro");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}
