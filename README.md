<p align="center"><img src="Imagens/banner_readme.png" alt="ATLAS" width="100%"></p>

Sistema de Gerenciamento de Pedidos para Restaurantes

## Participantes:

[Rafael Bernardo de Oliveira](https://github.com/POO-EC-2026-2/grupo8/blob/main/docs/Relat%C3%B3rios/Relat%C3%B3rio%20Individual%20-%20Rafael%20Bernardo%20de%20Oliveira.md) - líder, backend, DAO

[Pither Mikael Gonçalves Duarte](https://github.com/POO-EC-2026-2/grupo8/blob/main/docs/Relat%C3%B3rios/Relat%C3%B3rio%20individual%20-%20Pither%20Duarte.md) - integração, controllers

[João Gabriel Borges Uchoa](https://github.com/POO-EC-2026-2/grupo8/blob/main/docs/Relat%C3%B3rios/Relat%C3%B3rio%20individual%20-%20Joao%20Gabriel%20Uchoa.md) - backend, services

[Lucas Póvoa Santiago](https://github.com/POO-EC-2026-2/grupo8/blob/main/docs/Relat%C3%B3rios/Relat%C3%B3rio_individual_Lucas.md) - frontend

[Gabriel Gonçalves de Oliveira](https://github.com/POO-EC-2026-2/grupo8/blob/main/docs/Relat%C3%B3rios/Relat%C3%B3rio%20Individual%20-%20Gabriel%20Gonalves.md) - backend, services

## Apresentação do projeto

## Introdução:

O projeto é um sistema monolítico que simula um
restaurante, com garçons, gerente, bar, cozinha e
gerenciamento de pedidos.

A nossa motivação para esse projeto veio do Gabriel, que
trabalha como garçom em um estabelecimento aos fins de
semana. Ele, percebendo que a estética do aplicativo
usado no seu local de trabalho, bem como as suas
funcionalidades, poderiam ser melhoradas sugeriu esse
escopo como projeto. Assim, nos juntamos e decidimos
fazer esse projeto.

De início, pensamos em fazer algo mais rebuscado,
usando um app mobile, um desktop e um web, usando
servidor mqtt com impressora térmica e múltiplas APIs. No
entanto, após conversas com o professor Akira, que
recomendou fortemente a simplificação, decidimos fazer
um monolito que simula essas múltiplas interfaces de
forma local.

Durante esse trabalho nós tivemos a oportunidade de
aprender inúmeras habilidades do desenvolvimento de
software além daquilo que foi ministrado durante o
semestre. Podemos citar a nossa escolha de ampliar a
arquitetura padrão MVC, incluindo a camada de Services e
a camada DAO (Data Access Object).

## Plano:

No início do projeto ficamos bem confusos, pois nunca
tínhamos trabalho com um projeto, ainda que prototípico,
desse escopo e tamanho.

O nosso plano de execução consistiu em dividir tarefas
entre todos os desenvolvedores, de forma que cada um
pudesse aprender de acordo com a área que mais lhe
interessou.

## Divisão de Tarefas:

Aqui temos um resumo básico do que cada um ficou
responsável, os detalhes podem ser encontrados nos
relatórios individuais.

Gabriel Gonçalves: criação dos services, alguns DAOs e
ajuda na modelagem.

João Gabriel Uchoa: criação de services,
interfaces de front end.

Pither Duarte: criação dos controllers e integração entre
as partes.

Lucas Póvoa: criação da grande maioria das interfaces

Rafael Bernardo de Oliveira: atribuição de tarefas, criação
da modelagem (models), criação dos services e DAOs,
revisão de código e líder.

## Diagramas:

### Diagrama de classes

```mermaid
classDiagram
direction LR

class Funcionario {
  <<class>>
  -int id
  -NivelAcesso nivel
  -String nome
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
}
class Comanda {
  -int id
  -StatusComanda status
  -ArrayList~ItemSolicitado~ itens
}
class ItemSolicitado {
  -int id
  -Produto produto
  -Comanda comanda
  -int quantidade
}
class PedidoCozinha {
  -Comanda comanda
  -ArrayList~ItemSolicitado~ itens
  -StatusPedidoCozinha status
}
class Cozinha {
  -ArrayList~PedidoCozinha~ pedidos
}
class Cardapio {
  -ArrayList~Produto~ produtos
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

Comanda "0..*" --> "1" Mesa : mesa
Comanda "0..*" --> "1" Funcionario : responsável
Comanda "1" --> "0..*" ItemSolicitado : itens
ItemSolicitado "0..*" --> "1" Produto : produto
PedidoCozinha "0..*" --> "1" Comanda : origem
PedidoCozinha "1" --> "0..*" ItemSolicitado : itens enviados
Cozinha "1" --> "0..*" PedidoCozinha : fila
Cardapio "1" --> "0..*" Produto : contém
Restaurante --> Cardapio
Restaurante --> Cozinha
Restaurante --> Mesa
Restaurante --> Funcionario
Restaurante --> Comanda
```

### Diagrama de sequência — garçom registra pedido

```mermaid
sequenceDiagram
actor Garcom as Garçom
participant Tela as Interface FXML
participant Controller as Garcom/Mesa Controller
participant CS as ComandaService
participant ItemService as Serviço de item
participant DAO as ItemSolicitadoDao
participant DB as SQLite
participant CozinhaService as CozinhaService
participant Cozinha as Interface da cozinha

Garcom->>Tela: Seleciona mesa e produtos
Tela->>Controller: Confirmar pedido
Controller->>CS: Buscar/criar comanda da mesa
CS->>DB: Consultar/gravar comanda
DB-->>CS: Comanda
Controller->>ItemService: Registrar item(s), quantidade
ItemService->>CS: Validar comanda aberta
ItemService->>DAO: Criar/persistir ItemSolicitado
DAO->>DB: INSERT item
DB-->>DAO: Item persistido
DAO-->>ItemService: ItemSolicitado
ItemService-->>Controller: Itens registrados
Controller->>CozinhaService: Enviar itens de comida
CozinhaService->>Cozinha: Adicionar pedido à fila
Cozinha-->>Garcom: Pedido visível para preparo
Controller-->>Tela: Atualizar comanda/cardápio
Tela-->>Garcom: Exibir confirmação
```

### Diagrama de casos de uso

```mermaid
flowchart LR
Garcom([Garçom])
Gerente([Gerente])
Cozinheiro([Cozinha])

subgraph Sistema["Atlas — Sistema de gerenciamento de pedidos"]
  Login([Autenticar usuário])
  VerMesas([Consultar mesas])
  Abrir([Abrir/assumir comanda])
  Cardapio([Consultar cardápio])
  Registrar([Registrar itens do pedido])
  Enviar([Enviar pedido para cozinha])
  Acompanhar([Acompanhar situação do pedido])
  Fechar([Fechar comanda])
  GerenciarMesa([Cadastrar/alterar mesas])
  GerenciarProduto([Cadastrar/remover produtos])
  GerenciarFuncionario([Cadastrar funcionário])
  Preparar([Iniciar preparo])
  Pronto([Marcar pedido como pronto])
  Entregar([Finalizar entrega])
end

Garcom --> Login
Garcom --> VerMesas
Garcom --> Abrir
Garcom --> Cardapio
Garcom --> Registrar
Registrar --> Enviar
Garcom --> Acompanhar
Garcom --> Fechar

Gerente --> Login
Gerente --> VerMesas
Gerente --> GerenciarMesa
Gerente --> GerenciarProduto
Gerente --> GerenciarFuncionario
Gerente --> Fechar

Cozinheiro --> Login
Cozinheiro --> Acompanhar
Cozinheiro --> Preparar
Cozinheiro --> Pronto
Cozinheiro --> Entregar
```

### Sequência de diretórios e pastas

```text
grupo8-main/
└── Atlas/
    ├── README.md
    ├── pom.xml
    ├── database/
    │   └── atlas.db
    └── src/
        └── main/
            ├── java/
            │   └── com/ufg/atlas/
            │       ├── Main.java
            │       ├── Principal.java
            │       ├── Testes.java
            │       ├── controllers/
            │       │   ├── CardCozinhaController.java
            │       │   ├── CardMesaMobileController.java
            │       │   ├── CardPedidoController.java
            │       │   ├── CardPedidoMobileController.java
            │       │   ├── CardapioController.java
            │       │   ├── CardapioGarcomController.java
            │       │   ├── CozinhaController.java
            │       │   ├── GarcomController.java
            │       │   ├── GarcomMobileController.java
            │       │   ├── GerenteController.java
            │       │   ├── IntermediariaGerenteController.java
            │       │   ├── LoginCozinhaController.java
            │       │   ├── LoginGarcomController.java
            │       │   ├── MesaController.java
            │       │   ├── MesaMobileController.java
            │       │   └── TecladoVirtualController.java
            │       ├── dao/
            │       │   ├── AlimentoDao.java
            │       │   ├── BebidaDao.java
            │       │   ├── ComandaDao.java
            │       │   ├── FuncionarioDao.java
            │       │   ├── GarcomDao.java
            │       │   ├── GerenteDao.java
            │       │   ├── ItemSolicitadoDao.java
            │       │   └── MesaDao.java
            │       ├── database/
            │       │   └── ConexaoBanco.java
            │       ├── modelos/
            │       │   ├── Alimento.java
            │       │   ├── Bebida.java
            │       │   ├── Cardapio.java
            │       │   ├── CategoriaAlimento.java
            │       │   ├── CategoriaBebida.java
            │       │   ├── Comanda.java
            │       │   ├── Cozinha.java
            │       │   ├── Funcionario.java
            │       │   ├── Garcom.java
            │       │   ├── Gerente.java
            │       │   ├── ItemSolicitado.java
            │       │   ├── Mesa.java
            │       │   ├── NivelAcesso.java
            │       │   ├── Pagamento.java
            │       │   ├── PedidoCozinha.java
            │       │   ├── Produto.java
            │       │   ├── Restaurante.java
            │       │   ├── StatusComanda.java
            │       │   ├── StatusMesa.java
            │       │   └── StatusPedidoCozinha.java
            │       └── services/
            │           ├── AutenticacaoService.java
            │           ├── CardapioService.java
            │           ├── ComandaService.java
            │           ├── CozinhaService.java
            │           ├── ItemSolicitadoBebidaService.java
            │           ├── ItemSolicitadoComidaService.java
            │           ├── MesaService.java
            │           └── PedidoService.java
            └── resources/
                └── com/ufg/atlas/views/
                    ├── CardPedido.fxml
                    ├── Interface_Card_Cozinha.fxml
                    ├── Interface_Card_Mobile_Mesa_Emporio.fxml
                    ├── Interface_Card_Mobile_Mesa_Externa.fxml
                    ├── Interface_Card_Mobile_Mesa_Interna.fxml
                    ├── Interface_Card_Mobile_Pedidos.fxml
                    ├── Interface_Cardapio.fxml
                    ├── Interface_Cardapio_Garcom.fxml
                    ├── Interface_Cozinha.fxml
                    ├── Interface_Intermediaria_Gerente.fxml
                    ├── Interface_Login.fxml
                    ├── Interface_Mesas.fxml
                    ├── Interface_Mobile_Garcom.fxml
                    ├── Interface_Mobile_Mesas.fxml
                    ├── Interface_Principal.fxml
                    ├── Interface_Principal_Gerente.fxml
                    └── Teclado_Virtual.fxml
```


## Credenciais de demonstração

As credenciais de acesso para os perfis **Garçom**, **Gerente** e **Cozinha** estão disponíveis no arquivo [IMPORTANTE.md](./IMPORTANTE.md). Ele reúne as contas de teste utilizadas para acessar o sistema.
