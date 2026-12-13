<p align="center"><img src="docs/Relat%C3%B3rios/Imagens/atlas-banner-readme.png" alt="ATLAS" width="100%"></p>


## Participantes:

[Rafael Bernardo de Oliveira](docs/Relat%C3%B3rios/Relatorio%20Final%20Individual%20-%20Rafael%20Bernardo%20de%20Oliveira.md) - líder, backend, DAO

[Gabriel Gonçalves de Oliveira](docs/Relat%C3%B3rios/Relatorio%20Final%20Individual%20-%20Gabriel%20Gonsalves.md) - backend, services

[João Gabriel Borges Uchoa](docs/Relat%C3%B3rios/Relat%C3%B3rio%20individual%20-%20Joao%20Gabriel%20Uchoa.md) - backend, services

[Lucas Póvoa Santiago](docs/Relat%C3%B3rios/Relat%C3%B3rio_Final_Individual_Lucas.md) - frontend/QA

[Pither Mikael Gonçalves Duarte](docs/Relat%C3%B3rios/Relat%C3%B3rio%20individual%20-%20Pither%20Duarte.md) - integração, controllers

## Sumário

- [Introdução](#introdução)
- [Plano](#plano)
- [Divisão de Tarefas](#divisão-de-tarefas)
- [Tecnologias](#tecnologias)
- [Como executar](#como-executar)
- [Arquitetura](#arquitetura)
- [Perfis e níveis de acesso](#perfis-e-níveis-de-acesso)
- [Funcionamento do sistema](#funcionamento-do-sistema)
- [Diagramas](#diagramas)
- [Sequência de diretórios e pastas](#sequência-de-diretórios-e-pastas)
- [Documentação relacionada](#documentação-relacionada)

## Introdução:

O ATLAS é um sistema de gerenciamento de pedidos para restaurantes. Em uma única aplicação, ele simula o funcionamento de um restaurante: o atendimento dos garçons no salão, a gestão feita pelo gerente e o preparo dos pedidos na cozinha e no bar.

A ideia nasceu da experiência do Gabriel, que trabalha como garçom aos fins de semana. No dia a dia, ele percebeu que o aplicativo usado no estabelecimento poderia ser melhor, tanto na aparência quanto nas funcionalidades, e sugeriu esse tema ao grupo. A proposta foi bem recebida, e decidimos transformá-la no nosso projeto.

No começo, imaginamos algo bem mais ambicioso: aplicativos separados para celular, desktop e web, comunicação por um servidor MQTT, impressora térmica e várias APIs. Depois de conversar com o professor Akira, que recomendou fortemente simplificar o escopo, optamos por um sistema monolítico que simula essas interfaces de forma local, na mesma máquina. Da ideia original, mantivemos a impressão em impressora térmica.

Esse caminho nos levou a aprender muito além do conteúdo do semestre. Um exemplo foi a decisão de ampliar o padrão MVC com as camadas de Services, responsável pelas regras de negócio, e de DAO (Data Access Object), responsável pelo acesso ao banco de dados.

## Plano:

No início do projeto ficamos bem confusos, pois nunca tínhamos trabalhado com um projeto, ainda que prototípico, desse escopo e tamanho. Por isso, o primeiro passo foi organizar o trabalho: dividir as tarefas de forma que cada integrante pudesse aprender na área que mais lhe interessava, sem deixar nenhuma parte do sistema sem responsável.

**Etapas**

O desenvolvimento foi dividido em duas entregas:

- **Etapa 1 (até 05/12):** modelagem das classes, estrutura do banco de dados, primeiras regras de negócio e primeiras telas, com o objetivo de chegar a boa parte do sistema já funcionando.
- **Etapa 2 (até 12/12):** integração das telas com o restante do sistema, funcionalidades finais (gerência, cozinha, celular do garçom e impressão), correções, testes e documentação.

**Ordem de construção**

Seguimos a ordem das camadas, de baixo para cima: primeiro os modelos, depois o banco e os DAOs, em seguida os services com as regras de negócio e, por fim, as telas e os controllers que ligam tudo. Assim, quem fazia as telas já encontrava as regras prontas para usar.

**Fluxo de trabalho**

Cada integrante trabalhou em uma branch própria no GitHub. As partes prontas eram reunidas por pull requests na branch principal, e uma pessoa ficou responsável pela integração entre as partes, para que o código de todos continuasse funcionando junto.

**Mudanças de rumo**

O plano mudou duas vezes. A primeira foi a simplificação do escopo, descrita na introdução. A segunda veio na reta final da Etapa 1: o código, que começou como um projeto Java simples, foi reorganizado em um projeto Maven, com JavaFX para as telas e SQLite para o banco de dados.

## Divisão de Tarefas:

Aqui temos um resumo básico do que cada um ficou
responsável, os detalhes podem ser encontrados nos
relatórios individuais.

[Gabriel Gonçalves](docs/Relat%C3%B3rios/Relatorio%20Final%20Individual%20-%20Gabriel%20Gonsalves.md): criação dos services, alguns DAOs e
ajuda na modelagem.

[João Gabriel Uchoa](docs/Relat%C3%B3rios/Relat%C3%B3rio%20individual%20-%20Joao%20Gabriel%20Uchoa.md): criação de services,
interfaces de front end.

[Lucas Póvoa](docs/Relat%C3%B3rios/Relat%C3%B3rio_Final_Individual_Lucas.md): criação da grande maioria das interfaces

[Pither Duarte](docs/Relat%C3%B3rios/Relat%C3%B3rio%20individual%20-%20Pither%20Duarte.md): criação dos controllers e integração entre
as partes.

[Rafael Bernardo de Oliveira](docs/Relat%C3%B3rios/Relatorio%20Final%20Individual%20-%20Rafael%20Bernardo%20de%20Oliveira.md): atribuição de tarefas, criação
da modelagem (models), criação dos services e DAOs,
revisão de código e líder.

## Tecnologias

| Tecnologia | Uso no projeto |
|---|---|
| Java 21 | Linguagem de todo o sistema |
| JavaFX 21 | Interfaces gráficas, escritas em FXML |
| Maven | Dependências, compilação e execução |
| SQLite | Banco de dados local, guardado em um único arquivo |
| ORMLite | Mapeamento das classes para as tabelas e acesso ao banco |
| escpos-coffee | Comunicação com a impressora térmica (ESC/POS) |

## Como executar

Requisitos: JDK 21 e Maven.

Dentro da pasta [`Atlas`](./Atlas/README.md), execute:

```bash
mvn javafx:run
```

Na primeira execução, o sistema cria o banco `Atlas/database/atlas.db` com as contas de demonstração, as mesas e o cardápio inicial.

### Credenciais de demonstração

As credenciais de acesso para os perfis **Garçom**, **Gerente** e **Cozinha** estão disponíveis no arquivo [IMPORTANTE.md](./IMPORTANTE.md). Ele reúne as contas de teste utilizadas para acessar o sistema.

## Arquitetura

O sistema segue o padrão MVC, ampliado com as camadas de **Services** e **DAO** (Data Access Object). Cada camada conversa apenas com a camada vizinha, o que separa a interface, as regras de negócio e o acesso aos dados.

```mermaid
flowchart LR
    V["Views<br/>telas FXML"] --> C["Controllers<br/>eventos e navegação"]
    C --> S["Services<br/>regras de negócio<br/>e controle de acesso"]
    S --> D["DAO<br/>leitura e gravação"]
    D --> B[("SQLite<br/>atlas.db")]
    S --> I["ImpressoraService"] --> P[/Impressora térmica/]
    M["Models<br/>entidades e enumerações"] -.-> C
    M -.-> S
    M -.-> D
```

| Camada | Pacote | Responsabilidade |
|---|---|---|
| Views | `resources/com/ufg/atlas/views` | Telas em FXML |
| Controllers | `com.ufg.atlas.controllers` | Recebem os cliques e digitações, chamam os services, mostram os resultados e fazem a navegação entre telas |
| Services | `com.ufg.atlas.services` | Regras de negócio e verificação do nível de acesso de quem faz cada operação |
| DAO | `com.ufg.atlas.dao` | Criação, leitura, atualização e exclusão de registros em cada tabela |
| Banco | `com.ufg.atlas.database` | Conexão com o SQLite e atualização da estrutura de bancos antigos |
| Models | `com.ufg.atlas.modelos` | Entidades do domínio e enumerações de estados e categorias |

Os diagramas UML detalhados de cada camada estão em [AtlasClassDiagram.md](./AtlasClassDiagram.md).

## Perfis e níveis de acesso

Cada funcionário tem um `NivelAcesso`. Os services verificam esse nível antes de cada operação e recusam o que estiver acima da permissão de quem tentou.

| Nível | Perfil | Permissões |
|---|---|---|
| `NIVEL_0` | Sem acesso | Não entra no sistema |
| `NIVEL_1` | Cozinha | Ver os pedidos e atualizar o status deles |
| `NIVEL_2` | Garçom | Ver as mesas, abrir comandas, lançar pedidos e pedir a pré-conta |
| `NIVEL_3` | Gerente | Tudo o que o garçom faz, mais cadastrar e retirar mesas, gerenciar o cardápio, aplicar desconto, fechar comandas e gerenciar os funcionários |

## Funcionamento do sistema

Esta seção descreve o caminho completo de uso, da inicialização à impressão.

### 1. Inicialização

Ao executar o projeto, a classe `Main`:

1. conecta ao banco `Atlas/database/atlas.db` (o arquivo é criado se não existir);
2. cria as tabelas que ainda não existem: `mesas`, `funcionarios`, `alimentos`, `bebidas`, `comandas` e `itens_solicitados_comanda`;
3. acrescenta, sem apagar dados, as colunas que versões mais novas passaram a usar em bancos já existentes (e-mail, senha, situação de login, localização da mesa, desconto e horários de envio à cozinha);
4. cria as três contas de demonstração (cozinha, garçom e gerente), se ainda não existirem;
5. cria 10 mesas, se não houver nenhuma: 1 a 4 internas, 5 a 8 externas, 9 e 10 no empório;
6. cria o cardápio inicial, se estiver vazio: 78 pratos (pratos, massas, frios, petiscos, pizzas, sanduíches e sobremesas) e 50 bebidas (refrigerantes, águas, sucos, cervejas, drinks e vinhos);
7. abre a tela de login.

### 2. Login e sessão

- O funcionário informa e-mail e senha.
- O `AutenticacaoService` procura o e-mail e compara a senha com o hash guardado no banco. As senhas nunca são guardadas em texto: elas passam pelo algoritmo PBKDF2 com SHA-256, 120.000 iterações e um salt aleatório por senha.
- Com o login aceito, o funcionário é marcado como **logado** e o sistema abre a tela do seu perfil: cozinha, garçom ou menu do gerente.
- A saída é registrada pelo botão de sair ou quando a janela é fechada no X. A situação de cada funcionário aparece no quadro de funcionários do gerente.

### 3. Garçom — tela do salão

- Tabela de mesas com número, localização, estado e garçom responsável pela comanda aberta.
- Contadores de mesas no total, livres, ocupadas e em pré-conta.
- Filtros por estado e por localização e busca pelo número da mesa.
- Atualização automática a cada 10 segundos, mantendo os filtros e a busca aplicados.
- Dois cliques em uma mesa abrem a **tela da mesa**, que mostra:
  - os itens da comanda separados em **cozinha** (pratos) e **bar** (bebidas), com quantidade e subtotal;
  - o total da comanda, já com o desconto, se houver;
  - os botões de cardápio e de pré-conta.
- No **cardápio**, os produtos aparecem em cards de comidas e bebidas. Cada toque adiciona um item à lista do pedido, que mostra a quantidade e o valor parcial. Itens podem ser retirados antes de confirmar.
- Ao **confirmar o pedido**:
  1. se a mesa não tem comanda aberta, o sistema abre uma e marca a mesa como ocupada;
  2. cada item é gravado na comanda;
  3. o pedido é enviado à cozinha;
  4. a comanda da cozinha é impressa, se houver impressora.
- Mesas em pré-conta não aceitam novos pedidos.

### 4. Celular do garçom (simulação)

Pelo botão de celular, a tela do garçom abre uma janela que simula o aplicativo do celular:

- mesas em cards, separadas em interna, externa e empório, com a quantidade de cada grupo;
- busca de mesa com um teclado numérico virtual;
- na mesa: abrir a mesa, ver o pedido atual, fazer um pedido pelo cardápio do celular e pedir a pré-conta.

Quando o garçom sai do sistema, a janela do celular é fechada junto.

### 5. Gerente

O gerente entra em um **menu inicial**, com acesso a mesas, cardápio e quadro de funcionários.

**Mesas**
- As mesas aparecem em ícones, com um modelo para cada localização, mostrando o estado, o garçom responsável e o valor da comanda aberta.
- Contadores do salão, filtros, busca e atualização automática, como na tela do garçom.
- Cadastro de mesa (número e localização) e retirada de mesa. Não é possível retirar uma mesa ocupada.
- Na tela da mesa, além do que o garçom vê, o gerente tem:
  - **desconto**: uma porcentagem de 0 a 100% aplicada sobre o total da comanda;
  - **fechar comanda**: depois da confirmação com o valor total, a comanda é encerrada e a mesa volta a ficar livre.

**Cardápio**
- Cadastro de produto: nome, descrição, preço, tipo (alimento ou bebida), categoria e, para alimentos, quantas pessoas o prato serve.
- Remoção de produto. Não é possível remover um produto que está em uma comanda aberta.

**Quadro de funcionários**
- Tabela com nome, código, cargo e situação (logado ou ausente).
- Busca por nome ou código e filtros por cargo e por situação.
- Contadores de funcionários no total, logados e ausentes.
- Cadastro de funcionário: nome, e-mail válido, senha com pelo menos 8 caracteres e cargo.
- Exclusão de funcionário, com estas regras:
  - o gerente não pode excluir o próprio cadastro;
  - não é possível excluir quem tem comanda aberta;
  - se o funcionário aparece como logado, o sistema avisa e pede uma confirmação a mais.

### 6. Cozinha e bar

- O painel da cozinha consulta o banco a cada 5 segundos e mostra os pedidos enviados de comandas abertas, dos mais recentes para os mais antigos (até 18 por vez).
- Cada pedido vira um card, com cor conforme a localização da mesa (interna, externa ou empório). O card mostra a mesa, a quantidade de itens, a lista de produtos e o status.
- O cozinheiro avança o status pelos botões do card:
  - **Pedido** (amarelo): acabou de chegar;
  - **Em preparo** (azul);
  - **Pronto** (verde).
- Um resumo no topo conta os pedidos na fila, em preparo e prontos.
- Quando a mesa faz um novo pedido, o card volta para o status **Pedido** e mostra os itens novos.
- Quando a comanda é fechada, o card sai do painel.

### 7. Pré-conta e fechamento

1. O garçom (no desktop ou no celular) pede a **pré-conta**. A comanda passa para pagamento pendente, a mesa aparece como "pré-conta" nos contadores e a conta é impressa.
2. A partir daí, a mesa não aceita novos pedidos.
3. O gerente pode aplicar um **desconto**.
4. O gerente **fecha a comanda**. A mesa volta a ficar livre para os próximos clientes.

### 8. Impressão

O `ImpressoraService` imprime em impressoras térmicas com papel de 32 colunas, usando comandos ESC/POS:

| Impressão | Quando acontece | Conteúdo |
|---|---|---|
| Comanda da cozinha | Ao confirmar um pedido | Logo, nome do restaurante, data, hora, número da comanda, mesa, atendente e a lista de itens com quantidades |
| Conta | Ao pedir a pré-conta | Logo, identificação da comanda, itens com valores, subtotal, desconto (se houver), total, gorjeta de 10% e total com gorjeta |

- O rodapé traz a marca "ATLAS INC ™" e a frase "TENHA TUDO SOBRE CONTROLE".
- Os textos são enviados como imagem. Assim, acentos e símbolos saem certos em qualquer impressora, sem depender da tabela de caracteres dela.
- As impressoras são procuradas nos dispositivos `/dev/impressora_cozinha` e `/dev/impressora_contas` (Linux).
- **A impressão é opcional:** se a impressora não estiver conectada, o pedido e a pré-conta são registrados normalmente, e só a impressão é pulada.

## Diagramas:

Os diagramas abaixo são renderizados pelo próprio GitHub. Os diagramas UML completos de cada camada (modelos, banco, DAOs, services e controllers), com atributos e métodos, estão em [AtlasClassDiagram.md](./AtlasClassDiagram.md) e na pasta [Diagramas-UML](./Diagramas-UML).

### Diagrama de classes

```mermaid
classDiagram
direction LR

class Funcionario {
  #int id
  #NivelAcesso nivel
  #String nome
  #String email
  #String senhaHash
  #boolean logado
}
class Garcom
class Gerente
Funcionario <|-- Garcom
Funcionario <|-- Gerente

class Produto {
  -int id
  -String nome
  -String descricao
  -double preco
}
class Alimento {
  -CategoriaAlimento categoria
  -int quantidadePessoasAtendidas
}
class Bebida {
  -CategoriaBebida categoria
}
Produto <|-- Alimento
Produto <|-- Bebida

class Mesa {
  -int numero
  -StatusMesa status
  -LocalizacaoMesa localizacao
}
class Comanda {
  -int id
  -Mesa mesa
  -Funcionario funcionario
  -StatusComanda status
  -StatusPedidoCozinha statusCozinha
  -long enviadaCozinhaEm
  -double desconto
  -ArrayList~ItemSolicitado~ itens
}
class ItemSolicitado {
  -int id
  -Alimento alimento
  -Bebida bebida
  -int idProduto
  -Comanda comanda
  -int quantidade
  -long enviadoCozinhaEm
}
class PedidoCozinha {
  -Comanda comanda
  -ArrayList~ItemSolicitado~ itens
  -StatusPedidoCozinha status
}
class Cardapio {
  -ArrayList~Produto~ produtos
}
class Cozinha {
  -ArrayList~PedidoCozinha~ pedidos
  -StatusPedidoCozinha statusPedidoCozinha
}
class Restaurante {
  -ArrayList~Mesa~ mesas
  -ArrayList~Funcionario~ funcionarios
  -ArrayList~Comanda~ comandas
  -Cardapio cardapio
  -Cozinha cozinha
}
class Pagamento {
  <<ainda vazio>>
}

class NivelAcesso {
  <<enumeration>>
  NIVEL_0
  NIVEL_1
  NIVEL_2
  NIVEL_3
}
class StatusMesa {
  <<enumeration>>
  LIVRE
  OCUPADA
  INDISPONIVEL
}
class LocalizacaoMesa {
  <<enumeration>>
  INTERNA
  EXTERNA
  EMPORIO
}
class StatusComanda {
  <<enumeration>>
  ABERTA
  PAGAMENTO_PENDENTE
  FECHADA
  FINALIZADA
  CANCELADA
}
class StatusPedidoCozinha {
  <<enumeration>>
  PEDIDO
  AGUARDANDO
  EM_PREPARO
  EM_PRODUCAO
  PRONTO
  CANCELADO
}

Comanda "0..*" --> "1" Mesa : mesa
Comanda "0..*" --> "1" Funcionario : responsável
Comanda "1" --> "0..*" ItemSolicitado : itens
ItemSolicitado "0..*" --> "0..1" Alimento : alimento
ItemSolicitado "0..*" --> "0..1" Bebida : bebida
PedidoCozinha "0..*" --> "1" Comanda : origem
PedidoCozinha "1" --> "0..*" ItemSolicitado : itens enviados
Cardapio "1" --> "0..*" Produto : contém
Cozinha "1" --> "0..*" PedidoCozinha : fila
Restaurante --> Cardapio
Restaurante --> Cozinha
Restaurante --> Mesa
Restaurante --> Funcionario
Restaurante --> Comanda
Funcionario --> NivelAcesso
Mesa --> StatusMesa
Mesa --> LocalizacaoMesa
Comanda --> StatusComanda
Comanda --> StatusPedidoCozinha
```

As classes `Cozinha`, `Restaurante` e `Pagamento` vêm da modelagem inicial e não são usadas pela aplicação atual. As categorias de produto (`CategoriaAlimento` e `CategoriaBebida`) aparecem na seção [Estados e categorias](#estados-e-categorias).

### Modelo do banco de dados

```mermaid
erDiagram
    mesas ||--o{ comandas : "recebe"
    funcionarios ||--o{ comandas : "atende"
    comandas ||--o{ itens_solicitados_comanda : "contém"
    alimentos |o--o{ itens_solicitados_comanda : "pedido como"
    bebidas |o--o{ itens_solicitados_comanda : "pedido como"

    mesas {
        int numero PK
        string status
        string localizacao
    }
    funcionarios {
        int id PK
        string nome
        string nivel
        string email
        string senhaHash
        boolean logado
    }
    alimentos {
        int id PK
        string nome
        string descricao
        double preco
        string categoria
        int quantidadePessoasAtendidas
    }
    bebidas {
        int id PK
        string nome
        string descricao
        double preco
        string categoria
    }
    comandas {
        int id PK
        int mesa_id FK
        int funcionario_id FK
        string status
        string statusCozinha
        long enviadaCozinhaEm
        double desconto
    }
    itens_solicitados_comanda {
        int id PK
        int comanda_id FK
        int alimento_id FK
        int bebida_id FK
        int produto_id
        int quantidade
        long enviadoCozinhaEm
    }
```

### Navegação entre as telas

```mermaid
flowchart TD
    Login["Login"] -->|Cozinha| Cozinha["Painel da cozinha"]
    Login -->|Garçom| Garcom["Mesas do garçom"]
    Login -->|Gerente| Menu["Menu do gerente"]

    Garcom --> Mesa["Tela da mesa"]
    Garcom --> Celular["Celular do garçom"]
    Menu --> MesasG["Mesas do gerente"]
    Menu --> CardapioG["Cardápio (gerenciamento)"]
    Menu --> Quadro["Quadro de funcionários"]

    MesasG --> Mesa
    Mesa --> CardapioP["Cardápio (pedido da mesa)"]
    Mesa -->|gerente| Desconto["Janela de desconto"]
    CardapioG --> CadProduto["Janela de cadastro de produto"]
    Quadro --> CadFuncionario["Janela de cadastro de funcionário"]

    Celular --> MesaCel["Mesa no celular"]
    Celular --> Teclado["Teclado virtual"]
    MesaCel --> CardapioCel["Cardápio do celular"]

    Cozinha -->|sair| Login
    Garcom -->|sair| Login
    Menu -->|sair| Login
```

### Diagrama de sequência — inicialização

```mermaid
sequenceDiagram
participant Main
participant CB as ConexaoBanco
participant DB as SQLite
participant AS as AutenticacaoService
participant DAO as DAOs
participant Tela as Tela de login

Main->>CB: conectar()
CB->>DB: abre ou cria atlas.db
Main->>DB: cria as tabelas que não existem
Main->>CB: atualizarTabela...()
CB->>DB: acrescenta colunas novas, sem apagar dados
Main->>AS: cadastrarFuncionario() das contas que faltarem
AS->>DAO: grava cozinha, garçom e gerente
Main->>DAO: cria as 10 mesas, se não houver nenhuma
Main->>DAO: cria o cardápio inicial, se estiver vazio
Main->>Tela: abre Interface_Login.fxml
```

### Diagrama de sequência — login

```mermaid
sequenceDiagram
actor F as Funcionário
participant LC as LoginGarcomController
participant AS as AutenticacaoService
participant FD as FuncionarioDao
participant DB as SQLite

F->>LC: informa e-mail e senha
LC->>AS: autenticar(email, senha)
AS->>FD: acharPeloEmail(email)
FD->>DB: SELECT
DB-->>AS: funcionário com o hash da senha
AS->>AS: compara a senha com o hash (PBKDF2)
alt senha correta
    AS->>FD: atualizar(funcionário logado)
    FD->>DB: UPDATE
    AS-->>LC: funcionário
    LC-->>F: abre a tela do perfil (cozinha, garçom ou gerente)
else senha incorreta
    AS-->>LC: nenhum funcionário
    LC-->>F: "E-mail ou senha inválidos."
end
```

### Diagrama de sequência — garçom registra pedido

```mermaid
sequenceDiagram
actor Garcom as Garçom
participant Tela as Cardápio (FXML)
participant CC as CardapioController
participant CS as ComandaService
participant PS as PedidoService
participant IS as ImpressoraService
participant DAO as ComandaDao / ItemSolicitadoDao
participant DB as SQLite

Garcom->>Tela: escolhe os produtos e confirma
Tela->>CC: confirmarPedido()
CC->>CS: buscarComandaAbertaPorMesa(funcionario, mesa)
CS->>DAO: listar comandas
DAO->>DB: SELECT
alt mesa sem comanda aberta
    CC->>CS: abrirComanda(funcionario, mesa)
    CS->>DAO: cria a comanda e marca a mesa como ocupada
    DAO->>DB: INSERT / UPDATE
end
loop para cada produto escolhido
    CC->>CS: adicionarItem(funcionario, comanda, produto, 1)
    CS->>DAO: cria o ItemSolicitado
    DAO->>DB: INSERT
end
CC->>PS: enviarParaCozinha(idComanda)
PS->>DAO: registra o horário de envio dos itens e da comanda
DAO->>DB: UPDATE
CC->>IS: imprimirPedidoCozinha(comanda, itens)
Note over IS: só imprime se a impressora estiver conectada
CC-->>Tela: volta para a tela da mesa
```

### Diagrama de sequência — cozinha atualiza o pedido

```mermaid
sequenceDiagram
actor Coz as Cozinheiro
participant CZ as CozinhaController
participant Card as CardCozinhaBarController
participant PS as PedidoService
participant DB as SQLite

loop a cada 5 segundos
    CZ->>PS: buscarPedidosRecentes()
    PS->>DB: comandas abertas enviadas à cozinha e seus itens
    DB-->>PS: pedidos
    PS-->>CZ: lista de PedidoCozinha
    CZ->>Card: exibirPedido(pedido), no card da localização da mesa
end
Coz->>Card: "Marcar como sendo preparado" ou "Marcar como pronto"
Card->>PS: definirStatus(idComanda, novo status)
PS->>DB: UPDATE comandas
Card-->>Coz: card muda de cor (azul = em preparo, verde = pronto)
```

### Diagrama de sequência — pré-conta, desconto e fechamento

```mermaid
sequenceDiagram
actor G as Garçom
actor Ger as Gerente
participant MC as MesaController
participant DC as DescontoController
participant CS as ComandaService
participant IS as ImpressoraService
participant DB as SQLite

G->>MC: solicitarPreConta()
MC->>CS: solicitarPreConta(funcionario, comanda)
CS->>DB: comanda passa para PAGAMENTO_PENDENTE
MC->>IS: imprimirConta(comanda)
Note over IS: subtotal, desconto, total e gorjeta de 10%
Ger->>MC: aplicarDesconto()
MC->>DC: abre a janela de desconto
Ger->>DC: informa a porcentagem (0 a 100)
DC->>CS: aplicarDesconto(funcionario, comanda, porcentagem)
CS->>DB: UPDATE comandas
Ger->>MC: fecharComanda()
MC-->>Ger: confirma o fechamento com o valor total
MC->>CS: fecharComanda(funcionario, comanda)
CS->>DB: comanda FECHADA e mesa LIVRE
```

### Diagramas de estado

**Mesa**

```mermaid
stateDiagram-v2
    [*] --> LIVRE : mesa cadastrada
    LIVRE --> OCUPADA : comanda aberta
    OCUPADA --> LIVRE : comanda fechada pelo gerente
    LIVRE --> [*] : mesa retirada pelo gerente
```

**Comanda**

```mermaid
stateDiagram-v2
    [*] --> ABERTA : primeiro pedido ou abertura da mesa
    ABERTA --> ABERTA : novos pedidos e desconto
    ABERTA --> PAGAMENTO_PENDENTE : pré-conta solicitada
    PAGAMENTO_PENDENTE --> PAGAMENTO_PENDENTE : desconto
    ABERTA --> FECHADA : fechamento pelo gerente
    PAGAMENTO_PENDENTE --> FECHADA : fechamento pelo gerente
    FECHADA --> [*]
```

**Pedido na cozinha**

```mermaid
stateDiagram-v2
    [*] --> PEDIDO : pedido enviado à cozinha
    PEDIDO --> EM_PREPARO : marcar como sendo preparado
    PEDIDO --> PRONTO : marcar como pronto
    EM_PREPARO --> PRONTO : marcar como pronto
    PRONTO --> EM_PREPARO : marcar como sendo preparado
    PRONTO --> PEDIDO : novo pedido na mesma comanda
    EM_PREPARO --> PEDIDO : novo pedido na mesma comanda
    PRONTO --> [*] : comanda fechada
```

### Estados e categorias

| Enumeração | Valores usados pelo sistema |
|---|---|
| `StatusMesa` | `LIVRE`, `OCUPADA` |
| `StatusComanda` | `ABERTA`, `PAGAMENTO_PENDENTE` (pré-conta), `FECHADA` |
| `StatusPedidoCozinha` | `PEDIDO`, `EM_PREPARO`, `PRONTO` |
| `LocalizacaoMesa` | `INTERNA`, `EXTERNA`, `EMPORIO` |
| `CategoriaAlimento` | `HAMBURGUER`, `PASTAS`, `PIZZA`, `PETISCO`, `FRIOS`, `PRATOS`, `SOBREMESAS` |
| `CategoriaBebida` | `ALCOOLICA`, `DRINK`, `REFRIGERANTE`, `AGUA`, `SUCO_NATURAL`, `VINHO_BRANCO`, `VINHO_TINTO` |

As enumerações também têm valores reservados para uso futuro, que nenhuma tela usa hoje: `INDISPONIVEL` (mesa), `FINALIZADA` e `CANCELADA` (comanda) e `AGUARDANDO`, `EM_PRODUCAO` e `CANCELADO` (pedido).

### Diagrama de casos de uso

```mermaid
flowchart LR
Garcom([Garçom])
Gerente([Gerente])
Cozinheiro([Cozinha])

subgraph Sistema["Atlas — Sistema de gerenciamento de pedidos"]
  Login([Autenticar usuário])
  VerMesas([Consultar mesas])
  Abrir([Abrir comanda])
  Cardapio([Consultar cardápio])
  Registrar([Registrar itens do pedido])
  Enviar([Enviar pedido para a cozinha])
  Imprimir([Imprimir comanda e conta])
  PreConta([Solicitar pré-conta])
  Celular([Usar o celular do garçom])
  Desconto([Aplicar desconto])
  Fechar([Fechar comanda])
  GerenciarMesa([Cadastrar e retirar mesas])
  GerenciarProduto([Cadastrar e remover produtos])
  GerenciarFuncionario([Consultar, cadastrar e excluir funcionários])
  Acompanhar([Acompanhar pedidos])
  Preparar([Marcar pedido em preparo])
  Pronto([Marcar pedido como pronto])
end

Garcom --> Login
Garcom --> VerMesas
Garcom --> Abrir
Garcom --> Cardapio
Garcom --> Registrar
Registrar --> Enviar
Enviar --> Imprimir
Garcom --> PreConta
PreConta --> Imprimir
Garcom --> Celular

Gerente --> Login
Gerente --> VerMesas
Gerente --> Registrar
Gerente --> PreConta
Gerente --> Desconto
Gerente --> Fechar
Gerente --> GerenciarMesa
Gerente --> GerenciarProduto
Gerente --> GerenciarFuncionario

Cozinheiro --> Login
Cozinheiro --> Acompanhar
Cozinheiro --> Preparar
Cozinheiro --> Pronto
```

## Sequência de diretórios e pastas

```text
grupo8/
├── README.md                                                apresentação do projeto (este arquivo)
├── IMPORTANTE.md                                            contas de demonstração
├── AtlasClassDiagram.md                                     documentação UML por camada
├── Diagramas-UML/                                           diagramas PlantUML (.puml) e imagens (.png)
│   ├── Models_UML                                           modelos
│   ├── DataBase_UML                                         banco
│   ├── DAO_UML                                              DAOs
│   ├── Service_UML                                          services
│   └── Controller_UML                                       controllers
├── docs/
│   └── Relatórios/                                          relatórios individuais dos integrantes
│       └── Imagens/                                         banner, rodapé e imagens dos relatórios
└── Atlas/                                                   aplicação Java
    ├── README.md                                            guia da pasta Atlas
    ├── pom.xml                                              dependências e configuração do Maven
    ├── database/
    │   └── atlas.db                                         banco SQLite
    └── src/main/
        ├── java/com/ufg/atlas/
        │   ├── controllers/
        │   │   ├── CadastroFuncionarioController.java       janela de cadastro de funcionário
        │   │   ├── CadastroProdutoController.java           janela de cadastro de produto
        │   │   ├── CardapioController.java                  cardápio do desktop (pedido da mesa ou gerenciamento)
        │   │   ├── CardapioGarcomController.java            cardápio do celular
        │   │   ├── CardCozinhaBarController.java            card de um pedido no painel da cozinha
        │   │   ├── CardItemCardapioController.java          card de um produto no cardápio
        │   │   ├── CardMesaMobileController.java            card de uma mesa no celular
        │   │   ├── CardPedidoMobileController.java          card do pedido da mesa no celular
        │   │   ├── CozinhaController.java                   painel da cozinha, atualizado a cada 5 s
        │   │   ├── DescontoController.java                  janela de desconto da comanda
        │   │   ├── GarcomController.java                    mesas do garçom, atualizadas a cada 10 s
        │   │   ├── GarcomMobileController.java              tela inicial do celular
        │   │   ├── GerenteController.java                   mesas do gerente em ícones
        │   │   ├── IconeMesaController.java                 ícone de uma mesa na tela do gerente
        │   │   ├── IntermediariaGerenteController.java      menu inicial do gerente
        │   │   ├── LoginGarcomController.java               login de todos os perfis
        │   │   ├── MesaController.java                      tela da mesa: itens, pré-conta, desconto e fechamento
        │   │   ├── MesaMobileController.java                tela da mesa no celular
        │   │   ├── QuadroFuncionariosController.java        quadro de funcionários do gerente
        │   │   └── TecladoVirtualController.java            teclado numérico do celular
        │   ├── dao/
        │   │   ├── AlimentoDao.java                         tabela alimentos
        │   │   ├── BebidaDao.java                           tabela bebidas
        │   │   ├── ComandaDao.java                          tabela comandas
        │   │   ├── FuncionarioDao.java                      tabela funcionarios
        │   │   ├── GarcomDao.java                           usado apenas em Testes.java
        │   │   ├── GerenteDao.java                          usado apenas em Testes.java
        │   │   ├── ItemSolicitadoDao.java                   tabela itens_solicitados_comanda
        │   │   └── MesaDao.java                             tabela mesas
        │   ├── database/
        │   │   └── ConexaoBanco.java                        conexão com o SQLite e colunas novas
        │   ├── modelos/
        │   │   ├── Alimento.java                            produto do tipo comida
        │   │   ├── Bebida.java                              produto do tipo bebida
        │   │   ├── Cardapio.java                            conjunto de produtos
        │   │   ├── CategoriaAlimento.java                   categorias de comida
        │   │   ├── CategoriaBebida.java                     categorias de bebida
        │   │   ├── Comanda.java                             comanda de uma mesa
        │   │   ├── Cozinha.java                             modelagem inicial (sem uso)
        │   │   ├── Funcionario.java                         funcionário e dados de acesso
        │   │   ├── Garcom.java                              funcionário de nível 2
        │   │   ├── Gerente.java                             funcionário de nível 3
        │   │   ├── ItemSolicitado.java                      produto pedido em uma comanda
        │   │   ├── LocalizacaoMesa.java                     interna, externa ou empório
        │   │   ├── Mesa.java                                mesa do salão
        │   │   ├── NivelAcesso.java                         níveis de acesso
        │   │   ├── Pagamento.java                           modelagem inicial (sem uso)
        │   │   ├── PedidoCozinha.java                       pedido exibido na cozinha
        │   │   ├── Produto.java                             classe base dos produtos
        │   │   ├── Restaurante.java                         modelagem inicial (sem uso)
        │   │   ├── StatusComanda.java                       estados da comanda
        │   │   ├── StatusMesa.java                          estados da mesa
        │   │   └── StatusPedidoCozinha.java                 estados do pedido na cozinha
        │   ├── services/
        │   │   ├── AutenticacaoService.java                 login, logout e hash de senhas
        │   │   ├── CardapioService.java                     produtos do cardápio
        │   │   ├── ComandaService.java                      comandas, itens, desconto e fechamento
        │   │   ├── FuncionarioService.java                  quadro de funcionários
        │   │   ├── ImpressoraService.java                   impressão térmica (opcional)
        │   │   ├── MesaService.java                         mesas
        │   │   └── PedidoService.java                       pedidos da cozinha
        │   ├── Main.java                                    inicia o banco, os dados e o login
        │   ├── Principal.java                               teste da versão inicial
        │   └── Testes.java                                  testes manuais pelo console
        └── resources/com/ufg/atlas/
            ├── imagens/
            │   ├── logo_atlas.png                           logo das impressões
            │   ├── logo_cozinha.png                         não usada pelas telas
            │   ├── logo_garcom.png                          logo do celular
            │   ├── logo_gerente.png                         logo do gerente e da cozinha
            │   └── logo_login.png                           logo do login
            └── views/
                ├── Card_Itens_Cardapio_Gerente.fxml         card de produto
                ├── Icone_Mesas_Emporio_Gerente.fxml         ícone de mesa do empório
                ├── Icone_Mesas_Externas_Gerente.fxml        ícone de mesa externa
                ├── Icone_Mesas_Internas_Gerente.fxml        ícone de mesa interna
                ├── Interface_Cadastro_Funcionario.fxml      cadastro de funcionário
                ├── Interface_Cadastro_Produtos.fxml         cadastro de produto
                ├── Interface_Card_CB_Emporio.fxml           card de pedido do empório
                ├── Interface_Card_CB_Externo.fxml           card de pedido externo
                ├── Interface_Card_CB_Interno.fxml           card de pedido interno
                ├── Interface_Card_Mobile_Mesa_Emporio.fxml  card de mesa do empório (celular)
                ├── Interface_Card_Mobile_Mesa_Externa.fxml  card de mesa externa (celular)
                ├── Interface_Card_Mobile_Mesa_Interna.fxml  card de mesa interna (celular)
                ├── Interface_Card_Mobile_Pedidos.fxml       card do pedido (celular)
                ├── Interface_Cardapio_Garcom.fxml           cardápio do celular
                ├── Interface_Cardapio_Gerente.fxml          cardápio do desktop
                ├── Interface_Desconto_Gerente.fxml          desconto
                ├── Interface_Inicial_Cozinha.fxml           painel da cozinha
                ├── Interface_Intermediaria_Gerente.fxml     menu do gerente
                ├── Interface_Login.fxml                     login
                ├── Interface_Mesas_Gerente.fxml             tela da mesa (garçom e gerente)
                ├── Interface_Mobile_Garcom.fxml             tela inicial do celular
                ├── Interface_Mobile_Mesas.fxml              tela da mesa no celular
                ├── Interface_Principal.fxml                 mesas do garçom
                ├── Interface_Principal_Gerente.fxml         mesas do gerente
                ├── Interface_QuadroF.fxml                   quadro de funcionários
                └── Teclado_Virtual.fxml                     teclado numérico
```

Mais detalhes sobre o conteúdo da pasta da aplicação estão no [README da pasta Atlas](./Atlas/README.md).

## Documentação relacionada

| Documento | Conteúdo |
|---|---|
| [IMPORTANTE.md](./IMPORTANTE.md) | Contas de demonstração (garçom, gerente e cozinha) |
| [Atlas/README.md](./Atlas/README.md) | Guia da pasta da aplicação: como executar e o que há em cada pasta |
| [AtlasClassDiagram.md](./AtlasClassDiagram.md) | Diagramas UML de cada camada |
| [Diagramas-UML](./Diagramas-UML) | Arquivos PlantUML (`.puml`) e imagens (`.png`) dos diagramas |

### Relatórios individuais

| Integrante | Papel | Relatório |
|---|---|---|
| Rafael Bernardo de Oliveira | Líder, backend, DAO | [Relatório do Rafael](docs/Relat%C3%B3rios/Relatorio%20Final%20Individual%20-%20Rafael%20Bernardo%20de%20Oliveira.md) |
| Gabriel Gonçalves de Oliveira | Backend, services | [Relatório do Gabriel](docs/Relat%C3%B3rios/Relatorio%20Final%20Individual%20-%20Gabriel%20Gonsalves.md) |
| João Gabriel Borges Uchoa | Backend, services | [Relatório do João Gabriel](docs/Relat%C3%B3rios/Relat%C3%B3rio%20individual%20-%20Joao%20Gabriel%20Uchoa.md) |
| Lucas Póvoa Santiago | Frontend, QA | [Relatório do Lucas](docs/Relat%C3%B3rios/Relat%C3%B3rio_Final_Individual_Lucas.md) |
| Pither Mikael Gonçalves Duarte | Integração, controllers | [Relatório do Pither](docs/Relat%C3%B3rios/Relat%C3%B3rio%20individual%20-%20Pither%20Duarte.md) |

<p align="center"><img src="docs/Relat%C3%B3rios/Imagens/atlas-footer.png" alt="ATLAS — Tenha tudo sob controle." width="100%"></p>
