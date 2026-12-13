# Pasta Atlas

Guia da pasta da aplicação: como executar, o papel de cada pasta, como o código Java e os recursos se ligam e como lidar com o banco. A apresentação do projeto, a arquitetura, as tecnologias, os diagramas e a lista de arquivos com a função de cada um estão no [README principal](../README.md).

## Execução

### Pelo terminal

Dentro desta pasta:

```bash
mvn javafx:run
```

O JavaFX e as demais bibliotecas são baixados pelo Maven na primeira execução. Só o JDK 21 e o Maven precisam estar instalados.

### Pelo IntelliJ IDEA

1. Abrir a pasta `Atlas` como projeto, e não a pasta `grupo8` inteira.
2. No painel *Maven*, abrir *Plugins* → *javafx* e dar dois cliques em *javafx:run*.

Executar o `Main.java` direto pelo botão *Run* costuma gerar o erro *"JavaFX runtime components are missing"*, porque o projeto não tem `module-info.java`. O `javafx:run` já inclui o JavaFX na execução.

### Diretório de trabalho

O `ConexaoBanco` abre o banco pelo caminho relativo `database/atlas.db`. Por isso, o diretório de trabalho precisa ser a pasta `Atlas`. Iniciado a partir de `grupo8`, o programa procura `grupo8/database/`, que não existe, e não abre. Na IDE, basta abrir `Atlas` como projeto ou definir a *working directory* como `Atlas`.

### Problemas comuns

| Sintoma | Causa | Solução |
|---|---|---|
| *JavaFX runtime components are missing* | `Main` executado sem o plugin do JavaFX | Usar `mvn javafx:run` |
| Erro de conexão com o SQLite ao iniciar | Diretório de trabalho fora da pasta `Atlas` | Executar de dentro de `Atlas` |
| *Location is not set* ao abrir uma tela | Caminho do FXML escrito errado no controller | Conferir o caminho a partir de `/com/ufg/atlas/views/` |
| Nada é impresso | Impressora térmica não conectada | Comportamento esperado: a impressão é opcional |

## Organização das pastas

```text
Atlas/
├── pom.xml          Dependências e configuração do Maven
├── database/        Banco SQLite (atlas.db)
└── src/main/
    ├── java/com/ufg/atlas/
    │   ├── controllers/
    │   ├── services/
    │   ├── dao/
    │   ├── database/
    │   └── modelos/
    └── resources/com/ufg/atlas/
        ├── views/
        └── imagens/
```

As duas pastas de `src/main` formam o mesmo pacote, `com.ufg.atlas`, mas guardam tipos diferentes de arquivo:

| | `src/main/java/com/ufg/atlas` | `src/main/resources/com/ufg/atlas` |
|---|---|---|
| Conteúdo | Classes Java: controllers, services, DAOs, modelos e banco | Telas FXML (`views/`) e logos (`imagens/`) |
| O que o Maven faz | Compila para `.class` | Copia sem alterar |
| Como é usado | Executado | Carregado pelo código durante a execução |

### `src/main/java/com/ufg/atlas`

