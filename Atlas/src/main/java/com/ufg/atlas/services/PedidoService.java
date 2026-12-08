//este pedaco de codigo funciona como service para o display da cozinha
//busca os pedidos mais recentes da cozinha
//tambem atua recebendo o comando do cozinheiro ao clicar no pedido e alterando seu status no banco de dados

package com.ufg.atlas.services;

import com.ufg.atlas.dao.ComandaDao;
import com.ufg.atlas.dao.ItemSolicitadoDao;
import com.ufg.atlas.modelos.Alimento;
import com.ufg.atlas.modelos.Bebida;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.ItemSolicitado;
import com.ufg.atlas.modelos.PedidoCozinha;
import com.ufg.atlas.modelos.StatusPedidoCozinha;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PedidoService{

    private static final int QUANTIDADE_PEDIDOS_TELA = 18;

    private final ComandaDao comandaDao;
    private final ItemSolicitadoDao itemSolicitadoDao;

    private int ultimoIdVisto;

    public PedidoService(ComandaDao comandaDao, ItemSolicitadoDao itemSolicitadoDao){
        if (comandaDao == null) {
            throw new IllegalArgumentException("ComandaDao não pode ser nulo.");
        }
        if (itemSolicitadoDao == null) {
            throw new IllegalArgumentException("ItemSolicitadoDao não pode ser nulo.");
        }

        this.comandaDao = comandaDao;
        this.itemSolicitadoDao = itemSolicitadoDao;
    }

    public synchronized List<PedidoCozinha> buscarPedidosRecentes() throws SQLException{
        List<PedidoCozinha> pedidos = new ArrayList<>();

        List<Comanda> comandasEnviadas = new ArrayList<>();
        for (Comanda comanda : comandaDao.listAll()) {
            if (comanda.obterEnviadaCozinhaEm() <= 0) {
                continue;
            }
            if (comanda.obterStatusCozinha() == StatusPedidoCozinha.CANCELADO) {
                continue;
            }
            comandasEnviadas.add(comanda);
        }
        comandasEnviadas.sort((a, b) -> Integer.compare(b.obterId(), a.obterId()));

        for (Comanda comanda : comandasEnviadas) {
            if (pedidos.size() == QUANTIDADE_PEDIDOS_TELA) {
                break;
            }
            List<ItemSolicitado> alimentos = new ArrayList<>();
            for (ItemSolicitado item : itemSolicitadoDao.listByComanda(comanda.obterId())) {
                if (item.obterProduto() instanceof Alimento || item.obterProduto() instanceof Bebida) {
                    alimentos.add(item);
                }
            }
            if (alimentos.isEmpty()) {
                continue;
            }
            pedidos.add(new PedidoCozinha(comanda, alimentos));
            ultimoIdVisto = Math.max(ultimoIdVisto, comanda.obterId());
        }
        return pedidos;
    }

    public synchronized void enviarParaCozinha(int idComanda) throws SQLException{
        Comanda comanda = exigirComanda(idComanda);

        comanda.definirEnviadaCozinhaEm(System.currentTimeMillis());
        comanda.definirStatusCozinha(StatusPedidoCozinha.PEDIDO);
        comandaDao.update(comanda);
    }

    public synchronized StatusPedidoCozinha avancarStatus(int idComanda) throws SQLException{
        Comanda comanda = exigirComanda(idComanda);
        StatusPedidoCozinha atual = obterStatusValido(comanda);

        StatusPedidoCozinha proximo;
        switch (atual){
            case PEDIDO, AGUARDANDO -> proximo = StatusPedidoCozinha.EM_PRODUCAO;
            case EM_PRODUCAO, EM_PREPARO -> proximo = StatusPedidoCozinha.PRONTO;
            case PRONTO, CANCELADO -> {
                return atual;
            }
            default -> throw new IllegalStateException("Status de cozinha não reconhecido: " + atual);
        }

        comanda.definirStatusCozinha(proximo);
        comandaDao.update(comanda);
        return proximo;
    }

    public synchronized void definirStatus(int idComanda, StatusPedidoCozinha novoStatus)
            throws SQLException {
        if (novoStatus == null){
            throw new IllegalArgumentException("O status não pode ser nulo.");
        }

        Comanda comanda = exigirComanda(idComanda);
        comanda.definirStatusCozinha(novoStatus);

        if (novoStatus == StatusPedidoCozinha.CANCELADO && comanda.obterEnviadaCozinhaEm() <= 0){
            comanda.definirEnviadaCozinhaEm(System.currentTimeMillis());
        }

        comandaDao.update(comanda);
    }

    public synchronized int obterUltimoIdVisto(){
        return ultimoIdVisto;
    }

    private StatusPedidoCozinha obterStatusValido(Comanda comanda){
        StatusPedidoCozinha status = comanda.obterStatusCozinha();
        return status == null ? StatusPedidoCozinha.PEDIDO : status;
    }

    private Comanda exigirComanda(int idComanda) throws SQLException{
        for (Comanda comanda : comandaDao.listAll()){
            if (comanda.obterId() == idComanda){
                return comanda;
            }
        }
        throw new IllegalArgumentException("Comanda #" + idComanda + " não foi encontrada.");
    }
}
