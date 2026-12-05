package com.ufg.atlas.services;

import com.ufg.atlas.dao.ItemSolicitadoDao;
import com.ufg.atlas.modelos.Alimento;
import com.ufg.atlas.modelos.Comanda;
import com.ufg.atlas.modelos.Produto;
import com.ufg.atlas.modelos.Funcionario;
import com.ufg.atlas.modelos.ItemSolicitado;
import com.ufg.atlas.modelos.NivelAcesso;
import com.ufg.atlas.modelos.PedidoCozinha;
import com.ufg.atlas.modelos.StatusComanda;
import com.ufg.atlas.modelos.StatusPedidoCozinha;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class ItemSolicitadoService {

    private final ItemSolicitadoDao itemSolicitadoDao;
    private final ComandaService comandaService;
    private final CozinhaService cozinhaService;
    private final Map<ItemSolicitado, Produto> produtoPorItem;
    private final Map<ItemSolicitado, Integer> quantidadePorItem;
    private final Map<Comanda, List<ItemSolicitado>> itensPorComanda;
    private final Map<ItemSolicitado, PedidoCozinha> pedidoCozinhaPorItem;

    //Inicializa o serviço de solicitação de itens
    public ItemSolicitadoService(ItemSolicitadoDao itemSolicitadoDao) {
        this(itemSolicitadoDao, null, new CozinhaService());
    }
    
    
    //Retorna instância de CozinhaService a este service
    public CozinhaService obterCozinhaService() {
        return cozinhaService;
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
    public String consultarSituacaoPreparoItem(Funcionario funcionario, ItemSolicitado item) {
        validarNivelMinimo(funcionario, 1, "consultar situação de preparo do item");
        PedidoCozinha pedido = pedidoCozinhaPorItem.get(item);
        if (pedido == null) {
            return "NÃO ENVIADO À COZINHA";
        }
        try {
            StatusPedidoCozinha status = cozinhaService.consultarStatus(funcionario, pedido);
            return status.name();
        } catch (IllegalArgumentException jaRetirado) {
            return "ENTREGUE";
        }
    }

    
    //Inicializa o serviço de lançamento de bebidas com todos os parâmetros
    public ItemSolicitadoService(ItemSolicitadoDao itemSolicitadoDao,
                                 ComandaService comandaService,
                                 CozinhaService cozinhaService) {
        if (itemSolicitadoDao == null) {
            throw new IllegalArgumentException("ItemSolicitadoDao não pode ser nulo.");
        }
        if (cozinhaService == null) {
            throw new IllegalArgumentException("CozinhaService não pode ser nulo.");
        }
        this.itemSolicitadoDao = itemSolicitadoDao;
        this.comandaService = comandaService;
        this.cozinhaService = cozinhaService;
        this.produtoPorItem = new LinkedHashMap<>();
        this.quantidadePorItem = new LinkedHashMap<>();
        this.itensPorComanda = new LinkedHashMap<>();
        this.pedidoCozinhaPorItem = new LinkedHashMap<>();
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
    private void validarParametrosProduto(Produto produto, int quantidade) {
        if (produto == null) {
            throw new IllegalArgumentException("O produto solicitado não pode ser nulo.");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade solicitada deve ser maior que zero.");
        }
    }
    
    
    //Obter item do pedido
    public Produto obterProdutoDoItem(Funcionario funcionario, ItemSolicitado item) {
        validarNivelMinimo(funcionario, 1, "consultar produto do item");
        return produtoPorItem.get(item);
    }
    
    
    //Obter quantidade dos pedidos (bebidas) já lançadas do item
    public int obterQuantidadeDoItem(Funcionario funcionario, ItemSolicitado item) {
        validarNivelMinimo(funcionario, 1, "consultar quantidade do item");
        Integer qtd = quantidadePorItem.get(item);
        return qtd != null ? qtd : 0;
    }
    
    
    //Lança um pedido (bebida) em uma comanda aberta
    public ItemSolicitado registrarItem(Funcionario operador, Comanda comanda, Produto produto, int quantidade)
            throws SQLException {
        validarNivelMinimo(operador, 2, "registrar item na comanda");
        validarComandaAberta(comanda);
        validarParametrosProduto(produto, quantidade);

        ItemSolicitado item = adicionarNaComandaEPersistir(operador, comanda, produto, quantidade);

        List<ItemSolicitado> remessaUnica = new ArrayList<>();
        remessaUnica.add(item);
        PedidoCozinha pedidoCozinha = cozinhaService.enviarPedidoParaCozinha(operador, comanda, remessaUnica);

        registrarMetadados(comanda, item, produto, quantidade, pedidoCozinha);
        return item;
    }

    
    //Registra múltiplas bebidas em lotes em uma comanda aberta
    //é possível escolher a quantidade de cada produto (bebida)
    public List<ItemSolicitado> registrarLote(Funcionario operador, Comanda comanda,
                                                    List<Produto> produtos, List<Integer> quantidades)
            throws SQLException {
        validarNivelMinimo(operador, 2, "registrar lote na comanda");
        validarComandaAberta(comanda);
        if (produtos == null || quantidades == null || produtos.isEmpty()) {
            throw new IllegalArgumentException("Informe ao menos um produto e sua respectiva quantidade.");
        }
        if (produtos.size() != quantidades.size()) {
            throw new IllegalArgumentException("As listas de produtos e a de quantidades devem possuir o mesmo tamanho.");
        }

        for (int i = 0; i < produtos.size(); i++) {
            Integer qtd = quantidades.get(i);
            if (qtd == null) {
                throw new IllegalArgumentException("A quantidade do produto não pode ser nula.");
            }
            validarParametrosProduto(produtos.get(i), qtd);
        }

        List<ItemSolicitado> criados = new ArrayList<>();
        for (int i = 0; i < produtos.size(); i++) {
            Produto produto = produtos.get(i);
            int qtd = quantidades.get(i);
            ItemSolicitado item = adicionarNaComandaEPersistir(operador, comanda, produto, qtd);
            criados.add(item);
        }

        PedidoCozinha pedidoCozinha = cozinhaService.enviarPedidoParaCozinha(operador, comanda, criados);
        for (int i = 0; i < criados.size(); i++) {
            registrarMetadados(comanda, criados.get(i), produtos.get(i), quantidades.get(i), pedidoCozinha);
        }

        return Collections.unmodifiableList(criados);
    }

    
    //Cria e salva no banco de dados e ennvia o pedido à fila da cozinha
    public ItemSolicitado criarESalvarItem(Funcionario operador, Produto produto, int quantidade)
            throws SQLException {
        validarNivelMinimo(operador, 2, "criar e salvar item de produtos");
        validarParametrosProduto(produto, quantidade);

        ItemSolicitado item = new ItemSolicitado(produto, quantidade);
        itemSolicitadoDao.create(item);
        produtoPorItem.put(item, produto);
        quantidadePorItem.put(item, quantidade);
        return item;
    }

    
    //Salva no banco de dados uma insância prévia do produto
    public void salvar(Funcionario operador, ItemSolicitado item, Produto produto, int quantidade)
            throws SQLException {
        validarNivelMinimo(operador, 2, "salvar item solicitado");
        if (item == null) {
            throw new IllegalArgumentException("O item solicitado não pode ser nulo.");
        }
        validarParametrosProduto(produto, quantidade);
        if (item.calcularTotal() < 0) {
            throw new IllegalArgumentException("O total do item solicitado não pode ser negativo.");
        }

        itemSolicitadoDao.create(item);
        produtoPorItem.put(item, produto);
        quantidadePorItem.put(item, quantidade);
    }

    
    //Atualiza o estado do pedido no banco de dados
    public void atualizar(Funcionario operador, ItemSolicitado item) throws SQLException {
        validarNivelMinimo(operador, 2, "atualizar item solicitado");
        if (item == null) {
            throw new IllegalArgumentException("O item solicitado não pode ser nulo.");
        }
        itemSolicitadoDao.update(item);
    }

    
    //Exclui produto do banco de dados
    //Apenas gerentes (nível 3+) ou superiores podem realizar essa operação
    public void excluir(Funcionario operador, int id) throws SQLException {
        validarNivelMinimo(operador, 3, "excluir item solicitado");
        if (id <= 0) {
            throw new IllegalArgumentException("O ID para exclusão deve ser maior que zero.");
        }
        itemSolicitadoDao.delete(id);
    }

    
    //Calcula a soma parcial do pedido de bebidas lançado ou a ser lançado no sistema 
    public double calcularSomaItens(Funcionario funcionario, List<ItemSolicitado> itens) {
        validarNivelMinimo(funcionario, 1, "calcular subtotal de itens");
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
    public List<ItemSolicitado> listarTodosItensRegistrados(Funcionario funcionario) {
        validarNivelMinimo(funcionario, 1, "listar itens registrados");
        return new ArrayList<>(produtoPorItem.keySet());
    }

    
    //Lista todos os produtos (bebidas) no banco de dados 
    public List<ItemSolicitado> listarTodosBanco(Funcionario funcionario) throws SQLException {
        validarNivelMinimo(funcionario, 1, "consultar itens solicitados no banco");
        return itemSolicitadoDao.listAll();
    }

    
    //Lista todos os produtos (bebidas) pedidos por comanda
    public List<ItemSolicitado> listarPorComanda(Funcionario funcionario, Comanda comanda) {
        validarNivelMinimo(funcionario, 1, "listar itens da comanda");
        if (comanda == null) {
            throw new IllegalArgumentException("A comanda não pode ser nula.");
        }
        List<ItemSolicitado> itens = itensPorComanda.get(comanda);
        if (itens == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(itens);
    }

    
    //Obtêm o objeto pedido bar no qual o objeto está vinculado
    public PedidoCozinha obterPedidoCozinhaDoItem(Funcionario funcionario, ItemSolicitado item) {
        validarNivelMinimo(funcionario, 1, "consultar pedido de cozinha do item");
        return pedidoCozinhaPorItem.get(item);
    }

    
    //Adiciona produto (bebida) na comanda
    private ItemSolicitado adicionarNaComandaEPersistir(Funcionario operador, Comanda comanda,
                                                        Produto produto, int quantidade) throws SQLException {
        if (comandaService != null) {
            return comandaService.adicionarItem(operador, comanda, produto, quantidade);
        }
        ItemSolicitado item = new ItemSolicitado(produto, quantidade);
        comanda.adicionarItem(item);
        itemSolicitadoDao.create(item);
        return item;
    }

    
    //Registra os parâmetros do pedido de bebidas internamente
    private void registrarMetadados(Comanda comanda, ItemSolicitado item, Produto produto,
                                    int quantidade, PedidoCozinha pedidoCozinha) {
        produtoPorItem.put(item, produto);
        quantidadePorItem.put(item, quantidade);
        pedidoCozinhaPorItem.put(item, pedidoCozinha);

        List<ItemSolicitado> listaComanda = itensPorComanda.get(comanda);
        if (listaComanda == null) {
            listaComanda = new ArrayList<>();
            itensPorComanda.put(comanda, listaComanda);
        }
        listaComanda.add(item);
    }
}
