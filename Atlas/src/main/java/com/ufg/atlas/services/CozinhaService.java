package com.ufg.atlas.services;

import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Cozinha;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.ItemSolicitado;
import com.ufg.atlas.modelos.NivelAcesso;
import com.ufg.atlas.modelos.PedidoCozinha;
import com.ufg.atlas.modelos.StatusComanda;
import com.ufg.atlas.modelos.StatusPedidoCozinha;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class CozinhaService {

    private final Cozinha cozinha;
    private final Map<PedidoCozinha, StatusPedidoCozinha> statusPorPedido;
    private final Map<PedidoCozinha, List<ItemSolicitado>> itensPorPedido;

    //Traduz o nível do funcionário para um inteiro
    //Método para facilizar a manipulação dos demais métodos
    private int obterValorNivel(NivelAcesso nivel) {
        if (nivel == null) {
            return -1;
        }
        switch (nivel) {
            case NIVEL_0:
                return 0;
            case NIVEL_1:
                return 1;
            case NIVEL_2:
                return 2;
            case NIVEL_3:
                return 3;
            default:
                return nivel.ordinal();
        }
    }
    
    
    //Verifica o nível mimímo do funcionário
    private void validarNivelMinimo(Funcionario funcionario, int nivelMinimo, String acao) {
        if (funcionario == null) {
            throw new IllegalArgumentException("O funcionário não pode ser nulo.");
        }
        if (obterValorNivel(funcionario.obterNivel()) < nivelMinimo) {
            throw new SecurityException("Acesso negado para '" + funcionario.obterNome()
                    + "' (nível: " + funcionario.obterNivel()
                    + "). É necessário NIVEL_" + nivelMinimo + " ou superior para " + acao + ".");
        }
    }
    
    
    
    public CozinhaService() {
        this(new Cozinha());
    }

    
    //Inicializa o CozinhaService
    public CozinhaService(Cozinha cozinha) {
        if (cozinha == null) {
            throw new IllegalArgumentException("A instância de Cozinha não pode ser nula.");
        }
        this.cozinha = cozinha;
        this.statusPorPedido = new LinkedHashMap<>();
        this.itensPorPedido = new LinkedHashMap<>();
    }

    //Registra e enfileira o pedido para a cozinha
    public PedidoCozinha enviarPedidoParaCozinha(Funcionario operador, Comanda comanda, List<ItemSolicitado> itens) {
        validarNivelMinimo(operador, 2, "enviar pedidos da comanda para a cozinha");
        if (comanda == null) {
            throw new IllegalArgumentException("A comanda não pode ser nula.");
        }
        if (comanda.obterStatus() != StatusComanda.ABERTA) {
            throw new IllegalStateException("Não é possível enviar pedidos de uma comanda que não está aberta.");
        }
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("O pedido para a cozinha deve conter ao menos um item.");
        }

        PedidoCozinha pedido = new PedidoCozinha(comanda);
        cozinha.adicionarPedido(pedido);
        statusPorPedido.put(pedido, StatusPedidoCozinha.AGUARDANDO);
        itensPorPedido.put(pedido, new ArrayList<>(itens));
        return pedido;
    }

    
    //Atualiza o status do pedido de AGUARDANDO para EM_PREPARO
    public void iniciarPreparo(Funcionario funcionario, PedidoCozinha pedido) {
        validarNivelMinimo(funcionario, 1, "iniciar preparo na cozinha");
        StatusPedidoCozinha statusAtual = exigirPedidoNaFila(pedido);
        if (statusAtual != StatusPedidoCozinha.AGUARDANDO) {
            throw new IllegalStateException("Somente pedidos aguardando podem entrar em preparo.");
        }
        statusPorPedido.put(pedido, StatusPedidoCozinha.EM_PREPARO);
    }

    
    //Atualiza o status do pedido para PRONTO
    public void marcarComoPronto(Funcionario funcionario, PedidoCozinha pedido) {
        validarNivelMinimo(funcionario, 1, "marcar pedido como pronto");
        StatusPedidoCozinha statusAtual = exigirPedidoNaFila(pedido);
        if (statusAtual == StatusPedidoCozinha.PRONTO) {
            throw new IllegalStateException("O pedido já foi marcado como pronto.");
        }
        statusPorPedido.put(pedido, StatusPedidoCozinha.PRONTO);
    }

    
    //Se registrado como estregue, retira o pedido da fila
    public void finalizarEntrega(Funcionario operador, PedidoCozinha pedido) {
        validarNivelMinimo(operador, 2, "retirar pedido para entrega na mesa");
        StatusPedidoCozinha statusAtual = exigirPedidoNaFila(pedido);
        if (statusAtual != StatusPedidoCozinha.PRONTO) {
            throw new IllegalStateException("Somente pedidos prontos podem ser retirados para entrega.");
        }
        cozinha.removerPedido(pedido);
        statusPorPedido.remove(pedido);
        itensPorPedido.remove(pedido);
    }

    
    //Status do pedido (comida)
    public StatusPedidoCozinha consultarStatus(Funcionario funcionario, PedidoCozinha pedido) {
        validarNivelMinimo(funcionario, 1, "consultar pedidos da cozinha");
        return exigirPedidoNaFila(pedido);
    }

    
    //Lista todos os pedidos redirecionados para a cozinha
    public List<ItemSolicitado> listarItensDoPedido(Funcionario funcionario, PedidoCozinha pedido) {
        validarNivelMinimo(funcionario, 1, "visualizar itens do pedido da cozinha");
        exigirPedidoNaFila(pedido);
        return Collections.unmodifiableList(itensPorPedido.get(pedido));
    }

    
    //Lista todos os pedidos por status que foram redirecionados para a cozinha
    public List<PedidoCozinha> listarPorStatus(Funcionario funcionario, StatusPedidoCozinha status) {
        validarNivelMinimo(funcionario, 1, "listar pedidos da cozinha");
        if (status == null) {
            throw new IllegalArgumentException("O status para consulta não pode ser nulo.");
        }
        List<PedidoCozinha> filtrados = new ArrayList<>();
        for (Map.Entry<PedidoCozinha, StatusPedidoCozinha> entrada : statusPorPedido.entrySet()) {
            if (entrada.getValue() == status) {
                filtrados.add(entrada.getKey());
            }
        }
        return filtrados;
    }

    
    //Lista todos os pedidos que ainda estão na fila
    public List<PedidoCozinha> listarTodosNaFila(Funcionario funcionario) {
        validarNivelMinimo(funcionario, 1, "listar fila da cozinha");
        return new ArrayList<>(statusPorPedido.keySet());
    }

    
    //Válida os parâmetros básicos do pedido (comida) e verifica se ele está na fila
    private StatusPedidoCozinha exigirPedidoNaFila(PedidoCozinha pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException("O pedido da cozinha não pode ser nulo.");
        }
        StatusPedidoCozinha status = statusPorPedido.get(pedido);
        if (status == null) {
            throw new IllegalArgumentException("O pedido informado não está ativo na fila da cozinha.");
        }
        return status;
    }
}