Na raiz do pacote ficam o `Main`, que prepara o banco e abre o login, e as classes de teste `Testes` e `Principal` (ver [Classes de teste](#classes-de-teste)).

#### `controllers/`

Recebem os eventos das telas, chamam os services e fazem a navegação. Por área do sistema:

- **Login:** `LoginGarcomController` (atende os três perfis e abre a tela de cada um)
- **Garçom:** `GarcomController`, `MesaController`, `CardapioController`
- **Celular do garçom:** `GarcomMobileController`, `MesaMobileController`, `CardapioGarcomController`, `TecladoVirtualController`
- **Gerente:** `IntermediariaGerenteController`, `GerenteController`, `DescontoController`, `CadastroProdutoController`, `QuadroFuncionariosController`, `CadastroFuncionarioController`
- **Cozinha:** `CozinhaController`
- **Cards e ícones das listas:** `CardCozinhaBarController`, `IconeMesaController`, `CardMesaMobileController`, `CardPedidoMobileController`, `CardItemCardapioController`. São carregados uma vez para cada item da lista, a partir do FXML do card.

`MesaController` e `CardapioController` são compartilhados entre garçom e gerente. Na tela da mesa, os botões de desconto e de fechamento só aparecem para o gerente. O cardápio funciona em dois modos: pedido da mesa, quando aberto a partir de uma mesa, ou gerenciamento do catálogo, quando aberto pelo menu do gerente.

#### `services/`

Regras de negócio. Antes de cada operação restrita, o service confere o nível de acesso de quem a pede, então a proteção não depende só de esconder botões na tela.

- **Acesso:** `AutenticacaoService` (login, logout e senhas com hash) e `FuncionarioService` (quadro, cadastro e exclusão de funcionários)
- **Salão:** `MesaService` e `ComandaService` (itens, desconto, total e fechamento)
- **Cardápio e cozinha:** `CardapioService` e `PedidoService`
- **Impressão:** `ImpressoraService`, opcional

#### `dao/`

Leitura e gravação no banco com o ORMLite, um DAO por tabela: `FuncionarioDao`, `MesaDao`, `ComandaDao`, `ItemSolicitadoDao`, `AlimentoDao` e `BebidaDao`. `GarcomDao` e `GerenteDao` só são usados por `Testes.java`.

#### `database/`

`ConexaoBanco`: abre a conexão com o SQLite e acrescenta em bancos antigos as colunas criadas depois.

#### `modelos/`

- **Entidades:** `Funcionario` (subclasses `Garcom` e `Gerente`), `Produto` (subclasses `Alimento` e `Bebida`), `Mesa`, `Comanda`, `ItemSolicitado`, `Cardapio` e `PedidoCozinha`
- **Enumerações de estado e categoria:** `NivelAcesso`, `StatusMesa`, `StatusComanda`, `StatusPedidoCozinha`, `LocalizacaoMesa`, `CategoriaAlimento` e `CategoriaBebida`
- **Modelagem inicial:** `Cozinha`, `Restaurante` e `Pagamento`, não usadas pela aplicação

### `src/main/resources/com/ufg/atlas`

#### `views/`

Telas em FXML. Por área do sistema:

- **Login:** `Interface_Login`
- **Garçom:** `Interface_Principal`, `Interface_Mesas_Gerente` (tela da mesa, compartilhada com o gerente) e `Interface_Cardapio_Gerente` (cardápio, compartilhado com o gerente)
- **Celular:** `Interface_Mobile_Garcom`, `Interface_Mobile_Mesas`, `Interface_Cardapio_Garcom`, `Teclado_Virtual` e os cards `Interface_Card_Mobile_*`
- **Gerente:** `Interface_Intermediaria_Gerente`, `Interface_Principal_Gerente`, os ícones `Icone_Mesas_*`, `Interface_Desconto_Gerente`, `Interface_Cadastro_Produtos`, `Card_Itens_Cardapio_Gerente`, `Interface_QuadroF` e `Interface_Cadastro_Funcionario`
- **Cozinha:** `Interface_Inicial_Cozinha` e os cards `Interface_Card_CB_*`

Os ícones e cards seguem um modelo por localização da mesa (interna, externa e empório): `Icone_Mesas_Internas_Gerente`, `Interface_Card_CB_Interno`, `Interface_Card_Mobile_Mesa_Interna` e equivalentes.

#### `imagens/`

Logos usadas pelas telas e pela impressão (`logo_*.png`).

### Como as duas partes se ligam

- **Tela → controller:** cada FXML de `views/` declara a sua classe no atributo `fx:controller`, por exemplo `fx:controller="com.ufg.atlas.controllers.QuadroFuncionariosController"`. Os componentes com `fx:id` viram campos `@FXML` do controller, e os eventos (`onAction="#metodo"`) chamam métodos `@FXML` com o mesmo nome.
- **Controller → tela:** para abrir uma tela, o controller carrega o FXML pelo caminho absoluto dentro de `resources`, como em `new FXMLLoader(getClass().getResource("/com/ufg/atlas/views/Interface_Login.fxml"))`.
- **Imagens:** as telas referenciam as logos com `@/com/ufg/atlas/imagens/...`, e o `ImpressoraService` carrega a logo das impressões pelo mesmo caminho.

### Adicionar uma tela nova

1. Criar o FXML em `resources/com/ufg/atlas/views/` com `fx:controller` apontando para o controller.
2. Criar o controller em `java/com/ufg/atlas/controllers/`, com um campo `@FXML` para cada `fx:id` (do mesmo tipo do componente) e um método `@FXML` para cada evento da tela.
3. Abrir a tela a partir de outro controller com `FXMLLoader` e o caminho `/com/ufg/atlas/views/NomeDaTela.fxml`.

Um `fx:id` sem campo correspondente, um campo de tipo diferente ou um `#metodo` inexistente fazem a tela falhar ao carregar.

## Classes de teste

`Testes.java` e `Principal.java` têm método `main` próprio e não fazem parte da aplicação. Para rodá-las, executar a classe pela IDE, também com `Atlas` como diretório de trabalho, porque ambas usam o mesmo banco.

## Banco de dados

O `database/atlas.db` já vem no repositório com os dados iniciais e sem comandas:

| Tabela | Conteúdo inicial |
|---|---|
| `funcionarios` | 3 contas de demonstração ([IMPORTANTE.md](../IMPORTANTE.md)) |
| `mesas` | 10 mesas |
| `alimentos` | 78 itens |
| `bebidas` | 50 itens |
| `comandas` | vazia |
| `itens_solicitados_comanda` | vazia |

- **Recomeçar do zero:** apagar `database/atlas.db` e executar de novo. O `Main` recria as tabelas, as contas, as mesas e o cardápio.
- **Bancos antigos:** ao iniciar, o `ConexaoBanco` acrescenta as colunas criadas depois (como `desconto` e `logado`) sem apagar os dados.
- **Commits:** usar o sistema altera o `atlas.db`. Depois de testes, o arquivo não deve entrar em commit, para que o banco do repositório continue limpo. No GitHub Desktop, basta desmarcar o `atlas.db` na lista de alterações antes do commit, ou usar *Discard changes* nele.