package com.ufg.atlas.services;

import com.ufg.atlas.dao.ItemSolicitadoDao;
import com.ufg.atlas.modelos.Bebida;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.ItemSolicitado;
import com.ufg.atlas.modelos.NivelAcesso;
import com.ufg.atlas.modelos.StatusComanda;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ItemSolicitadoBebidaService {

    private final ItemSolicitadoDao itemSolicitadoDao;
    private final ComandaService comandaService;
    private final List<ItemSolicitado> filaBar;
    private final List<ItemSolicitado> bebidasProntas;
    private final Map<ItemSolicitado, Bebida> bebidaPorItem;
    private final Map<ItemSolicitado, Integer> quantidadePorItem;
    private final Map<Comanda, List<ItemSolicitado>> itensPorComanda;

    //Inicializa o serviço de solicitação de bebidas
    public ItemSolicitadoBebidaService(ItemSolicitadoDao itemSolicitadoDao) {
        this(itemSolicitadoDao, null);
    }

    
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
    
    
    //Informa o status do pedido
    public String consultarSituacaoPreparoItem(Funcionario funcionario, ItemSolicitado itemBebida) {
        validarNivelMinimo(funcionario, 1, "consultar situação de preparo da bebida");
        if (itemBebida == null) {
            return "ITEM INVÁLIDO";
        }
        if (bebidasProntas.contains(itemBebida)) {
            return "PRONTA";
        }
        if (filaBar.contains(itemBebida)) {
            return "AGUARDANDO NO BAR";
        }
        return "REGISTRADA";
    }
    
    
    //Inicializa o serviço de lançamento de bebidas com todos os parâmetros
    public ItemSolicitadoBebidaService(ItemSolicitadoDao itemSolicitadoDao, ComandaService comandaService) {
        if (itemSolicitadoDao == null) {
            throw new IllegalArgumentException("ItemSolicitadoDao não pode ser nulo.");
        }
        this.itemSolicitadoDao = itemSolicitadoDao;
        this.comandaService = comandaService;
        this.filaBar = new ArrayList<>();
        this.bebidasProntas = new ArrayList<>();
        this.bebidaPorItem = new LinkedHashMap<>();
        this.quantidadePorItem = new LinkedHashMap<>();
        this.itensPorComanda = new LinkedHashMap<>();
    }

    
    //Confere se a comanda em questão está aberta
    private void validarComandaAberta(Comanda comanda) {
        if (comanda == null) {
            throw new IllegalArgumentException("A comanda não pode ser nula.");
        }
        if (comanda.obterStatus() != StatusComanda.ABERTA) {
            throw new IllegalStateException("A comanda #" + comanda.obterId() + " não está aberta para novos itens.");
        }
    }

    
    //Valida se os parâmetros basicos do pedido de alguma bebida são válidos
    private void validarParametrosBebida(Bebida bebida, int quantidade) {
        if (bebida == null) {
            throw new IllegalArgumentException("A bebida solicitada não pode ser nula.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade de bebida solicitada deve ser maior que zero.");
        }
    }
    
    
    //Obter bebida do pedido
    public Bebida obterBebidaDoItem(Funcionario funcionario, ItemSolicitado item) {
        validarNivelMinimo(funcionario, 1, "consultar bebida do item");
        return bebidaPorItem.get(item);
    }

    
    //Obter quantidade dos pedidos (bebidas) já lançadas por item
    public int obterQuantidadeDoItem(Funcionario funcionario, ItemSolicitado item) {
        validarNivelMinimo(funcionario, 1, "consultar quantidade do item de bebida");
        Integer qtd = quantidadePorItem.get(item);
        return qtd != null ? qtd : 0;
    }
    
    
    //Lança um pedido (bebida) em uma comanda aberta
    public ItemSolicitado registrarItemBebida(Funcionario operador, Comanda comanda, Bebida bebida, int quantidade)
            throws SQLException {
        validarNivelMinimo(operador, 2, "registrar item de bebida na comanda");
        validarComandaAberta(comanda);
        validarParametrosBebida(bebida, quantidade);

        ItemSolicitado item = adicionarNaComandaEPersistir(operador, comanda, bebida, quantidade);
        filaBar.add(item);
        registrarMetadados(comanda, item, bebida, quantidade);
        return item;
    }

    
    //Registra múltiplas bebidas em lotes em uma comanda aberta
    //é possível escolher a quantidade de cada produto (bebida)
    public List<ItemSolicitado> registrarLoteBebida(Funcionario operador, Comanda comanda,
                                                    List<Bebida> bebidas, List<Integer> quantidades)
            throws SQLException {
        validarNivelMinimo(operador, 2, "registrar lote de bebidas na comanda");
        validarComandaAberta(comanda);
        if (bebidas == null || quantidades == null || bebidas.isEmpty()) {
            throw new IllegalArgumentException("Informe ao menos uma bebida e sua respectiva quantidade.");
        }
        if (bebidas.size() != quantidades.size()) {
            throw new IllegalArgumentException("As listas de bebidas e de quantidades devem possuir o mesmo tamanho.");
        }

        for (int i = 0; i < bebidas.size(); i++) {
            Integer qtd = quantidades.get(i);
            if (qtd == null) {
                throw new IllegalArgumentException("A quantidade da bebida não pode ser nula.");
            }
            validarParametrosBebida(bebidas.get(i), qtd);
        }

        List<ItemSolicitado> criados = new ArrayList<>();
        for (int i = 0; i < bebidas.size(); i++) {
            Bebida bebida = bebidas.get(i);
            int qtd = quantidades.get(i);
            ItemSolicitado item = adicionarNaComandaEPersistir(operador, comanda, bebida, qtd);
            filaBar.add(item);
            registrarMetadados(comanda, item, bebida, qtd);
            criados.add(item);
        }

        return Collections.unmodifiableList(criados);
    }

    
    //Cria e salva no banco de dados e ennvia o pedido à fila do bar
    public ItemSolicitado criarESalvarItemBebida(Funcionario operador, Bebida bebida, int quantidade)
            throws SQLException {
        validarNivelMinimo(operador, 2, "criar e salvar item de bebida");
        validarParametrosBebida(bebida, quantidade);

        ItemSolicitado item = new ItemSolicitado(bebida, quantidade);
        itemSolicitadoDao.create(item);
        filaBar.add(item);
        bebidaPorItem.put(item, bebida);
        quantidadePorItem.put(item, quantidade);
        return item;
    }

    
    //Salva no banco de dados uma insância prévia do produto (bebida)
    public void salvar(Funcionario operador, ItemSolicitado item, Bebida bebida, int quantidade)
            throws SQLException {
        validarNivelMinimo(operador, 2, "salvar item solicitado de bebida");
        if (item == null) {
            throw new IllegalArgumentException("O item solicitado de bebida não pode ser nulo.");
        }
        validarParametrosBebida(bebida, quantidade);
        if (item.calcularTotal() < 0) {
            throw new IllegalArgumentException("O total do item solicitado não pode ser negativo.");
        }

        itemSolicitadoDao.create(item);
        filaBar.add(item);
        bebidaPorItem.put(item, bebida);
        quantidadePorItem.put(item, quantidade);
    }

    
    //Atualiza o estado do pedido no banco de dados
    public void atualizar(Funcionario operador, ItemSolicitado item) throws SQLException {
        validarNivelMinimo(operador, 2, "atualizar item solicitado de bebida");
        if (item == null) {
            throw new IllegalArgumentException("O item solicitado de bebida não pode ser nulo.");
        }
        itemSolicitadoDao.atualizar(item);
    }

    
    //Exclui produto do banco de dados
    //Apenas gerentes (nível 3+) ou superiores podem realizar essa operação
    public void excluir(Funcionario operador, int id) throws SQLException {
        validarNivelMinimo(operador, 3, "excluir item solicitado de bebida");
        if (id <= 0) {
            throw new IllegalArgumentException("O ID para exclusão deve ser maior que zero.");
        }
        itemSolicitadoDao.excluir(id);
    }

    
    //Lista os pedidos ainda em preparação
    public List<ItemSolicitado> listarPedidosPendentesBar(Funcionario funcionario) {
        validarNivelMinimo(funcionario, 1, "visualizar fila pendente do Bar");
        return Collections.unmodifiableList(filaBar);
    }

    
    //Confirma a conclusão do pedido (bebida) e o coloca na lista de pedidos concluidos
    public void confirmarBebidaProntaBar(Funcionario funcionario, ItemSolicitado itemBebida) {
        validarNivelMinimo(funcionario, 1, "confirmar preparo de bebida no Bar");
        if (itemBebida == null || !filaBar.remove(itemBebida)) {
            throw new IllegalArgumentException("O item de bebida informado não está pendente no Bar.");
        }
        bebidasProntas.add(itemBebida);
    }

    
    //Verifica se o pedido está pronto no bar
    public boolean estaProntaNoBar(Funcionario funcionario, ItemSolicitado itemBebida) {
        validarNivelMinimo(funcionario, 1, "consultar status da bebida no Bar");
        return itemBebida != null && bebidasProntas.contains(itemBebida);
    }

    
    //Calcula a soma parcial do pedido de bebidas lançado ou a ser lançado no sistema 
    public double calcularSomaItens(Funcionario funcionario, List<ItemSolicitado> itens) {
        validarNivelMinimo(funcionario, 1, "calcular subtotal de itens de bebida");
        if (itens == null) {
            return 0.0;
        }
        double soma = 0.0;
        for (ItemSolicitado item : itens) {
            if (item != null) {
                soma += item.calcularTotal();
            }
        }
        return soma;
    }

    
    //Lista todas as bebidas lançadas no sistema
    public List<ItemSolicitado> listarTodasBebidasRegistradas(Funcionario funcionario) {
        validarNivelMinimo(funcionario, 1, "listar itens de bebida registrados");
        return new ArrayList<>(bebidaPorItem.keySet());
    }

    
    //Lista todos os produtos (bebidas) no banco de dados 
    public List<ItemSolicitado> listarTodosBanco(Funcionario funcionario) throws SQLException {
        validarNivelMinimo(funcionario, 1, "consultar itens solicitados no banco");
        return itemSolicitadoDao.listarTodos();
    }

    
    //Lista todos os produtos (bebidas) pedidos por comanda
    public List<ItemSolicitado> listarPorComanda(Funcionario funcionario, Comanda comanda) {
        validarNivelMinimo(funcionario, 1, "listar bebidas da comanda");
        if (comanda == null) {
            throw new IllegalArgumentException("A comanda não pode ser nula.");
        }
        List<ItemSolicitado> itens = itensPorComanda.get(comanda);
        if (itens == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(itens);
    }


    //Adiciona produto (bebida) na comanda
    private ItemSolicitado adicionarNaComandaEPersistir(Funcionario operador, Comanda comanda,
                                                        Bebida bebida, int quantidade) throws SQLException {
        if (comandaService != null) {
            return comandaService.adicionarItem(operador, comanda, bebida, quantidade);
        }
        ItemSolicitado item = new ItemSolicitado(bebida, quantidade);
        comanda.adicionarItem(item);
        itemSolicitadoDao.create(item);
        return item;
    }

    
    //Registra os parâmetros do pedido de bebidas internamente
    private void registrarMetadados(Comanda comanda, ItemSolicitado item, Bebida bebida, int quantidade) {
        bebidaPorItem.put(item, bebida);
        quantidadePorItem.put(item, quantidade);

        List<ItemSolicitado> listaComanda = itensPorComanda.get(comanda);
        if (listaComanda == null) {
            listaComanda = new ArrayList<>();
            itensPorComanda.put(comanda, listaComanda);
        }
        listaComanda.add(item);
    }
}
