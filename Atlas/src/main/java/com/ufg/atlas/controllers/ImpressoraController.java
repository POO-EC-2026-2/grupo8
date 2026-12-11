package com.ufg.atlas.controllers;

import com.ufg.atlas.dao.ItemSolicitadoDao;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.ItemSolicitado;
import com.ufg.atlas.services.ImpressoraService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class ImpressoraController {

    private final ImpressoraService impressoraService;

    public ImpressoraController(ItemSolicitadoDao itemSolicitadoDao) {
        impressoraService = new ImpressoraService(itemSolicitadoDao);
    }

    public void imprimirPedidoCozinha(Comanda comanda, List<ItemSolicitado> itens) throws IOException {
        impressoraService.imprimirPedidoCozinha(comanda, itens);
    }

    public void imprimirConta(Comanda comanda) throws IOException, SQLException {
        impressoraService.imprimirConta(comanda);
    }
}
