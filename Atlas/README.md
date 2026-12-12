# Pasta Atlas

Esta pasta contém o código da aplicação ATLAS, um projeto Maven em Java 21 com JavaFX, SQLite e ORMLite.

A apresentação do projeto, a equipe, as funcionalidades, os diagramas e os relatórios estão no [README principal](../README.md).

## Como executar

Requisitos: JDK 21 e Maven.

Dentro desta pasta, execute:

```bash
mvn javafx:run
```

As contas de acesso estão em [IMPORTANTE.md](../IMPORTANTE.md).

## Organização

O código segue o padrão MVC, com as camadas de Services e DAO:

```text
Tela (views) → controllers → services → dao → banco (database)
```

```text
Atlas/
├── pom.xml          Dependências e configuração do Maven
├── database/        Banco SQLite (atlas.db)
└── src/main/
    ├── java/com/ufg/atlas/
    │   ├── Main.java       Inicia o banco, os dados de demonstração e a tela de login
    │   ├── controllers/    Ligação entre as telas e o restante do sistema
    │   ├── services/       Regras de negócio e controle de acesso
    │   ├── dao/            Leitura e gravação no banco
    │   ├── database/       Conexão com o SQLite
    │   └── modelos/        Entidades e enumerações
    └── resources/com/ufg/atlas/
        ├── views/          Telas em FXML
        └── imagens/        Logos das telas
```

## Conteúdo de cada pasta

### `controllers/`
- **Login:** `LoginGarcomController`
- **Garçom:** `GarcomController`, `MesaController`, `CardapioController`
- **Celular do garçom:** `GarcomMobileController`, `MesaMobileController`, `CardapioGarcomController`, `TecladoVirtualController`
- **Gerente:** `IntermediariaGerenteController`, `GerenteController`, `DescontoController`, `CadastroProdutoController`, `QuadroFuncionariosController`, `CadastroFuncionarioController`
- **Cozinha:** `CozinhaController`
- **Cards e ícones das listas:** `CardCozinhaBarController`, `IconeMesaController`, `CardMesaMobileController`, `CardPedidoMobileController`, `CardItemCardapioController`

### `services/`
- `AutenticacaoService`: login, logout e senhas com hash
- `MesaService`: mesas
- `ComandaService`: comandas, itens, desconto, total e fechamento
- `CardapioService`: produtos do cardápio
- `PedidoService`: pedidos da cozinha
- `FuncionarioService`: quadro de funcionários
- `ImpressoraService`: impressão térmica (opcional)

### `dao/`
- Um DAO por tabela: `MesaDao`, `FuncionarioDao`, `AlimentoDao`, `BebidaDao`, `ComandaDao` e `ItemSolicitadoDao`
- `GarcomDao` e `GerenteDao`: usados apenas em `Testes.java`

### `database/`
- `ConexaoBanco`: conexão com o SQLite e inclusão de colunas novas em bancos antigos

### `modelos/`
- **Entidades:** `Funcionario` (e as subclasses `Garcom` e `Gerente`), `Mesa`, `Comanda`, `ItemSolicitado`, `Produto` (e as subclasses `Alimento` e `Bebida`), `Cardapio` e `PedidoCozinha`
- **Enumerações:** `NivelAcesso`, `StatusMesa`, `StatusComanda`, `StatusPedidoCozinha`, `LocalizacaoMesa`, `CategoriaAlimento` e `CategoriaBebida`
- `Cozinha`, `Restaurante` e `Pagamento`: modelagem inicial, não usadas pela aplicação

### `views/`
- **Login:** `Interface_Login`
- **Garçom:** `Interface_Principal`, `Interface_Mesas_Gerente` (detalhes da mesa, compartilhada com o gerente) e `Interface_Cardapio_Gerente` (cardápio, compartilhado com o gerente)
- **Celular:** `Interface_Mobile_Garcom`, `Interface_Mobile_Mesas`, `Interface_Cardapio_Garcom`, `Teclado_Virtual` e os cards `Interface_Card_Mobile_*`
- **Gerente:** `Interface_Intermediaria_Gerente`, `Interface_Principal_Gerente`, os ícones `Icone_Mesas_*`, `Interface_Desconto_Gerente`, `Interface_Cadastro_Produtos`, `Card_Itens_Cardapio_Gerente`, `Interface_QuadroF` e `Interface_Cadastro_Funcionario`
- **Cozinha:** `Interface_Inicial_Cozinha` e os cards `Interface_Card_CB_*`

### Outros arquivos
- `Testes.java`: testes manuais pelo console
- `Principal.java`: classe de teste da versão inicial

## Banco de dados

O arquivo `database/atlas.db` é criado e atualizado pelo `Main` ao iniciar. Se as tabelas não existirem, ele as cria, junto com as contas de demonstração, 10 mesas e o cardápio inicial. Bancos antigos recebem as colunas novas sem perder os dados.
