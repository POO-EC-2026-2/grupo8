# Relatório Final Individual — Rafael Bernardo de Oliveira

**Grupo 8 · Projeto ATLAS** (`com.ufg.atlas`)  
**Autor no GitHub:** `rafaoliveira-developer` ([perfil](https://github.com/rafaoliveira-developer))  
**Repositório Oficial:** https://github.com/POO-EC-2026-2/grupo8  
**Meus commits no projeto:** [branch `main` (58 commits)](https://github.com/POO-EC-2026-2/grupo8/commits/main?author=rafaoliveira-developer) · [branch integrada `controllers-pither` (66 commits)](https://github.com/POO-EC-2026-2/grupo8/commits/controllers-pither?author=rafaoliveira-developer)

---

## 1. Introdução ao projeto e escolha da arquitetura

O objetivo do **ATLAS** foi criar um sistema de gerenciamento de pedidos para restaurante que fosse simples de usar, funcional e condizente com o que aprendemos no segundo semestre em Programação Orientada a Objetos. Na prática, o programa integra o trabalho dos três perfis principais de um restaurante — **gerente (desktop)**, **garçom (desktop e versão mobile)** e **cozinha/bar (painel de pedidos)** — além de contar com suporte para impressão térmica de pedidos.

No começo do semestre, a nossa ideia era bem mais complexa: queríamos separar o sistema em aplicações web, desktop e mobile, conversando por um servidor MQTT e várias APIs (cheguei até a subir esse rascunho inicial no commit [`c91d387`](https://github.com/POO-EC-2026-2/grupo8/commit/c91d387857804290a761c5c6bb9527100237d853) e apagar logo depois em [`f5cc03c`](https://github.com/POO-EC-2026-2/grupo8/commit/f5cc03cc538108f3d905d6738748b4739f0164a4)). Depois de conversar com o professor Akira, que nos aconselhou a simplificar o escopo para conseguirmos entregar algo sólido no prazo, **tomei a decisão junto com o grupo de transformar o projeto em um monolito local em JavaFX e SQLite**, simulando essas diferentes telas dentro da mesma aplicação.

Mesmo simplificando para um monolito, quis organizar o código de um jeito limpo para não jogar banco de dados e regras de negócio dentro das telas. Por isso, pesquisei e propus expandir o padrão MVC tradicional com mais duas camadas, deixando o pacote `com.ufg.atlas` dividido assim:
* **`modelos`:** as classes base do restaurante (`Produto`, `Alimento`, `Bebida`, `Funcionario`, `Garcom`, `Gerente`, `Mesa`, `Comanda`, `ItemSolicitado`, `Cardapio`, `Cozinha`, `PedidoCozinha`, `Restaurante`) e os `enums` que criei e expandi para padronizar estados, níveis de acesso e categorias.
* **`database`:** a classe `ConexaoBanco`, que concentra a conexão com o SQLite e a criação/atualização das tabelas.
* **`dao` (Data Access Object):** camada responsável apenas pelo CRUD no banco usando ORMLite.
* **`services`:** camada que recebe as chamadas dos controllers, valida regras (como nível de acesso e status da mesa/comanda) e conversa com os DAOs.
* **`controllers` e `views`:** arquivos `.fxml` feitos no Scene Builder e os controladores JavaFX que cuidam apenas da interação do usuário na tela.

---

## 2. Minha atuação como líder e divisão de tarefas do grupo

Minhas responsabilidades no projeto se dividiram entre **liderar e organizar a equipe** (distribuindo tarefas, tirando dúvidas, revisando código e aprovando Pull Requests) e **construir a fundação técnica do back-end** (modelagem inicial, configuração do Maven, conexão com SQLite/ORMLite, primeiros DAOs e ajustes finais do cardápio).

### 2.1. Como organizei as tarefas da equipe

Como nunca tínhamos feito um projeto em grupo desse tamanho, no início havia bastante dúvida sobre por onde começar. Para ninguém ficar perdido, montei a estrutura base do sistema, criei os primeiros DAOs funcionando como exemplo e dividi o restante conforme a área em que cada colega tinha mais interesse:

| Integrante | Responsabilidade no Grupo | O que acompanhei e integrei |
| :--- | :--- | :--- |
| **Rafael Bernardo** *(eu)* | **Líder, Arquitetura, Modelagem Inicial, Maven/ORMLite, DAOs base e Revisão** | Criei toda a modelagem inicial ([`71d408f`](https://github.com/POO-EC-2026-2/grupo8/commit/71d408fbc5417eee914c73e397f4b37319ce26d5)), configurei o Maven ([`3252674`](https://github.com/POO-EC-2026-2/grupo8/commit/3252674191737498581b9cc1f6cd27f473eace97)) e o SQLite/ORMLite ([`b7cad89`](https://github.com/POO-EC-2026-2/grupo8/commit/b7cad898c9ca722253249d6cd8feaa402be971c2)), fiz `AlimentoDao` e `BebidaDao` ([`cf0d9c7`](https://github.com/POO-EC-2026-2/grupo8/commit/cf0d9c70ffa7fd25bc6e8652d4b23041acbdc53d)), migrei o projeto para `Atlas/` resolvendo o mapeamento de classes abstratas ([`e32cff4`](https://github.com/POO-EC-2026-2/grupo8/commit/e32cff43d1002082cfd235e0d19aa31874c3ae5d), [`e13e27a`](https://github.com/POO-EC-2026-2/grupo8/commit/e13e27ac96431fa8e3f686a2c65a7cf5366402fa)), montei a documentação/credenciais, cadastrei o cardápio completo no `Main.java` e revisei **14 merges de PRs**. |
| **Gabriel Gonçalves** (`gbril1000`) | **Back-End, Níveis de Acesso, DAOs e Services** | Usando `AlimentoDao` e `BebidaDao` como modelo, criou os demais DAOs, a hierarquia `Funcionario`/`NivelAcesso` e os services de comanda, mesa e cardápio, além dos diagramas PlantUML e padronização para português (integrados nos PRs #3, #8, #12, #14, #15 e #26). |
| **João Gabriel Uchoa** (`Joaogabriel0207`) | **Back-End (`PedidoService`, Login/Hash, Impressora) e Telas de Login/Cozinha** | Desenvolveu o `PedidoService` usado pelo painel da cozinha, a autenticação com hash de senha, a integração com impressora térmica ESC/POS e ajustes na interface da cozinha (PR #20 e integração final). |
| **Pither Duarte** (`pitherduarte`) | **Controllers JavaFX e Integração Geral** | Ligou as telas FXML aos services e DAOs nos controllers, organizou a navegação entre janelas e concentrou a integração final na branch `controllers-pither` (PR #28). |
| **Lucas Póvoa** (`luposan05`) | **Front-End (Scene Builder / JavaFX) e Testes de Uso** | Desenhou a maior parte das interfaces `.fxml` para garçom, gerente e cozinha/bar e ajudou a testar fluxos visuais e de cadastro no cardápio (PRs #6, #7 e #16). |

### 2.2. Esclarecimento sobre o repositório anterior e as branches atuais

* **Repositório preliminar antes do repositório da turma:** Como começamos a programar antes de o repositório oficial da disciplina ser criado, desenvolvi toda a primeira versão das classes em um repositório pessoal ([`rafaoliveira-developer/Restaurant-system-POOWork`](https://github.com/rafaoliveira-developer/Restaurant-system-POOWork)). Assim que o repositório oficial `POO-EC-2026-2/grupo8` foi aberto, subi esse código traduzido no commit [`71d408f`](https://github.com/POO-EC-2026-2/grupo8/commit/71d408fbc5417eee914c73e397f4b37319ce26d5) (dentro da pasta `Restaurant-system-POOWork-traducao-pt-br/`) e, no dia seguinte ([`e32cff4`](https://github.com/POO-EC-2026-2/grupo8/commit/e32cff43d1002082cfd235e0d19aa31874c3ae5d)), reorganizei tudo na pasta definitiva **`Atlas/`** (`com.ufg.atlas`), apagando as pastas antigas depois ([`5c050df`](https://github.com/POO-EC-2026-2/grupo8/commit/5c050df3f7126e4856e98957ca9a7e242620f248) e [`815118c`](https://github.com/POO-EC-2026-2/grupo8/commit/815118c06ca4f89a19248a89811d2fd10a5934bb)). *(Observação: no primeiro relatório acabei digitando `c10d9c7` por engano; o hash correto do commit do CRUD de comidas e bebidas é [`cf0d9c7`](https://github.com/POO-EC-2026-2/grupo8/commit/cf0d9c70ffa7fd25bc6e8652d4b23041acbdc53d)).*
* **Onde estão os commits:** Ao todo fiz **66 commits** no repositório oficial (**52 commits diretos** e **14 merges de Pull Requests**). Desses, **58 commits** já estão na `main` e **todos os 66** (incluindo os 8 commits finais de 10/12 e 11/12 com novas categorias e o cardápio completo do restaurante) estão na branch de integração final `controllers-pither`.

---

## 3. Meus principais commits no projeto

Entre os 66 commits que realizei, estes sete conjuntos resumem melhor minha contribuição técnica da primeira modelagem até a entrega final:

1. **[`71d408f` — Modelagem inicial completa do restaurante](https://github.com/POO-EC-2026-2/grupo8/commit/71d408fbc5417eee914c73e397f4b37319ce26d5) (24/11) e [`7544cde` — Diagrama UML inicial](https://github.com/POO-EC-2026-2/grupo8/commit/7544cdee31b606fa71422ab8f3d238050b98ff67) (23/11):** Subi as 17 classes e `enums` que deram origem ao domínio do sistema (`Produto`, `Alimento`, `Bebida`, `Cardapio`, `Comanda`, `ItemSolicitado`, `Mesa`, `Garcom`, `Cozinha`, `PedidoCozinha`, `Restaurante`, `Pagamento` e os enums de categoria e status), além do diagrama UML da minha atividade inicial.
2. **[`3252674` — Configuração do Maven (`pom.xml`)](https://github.com/POO-EC-2026-2/grupo8/commit/3252674191737498581b9cc1f6cd27f473eace97) e [`b7cad89` — Conexão com SQLite via ORMLite](https://github.com/POO-EC-2026-2/grupo8/commit/b7cad898c9ca722253249d6cd8feaa402be971c2) (24/11):** Estruturei o projeto no padrão Maven (`src/main/java`), configurei as dependências do JavaFX, ORMLite e SQLite para facilitar a compilação e os testes, e criei a classe `ConexaoBanco.java`.
3. **[`cf0d9c7` — CRUD funcional em `AlimentoDao` e `BebidaDao`](https://github.com/POO-EC-2026-2/grupo8/commit/cf0d9c70ffa7fd25bc6e8652d4b23041acbdc53d) (24/11)** *(junto com os mapeamentos [`279a4d1`](https://github.com/POO-EC-2026-2/grupo8/commit/279a4d13301c22e303e0d6ffbb1fc6de36d4eb8b), [`72b819a`](https://github.com/POO-EC-2026-2/grupo8/commit/72b819a579edfd3b4a13f28a0f08b9036b99c4d8), [`afaabda`](https://github.com/POO-EC-2026-2/grupo8/commit/afaabda1ccbe85a3569e663f037df7a63e5d7e8d) e [`9695191`](https://github.com/POO-EC-2026-2/grupo8/commit/9695191529368416255210a3b907a1760b968e23))*: Criei os dois primeiros DAOs completos do projeto (salvar, listar, buscar por nome, atualizar e excluir). Eles serviram de base para o Gabriel implementar os demais DAOs do sistema.
4. **[`e32cff4` — Migração para `Atlas/` e correção de classes abstratas no banco](https://github.com/POO-EC-2026-2/grupo8/commit/e32cff43d1002082cfd235e0d19aa31874c3ae5d), [`e13e27a`](https://github.com/POO-EC-2026-2/grupo8/commit/e13e27ac96431fa8e3f686a2c65a7cf5366402fa) e [`96175f6`](https://github.com/POO-EC-2026-2/grupo8/commit/96175f620b21560da4b3db782da2973070ee738d) (25/11):** Renomeei e organizei os pacotes em `com.ufg.atlas`, adicionei os construtores vazios que o ORMLite exige, resolvi o erro que tínhamos ao persistir herança com classes abstratas (`Produto` e `Funcionario`) ajustando os IDs das tabelas e criei a classe `Testes.java` para testar os DAOs e o `CardapioService` no terminal.
5. **[`0d16fad`](https://github.com/POO-EC-2026-2/grupo8/commit/0d16fada31b70d39bc354f74d5738ece0f3fece6), [`2eda6b3`](https://github.com/POO-EC-2026-2/grupo8/commit/2eda6b3efa8eafcf301ea75b6126e1ce82cdeaca) e [`8a62e37`](https://github.com/POO-EC-2026-2/grupo8/commit/8a62e37d7a1b175e4c2a161856394a6a4488bac5) — Correção de erros de integração e unificação de services (05/12):** Depois de juntar as branches dos colegas, corrigi erros de compilação nos DAOs e modelos, retirei a separação desnecessária entre services de comida e bebida e organizei os arquivos `.fxml` dentro de `Atlas/src/main/resources` ([`9aa4f0d`](https://github.com/POO-EC-2026-2/grupo8/commit/9aa4f0d46a2039040c2155248446c504dfdbba5f)).
6. **[`3eada72` — Documentação e diagramas UML (`README_INTRO.md`)](https://github.com/POO-EC-2026-2/grupo8/commit/3eada728e740587531d42b3a3f72c9f5825bcbcc) e [`bff09e2` — Arquivo `IMPORTANTE.md`](https://github.com/POO-EC-2026-2/grupo8/commit/bff09e262059aef038bc3fa94192532c4c9eeebe) (05/12):** Escrevi a apresentação geral do projeto com os diagramas Mermaid (classes e sequência) e deixei documentadas as contas de teste de cada perfil.
7. **[`75b9546` até `53faba5` — Novas categorias e cardápio completo na entrega final](https://github.com/POO-EC-2026-2/grupo8/commit/53faba51770aec45bf77b9576ad2b4078b3a0f25) (10/12 e 11/12):** Cumprindo o que eu tinha deixado como meta no relatório da Etapa 1 ("aumentar as categorias de comida"), ampliei `CategoriaAlimento` (`HAMBURGUER`, `PASTAS`, `PIZZA`, `PETISCO`, `FRIOS`, `PRATOS`, `SOBREMESAS`) e `CategoriaBebida` (incluindo `DRINK`, `VINHO_BRANCO` e `VINHO_TINTO`), cadastrei mais de 110 pratos e bebidas reais na inicialização do `Main.java` e ajustei um detalhe final no `CardapioController.java` ([`4a42072`](https://github.com/POO-EC-2026-2/grupo8/commit/4a42072682a75adc406cbe8fe0b6f91bfdf5b373)).

---

## 4. Como compilar, executar e acessar o produto final

Para deixar registrado de forma clara como rodar a versão final do **ATLAS**:

### 4.1. Requisitos
* **Java 21 (JDK 21)** instalado.
* **Maven** (pelo terminal ou direto pelo IntelliJ IDEA) — também é possível abrir pelo **BlueJ**, pois as bibliotecas `.jar` estão incluídas na pasta `+libs/`.

### 4.2. Passo a passo para rodar via Maven
```bash
git clone https://github.com/POO-EC-2026-2/grupo8.git
cd grupo8
git checkout controllers-pither
cd Atlas
mvn clean compile
mvn javafx:run
```
Na primeira vez que o `Main` roda, ele mesmo cria o banco `database/atlas.db`, monta todas as tabelas, cadastra as 10 mesas iniciais (internas, externas e empório), insere todos os pratos e bebidas do cardápio e cria os usuários padrão.

### 4.3. Contas de teste (registradas em `IMPORTANTE.md`)

| Perfil | Nível | Login | Senha | O que abre no sistema |
| :--- | :---: | :--- | :--- | :--- |
| **Cozinha / Bar** | `NIVEL_1` | `cozinha@atlas.local` | `Cozinha123!` | Painel da cozinha que busca pedidos novos automaticamente e avança o status (`PEDIDO` → `EM_PRODUCAO` → `PRONTO`). |
| **Garçom** | `NIVEL_2` | `garcom@atlas.local` | `Garcom123!` | Tela de mesas do salão e modo Mobile do garçom para abrir comanda, lançar pedidos e pedir pré-conta. |
| **Gerente** | `NIVEL_3` | `gerente@atlas.local` | `Gerente123!` | Painel completo com gestão de mesas, cadastro/remoção de produtos no cardápio, quadro de funcionários logados, desconto e fechamento de conta. |

---

## 5. Testes realizados no sistema

Ao longo do desenvolvimento, criei a classe `Atlas/src/main/java/com/ufg/atlas/Testes.java` ([`e13e27a`](https://github.com/POO-EC-2026-2/grupo8/commit/e13e27ac96431fa8e3f686a2c65a7cf5366402fa) e [`96175f6`](https://github.com/POO-EC-2026-2/grupo8/commit/96175f620b21560da4b3db782da2973070ee738d)) justamente para testar a criação das tabelas no SQLite e o cadastro/listagem de produtos passando por `GerenteDao`, `CardapioService` e `AlimentoDao` antes mesmo de todas as telas estarem prontas. Na reta final, validamos o produto integrado nos seguintes fluxos:

1. **Inicialização do banco e carga inicial (`ConexaoBanco` + `Main`):** verificamos a criação automática do arquivo `atlas.db`, das 7 tabelas do ORMLite e a inserção inicial das mesas, contas e dos mais de 110 itens do cardápio sem duplicar registros ao abrir o programa de novo.
2. **Operações CRUD nos DAOs:** testamos cadastro, listagem geral, busca por nome (`acharPeloNome` e `acharUmPeloNome`), busca por e-mail no login, atualização de status e remoção.
3. **Login e permissões por cargo (`AutenticacaoService` + `NivelAcesso`):** conferimos a autenticação com senha criptografada (hash PBKDF2), a atualização de funcionários online/ausentes no quadro do gerente e o bloqueio de ações restritas (garçom e cozinha impedidos de cadastrar produtos/mesas, dar desconto ou encerrar comanda).
4. **Ciclo completo de atendimento:** abertura de comanda mudando a mesa para `OCUPADA` (e impedindo excluir mesa ocupada), adição de comidas e bebidas com cálculo correto do subtotal, chegada do pedido na tela da cozinha com mudança de cor conforme o status avança, aplicação de desconto pelo gerente e fechamento da comanda liberando a mesa para `LIVRE`.

---

## 6. Lista completa dos meus 66 commits

No total, somei **66 commits** no repositório (`52` commits diretos — com **+3.812 linhas adicionadas** e **-7.133 removidas**, já contando a limpeza de pastas antigas — e `14` merges de Pull Requests do grupo).

### 6.1. Commits de código, arquitetura, banco de dados, organização e documentação (52 commits)

| # | Data | Commit | Branch | Arquivos principais | O que foi feito |
| :-: | :---: | :---: | :---: | :--- | :--- |
| 01 | 23/11 | [`c91d387`](https://github.com/POO-EC-2026-2/grupo8/commit/c91d387857804290a761c5c6bb9527100237d853) | `main` | `initial/Atlas/...` | Envio do primeiro esboço multi-módulo antes de decidirmos simplificar para monolito. |
| 02 | 23/11 | [`7544cde`](https://github.com/POO-EC-2026-2/grupo8/commit/7544cdee31b606fa71422ab8f3d238050b98ff67) | `main` | `UML-ATIVIDADE-RAFAEL` | Criação do meu diagrama UML inicial de atividades do sistema. |
| 03 | 23/11 | [`f5cc03c`](https://github.com/POO-EC-2026-2/grupo8/commit/f5cc03cc538108f3d905d6738748b4739f0164a4) | `main` | `initial/Atlas/...` | Remoção da pasta inicial após a mudança de escopo recomendada pelo professor. |
| 04 | 24/11 | [`d9d7558`](https://github.com/POO-EC-2026-2/grupo8/commit/d9d755853dc387100c36738db2f755343f0d9eb3) | `main` | `javafx-crud-restaurante-master/...` | Upload temporário de um exemplo de estudo de CRUD em JavaFX. |
| 05 | 24/11 | [`79605f9`](https://github.com/POO-EC-2026-2/grupo8/commit/79605f9be4fb87d1a774b76e1687312e54f2bf60) | `main` | `javafx-crud-restaurante-master/...` | Remoção imediata dessa pasta de estudo para deixar só o nosso projeto no repositório. |
| 06 | 24/11 | [`71d408f`](https://github.com/POO-EC-2026-2/grupo8/commit/71d408fbc5417eee914c73e397f4b37319ce26d5) | `main` | `.../com/poo/modelos/*` (19 arquivos) | Subida de toda a modelagem inicial que eu havia desenvolvido (12 classes de domínio, 5 enums, `Principal` e `README`). |
| 07 | 24/11 | [`3252674`](https://github.com/POO-EC-2026-2/grupo8/commit/3252674191737498581b9cc1f6cd27f473eace97) | `main` | `pom.xml` e `src/main/java/...` | Adição do Maven ao projeto e organização das pastas no formato padrão Java. |
| 08 | 24/11 | [`b7cad89`](https://github.com/POO-EC-2026-2/grupo8/commit/b7cad898c9ca722253249d6cd8feaa402be971c2) | `main` | `.../database/ConexaoBanco.java` | Implementação da conexão com o banco SQLite usando o ORMLite. |
| 09 | 24/11 | [`279a4d1`](https://github.com/POO-EC-2026-2/grupo8/commit/279a4d13301c22e303e0d6ffbb1fc6de36d4eb8b) | `main` | `.../modelos/Produto.java` | Mapeamento dos atributos da classe `Produto` com anotações do ORMLite. |
| 10 | 24/11 | [`72b819a`](https://github.com/POO-EC-2026-2/grupo8/commit/72b819a579edfd3b4a13f28a0f08b9036b99c4d8) | `main` | `.../modelos/{Alimento,Bebida}.java` | Mapeamento dos campos específicos de `Alimento` e `Bebida` para o banco. |
| 11 | 24/11 | [`afaabda`](https://github.com/POO-EC-2026-2/grupo8/commit/afaabda1ccbe85a3569e663f037df7a63e5d7e8d) | `main` | `Principal.java`, `Alimento`, `Bebida` | Criação automática das tabelas de alimentos e bebidas no SQLite com `TableUtils`. |
| 12 | 24/11 | [`9695191`](https://github.com/POO-EC-2026-2/grupo8/commit/9695191529368416255210a3b907a1760b968e23) | `main` | `.../dao/{AlimentoDao,BebidaDao}.java` | Criação do pacote `dao` salvando os primeiros objetos de comida e bebida no banco. |
| 13 | 24/11 | [`cf0d9c7`](https://github.com/POO-EC-2026-2/grupo8/commit/cf0d9c70ffa7fd25bc6e8652d4b23041acbdc53d) | `main` | `AlimentoDao.java`, `BebidaDao.java` | Finalização do CRUD completo de comidas e bebidas que serviu de modelo para o grupo. |
| 14 | 25/11 | [`a46d4d3`](https://github.com/POO-EC-2026-2/grupo8/commit/a46d4d31f925b91a889998d0b9b0564d8404bb95) | `main` | `Interface_Cardapio.fxml` | Remoção de arquivo FXML solto na raiz para manter o repositório organizado. |
| 15 | 25/11 | [`1777f99`](https://github.com/POO-EC-2026-2/grupo8/commit/1777f99403e4b25285a0b3a05a17d478580431d9) | `main` | `Interface_Login.fxml` | Remoção de `Interface_Login.fxml` solto na raiz. |
| 16 | 25/11 | [`9c40d35`](https://github.com/POO-EC-2026-2/grupo8/commit/9c40d3584b36a8b74540cb49cc107e3d445f83e7) | `main` | `Interface_Mesas.fxml` | Remoção de `Interface_Mesas.fxml` solto na raiz. |
| 17 | 25/11 | [`b1d537b`](https://github.com/POO-EC-2026-2/grupo8/commit/b1d537b2ab7a78e677a14f66cc19b372fc07f346) | `main` | `Interface_Principal.fxml` | Remoção de `Interface_Principal.fxml` solto na raiz. |
| 18 | 25/11 | [`225a5fe`](https://github.com/POO-EC-2026-2/grupo8/commit/225a5fe02c1b027939618a20b56d8c5e3a42a154) | `main` | `Interface_Principal_Gerente.fxml` | Remoção de `Interface_Principal_Gerente.fxml` solto na raiz. |
| 19 | 25/11 | [`5b01711`](https://github.com/POO-EC-2026-2/grupo8/commit/5b0171170a835db24bb7e17f9910e580778677cd) | `main` | `Teclado_Virtual.fxml` | Remoção de `Teclado_Virtual.fxml` solto na raiz. |
| 20 | 25/11 | [`e32cff4`](https://github.com/POO-EC-2026-2/grupo8/commit/e32cff43d1002082cfd235e0d19aa31874c3ae5d) | `main` | `Atlas/src/main/.../com/ufg/atlas/*` | Renomeação do projeto para `Atlas`, ajuste de classes abstratas para o banco e construtores sem parâmetros. |
| 21 | 25/11 | [`e13e27a`](https://github.com/POO-EC-2026-2/grupo8/commit/e13e27ac96431fa8e3f686a2c65a7cf5366402fa) | `main` | `Atlas/...`, `FuncionarioDao`, `Testes.java` | Ajuste de IDs no ORMLite, retomada do `FuncionarioDao` e criação da classe `Testes.java`. |
| 22 | 25/11 | [`96175f6`](https://github.com/POO-EC-2026-2/grupo8/commit/96175f620b21560da4b3db782da2973070ee738d) | `main` | `Testes.java`, `AlimentoDao`, `GarcomDao`, `GerenteDao` | Novos testes de persistência e adição de método para buscar um registro pelo nome nos DAOs. |
| 23 | 05/12 | [`5c050df`](https://github.com/POO-EC-2026-2/grupo8/commit/5c050df3f7126e4856e98957ca9a7e242620f248) | `main` | `Restaurant-system-POOWork-traducao-pt-br/...` | Exclusão das pastas antigas que tinham sobrado da primeira estrutura. |
| 24 | 05/12 | [`d7e2b5c`](https://github.com/POO-EC-2026-2/grupo8/commit/d7e2b5cb50c6c041b199da04e69e5611ca270f86) | `main` | `Interfaces/...` (32 arquivos) | Reorganização das pastas de telas FXML enviadas pelo front-end. |
| 25 | 05/12 | [`3eada72`](https://github.com/POO-EC-2026-2/grupo8/commit/3eada728e740587531d42b3a3f72c9f5825bcbcc) | `main` | `README_INTRO.md` | Escrita do texto de introdução, divisão de tarefas e diagramas UML em Mermaid. |
| 26 | 05/12 | [`f4be945`](https://github.com/POO-EC-2026-2/grupo8/commit/f4be9453c486c25b86dc7d814b3c02b5b2a68452) | `main` | `docs/UML/*` | Limpeza dos arquivos antigos de rascunho de UML. |
| 27 | 05/12 | [`0d16fad`](https://github.com/POO-EC-2026-2/grupo8/commit/0d16fada31b70d39bc354f74d5738ece0f3fece6) | `main` | `Comanda`, `Funcionario`, services e views | Correção de erros de compilação nos DAOs, modelos e services após juntar códigos do grupo. |
| 28 | 05/12 | [`2eda6b3`](https://github.com/POO-EC-2026-2/grupo8/commit/2eda6b3efa8eafcf301ea75b6126e1ce82cdeaca) | `main` | `ItemSolicitadoBebidaService`, `ItemSolicitadoService` | Retirada da divisão entre services separados de bebida e comida. |
| 29 | 05/12 | [`8a62e37`](https://github.com/POO-EC-2026-2/grupo8/commit/8a62e37d7a1b175e4c2a161856394a6a4488bac5) | `main` | `ItemSolicitado.java`, `ItemSolicitadoService.java` | Ajustes de métodos e tipos no service de itens solicitados. |
| 30 | 05/12 | [`9aa4f0d`](https://github.com/POO-EC-2026-2/grupo8/commit/9aa4f0d46a2039040c2155248446c504dfdbba5f) | `main` | `Atlas/src/main/resources/.../views/*.fxml` | Atualização das telas FXML dentro da pasta oficial de recursos do `Atlas`. |
| 31 | 05/12 | [`bff09e2`](https://github.com/POO-EC-2026-2/grupo8/commit/bff09e262059aef038bc3fa94192532c4c9eeebe) | `main` | `IMPORTANTE` | Criação do arquivo com os logins e senhas de Garçom, Gerente e Cozinha. |
| 32 | 05/12 | [`d2f1af5`](https://github.com/POO-EC-2026-2/grupo8/commit/d2f1af573ef04e10d6728945ab4e041566745d87) | `main` | `IMPORTANTE.md` | Renomeação do arquivo de credenciais para `.md`. |
| 33 | 05/12 | [`5ae9e62`](https://github.com/POO-EC-2026-2/grupo8/commit/5ae9e62f336f06fdbe00f2e6aa71662c598c4743) | `main` | `docs/Relatórios/Imagens/*.png` | Envio das capturas de tela usadas no relatório da Etapa 1. |
| 34 | 05/12 | [`44d420d`](https://github.com/POO-EC-2026-2/grupo8/commit/44d420df0ba0b56d9f481887324e4c73509986d6) | `main` | `docs/Relatórios/Relatório Individual - Rafael...` | Criação do meu relatório individual da Etapa 1. |
| 35 | 05/12 | [`f674073`](https://github.com/POO-EC-2026-2/grupo8/commit/f674073680e7403e4012979d1bd191d1b2d478bf) | `main` | `docs/Relatórios/Relatório Individual - Rafael...` | Pequena correção de texto no relatório da Etapa 1. |
| 36 | 05/12 | [`0b05c1b`](https://github.com/POO-EC-2026-2/grupo8/commit/0b05c1b4c39d4e31e9cc8a821a7c454a101aa018) | `main` | `docs/Relatórios/Relatório Individual - Rafael...md` | Adição da extensão `.md` ao arquivo do relatório. |
| 37 | 05/12 | [`f6be81f`](https://github.com/POO-EC-2026-2/grupo8/commit/f6be81fd2275e69f55a6ed7327029c4c2f950d31) | `main` | `docs/Relatórios/Relatório Individual - Rafael...md` | Ajustes de formatação no relatório da Etapa 1. |
| 38 | 05/12 | [`ccfe1f8`](https://github.com/POO-EC-2026-2/grupo8/commit/ccfe1f855c92b0e44a4c13a8670a6bb0c29e1263) | `main` | `docs/Relatórios/Relatório Individual - Rafael...md` | Correção dos links das imagens no relatório. |
| 39 | 05/12 | [`1bb9380`](https://github.com/POO-EC-2026-2/grupo8/commit/1bb93807d47c87f0030eb0c15984ccbb20f1ae8b) | `main` | `docs/Relatórios/Relatório Individual - Rafael...md` | Revisão do relatório individual. |
| 40 | 05/12 | [`69c0d5a`](https://github.com/POO-EC-2026-2/grupo8/commit/69c0d5a0ff1c8484f1809c6d60e1ad32a9069447) | `main` | `docs/Relatórios/Imagens/captura 1.png` | Renomeação da imagem `captura 1.png`. |
| 41 | 05/12 | [`4154ce4`](https://github.com/POO-EC-2026-2/grupo8/commit/4154ce4a90b1097d7f442a7fa482c26045230270) | `main` | `docs/Relatórios/Imagens/captura 2.png` | Renomeação da imagem `captura 2.png`. |
| 42 | 05/12 | [`263a7a5`](https://github.com/POO-EC-2026-2/grupo8/commit/263a7a5c544f212764bd9328a866898967c2105f) | `main` | `docs/Relatórios/Imagens/captura 3.png` | Renomeação da imagem `captura 3.png`. |
| 43 | 05/12 | [`9dccdc3`](https://github.com/POO-EC-2026-2/grupo8/commit/9dccdc3a0d17df3dc000bd2a569a7bb88ff2e8bf) | `main` | `docs/Relatórios/Relatório Individual - Rafael...md` | Atualização das referências às imagens renomeadas no relatório. |
| 44 | 05/12 | [`815118c`](https://github.com/POO-EC-2026-2/grupo8/commit/815118c06ca4f89a19248a89811d2fd10a5934bb) | `main` | `Interfaces/...` | Remoção da pasta `Interfaces/` solta na raiz, pois as telas já estavam dentro de `Atlas/`. |
| 45 | 10/12 | [`4a42072`](https://github.com/POO-EC-2026-2/grupo8/commit/4a42072682a75adc406cbe8fe0b6f91bfdf5b373) | `controllers-pither` | `Atlas/.../controllers/CardapioController.java` | Ajuste de método no `CardapioController` durante a revisão final da branch integrada. |
| 46 | 11/12 | [`75b9546`](https://github.com/POO-EC-2026-2/grupo8/commit/75b95467aad833923abfdd4f5991f939c1179b3e) | `controllers-pither` | `Atlas/src/main/java/com/ufg/atlas/Main.java` | Cadastro completo das bebidas iniciais no `Main.java` (refrigerantes, águas, sucos, cervejas e drinks). |
| 47 | 11/12 | [`2a713a6`](https://github.com/POO-EC-2026-2/grupo8/commit/2a713a6e4c17a7ad38a9a9b971923de0a74919cf) | `controllers-pither` | `Atlas/.../modelos/CategoriaBebida.java` | Adição da categoria `DRINK` no enum `CategoriaBebida`. |
| 48 | 11/12 | [`c5c5b33`](https://github.com/POO-EC-2026-2/grupo8/commit/c5c5b336947da16d9b55412d29a4c55eab1edbdc) | `controllers-pither` | `Atlas/.../modelos/CategoriaAlimento.java` | Adição das categorias `PASTAS`, `PIZZA`, `PETISCO`, `FRIOS` e `PRATOS` em `CategoriaAlimento`. |
| 49 | 11/12 | [`8daf139`](https://github.com/POO-EC-2026-2/grupo8/commit/8daf1399da93b1abbeb14715cecd64f34a6d17b2) | `controllers-pither` | `Atlas/.../modelos/CategoriaAlimento.java` | Adição da categoria `SOBREMESAS` em `CategoriaAlimento`. |
| 50 | 11/12 | [`4523283`](https://github.com/POO-EC-2026-2/grupo8/commit/4523283b286b3dfc36ed86eea3ad3be453ffad9c) | `controllers-pither` | `Atlas/.../modelos/CategoriaBebida.java` | Adição de `VINHO_BRANCO` e `VINHO_TINTO` em `CategoriaBebida`. |
| 51 | 11/12 | [`46c14fe`](https://github.com/POO-EC-2026-2/grupo8/commit/46c14fe0ca9f63901768896c0ff81691ba939cb5) | `controllers-pither` | `Atlas/src/main/java/com/ufg/atlas/Main.java` | Inclusão da carta de vinhos brancos e tintos na carga inicial do banco. |
| 52 | 11/12 | [`53faba5`](https://github.com/POO-EC-2026-2/grupo8/commit/53faba51770aec45bf77b9576ad2b4078b3a0f25) | `controllers-pither` | `Atlas/src/main/java/com/ufg/atlas/Main.java` | Cadastro completo dos pratos, massas, frios, petiscos, pizzas e sanduíches no `Main.java` e ajuste da abertura da tela de login. |

### 6.2. Pull Requests dos colegas que revisei e integrei na `main` (14 merges)

| # | Data | Commit | Pull Request | O que foi integrado |
| :-: | :---: | :---: | :---: | :--- |
| 53 | 23/11 | [`d9a1ed0`](https://github.com/POO-EC-2026-2/grupo8/commit/d9a1ed06c3bc5d37ee77a0124748801cb2e86aa1) | [PR #3](https://github.com/POO-EC-2026-2/grupo8/pull/3) (`uml-gabriel`) | Diagrama UML de pedidos e pagamento feito pelo Gabriel. |
| 54 | 23/11 | [`52f644d`](https://github.com/POO-EC-2026-2/grupo8/commit/52f644d562fd6ba91592836358709d4477ed2981) | [PR #2](https://github.com/POO-EC-2026-2/grupo8/pull/2) (`Umls`) | Consolidação dos diagramas UML iniciais do grupo. |
| 55 | 24/11 | [`5449272`](https://github.com/POO-EC-2026-2/grupo8/commit/5449272f46a5182297ff7479725a54a57d7d342d) | [PR #6](https://github.com/POO-EC-2026-2/grupo8/pull/6) (`interfaces_lucas`) | Primeira versão das telas JavaFX criadas pelo Lucas. |
| 56 | 24/11 | [`886145c`](https://github.com/POO-EC-2026-2/grupo8/commit/886145cf18c47f4aa08c6f33827ce81e70d6770a) | [PR #7](https://github.com/POO-EC-2026-2/grupo8/pull/7) (`interfaces_lucas`) | Atualização visual das telas JavaFX do Lucas. |
| 57 | 25/11 | [`c964930`](https://github.com/POO-EC-2026-2/grupo8/commit/c9649304791009b6c7179f0ba3107f6493121427) | [PR #8](https://github.com/POO-EC-2026-2/grupo8/pull/8) (`Backend-Exp-(Persistencia)`) | Anotações ORMLite e DAOs de comanda, garçom, item solicitado e mesa. |
| 58 | 25/11 | [`0b8da9d`](https://github.com/POO-EC-2026-2/grupo8/commit/0b8da9d27732d20fa7ee3957ffd809758d5f03d9) | [PR #11](https://github.com/POO-EC-2026-2/grupo8/pull/11) (`main`) | Alinhamento entre a `main` e a branch de back-end. |
| 59 | 25/11 | [`3f859bf`](https://github.com/POO-EC-2026-2/grupo8/commit/3f859bf767baaf54cea4b473bc85aa923a05a537) | [PR #12](https://github.com/POO-EC-2026-2/grupo8/pull/12) (`Backend-Exp`) | Classes `Funcionario`, `Gerente`, `NivelAcesso` e `ComandaService`. |
| 60 | 25/11 | [`0835468`](https://github.com/POO-EC-2026-2/grupo8/commit/0835468203613e9239098b3eb98cecd3427ff820) | [PR #14](https://github.com/POO-EC-2026-2/grupo8/pull/14) (`Backend-Gabriel`) | `FuncionarioDao`, `GerenteDao` e ajustes no `ComandaService`. |
| 61 | 25/11 | [`e25cd89`](https://github.com/POO-EC-2026-2/grupo8/commit/e25cd89974896c0039909a75bb5581b39df6eb30) | [PR #15](https://github.com/POO-EC-2026-2/grupo8/pull/15) (`Backend-Gabriel`) | Entrada do `MesaService` e `CardapioService` na `main`. |
| 62 | 30/11 | [`fa5afae`](https://github.com/POO-EC-2026-2/grupo8/commit/fa5afaec04766c6564a17e8a9c5bc9fc58d218a6) | [PR #16](https://github.com/POO-EC-2026-2/grupo8/pull/16) (`interfaces_lucas`) | Interfaces das telas do Gerente. |
| 63 | 30/11 | [`d6072e2`](https://github.com/POO-EC-2026-2/grupo8/commit/d6072e2a6fa4933324a5477070e97db50a916e03) | [PR #20](https://github.com/POO-EC-2026-2/grupo8/pull/20) (`Feature-Joao`) | Tela/serviço de login e interface da cozinha feitos pelo João Gabriel. |
| 64 | 05/12 | [`915fb52`](https://github.com/POO-EC-2026-2/grupo8/commit/915fb524ae7a99923f8b5d0da75cf5b2d7152e3a) | [PR #22](https://github.com/POO-EC-2026-2/grupo8/pull/22) (`Integracao`) | Atualização da `main` com a branch `Integracao`. |
| 65 | 05/12 | [`f8225c7`](https://github.com/POO-EC-2026-2/grupo8/commit/f8225c7f7c92a2ae2d9b81461174882ef8ed2811) | [PR #26](https://github.com/POO-EC-2026-2/grupo8/pull/26) (`Feature-Gabriel`) | Ajustes dos modelos na pasta `Atlas/` vindos da `Feature-Gabriel`. |
| 66 | 05/12 | [`058f7b1`](https://github.com/POO-EC-2026-2/grupo8/commit/058f7b1482047ef0db9eb08d8d59a4a1241c73bc) | [PR #28](https://github.com/POO-EC-2026-2/grupo8/pull/28) (`controllers-pither`) | Integração dos controllers do Pither com as telas e o banco de dados. |

---

## 7. Considerações finais

Trabalhar como líder no **ATLAS** foi uma experiência muito boa para entender na prática como um projeto Java cresce quando várias pessoas mexem no código ao mesmo tempo. Usar ferramentas como **Maven, ORMLite, SQLite, JavaFX e IntelliJ** me ajudou a sair de exercícios isolados e enxergar como as camadas (`modelos`, `dao`, `services` e `controllers`) precisam estar bem definidas para a equipe conseguir trabalhar em paralelo sem um travar o outro.

No fim, conseguimos cumprir inclusive o que tínhamos planejado melhorar depois da primeira entrega — como ampliar as categorias de alimentos e bebidas, montar um cardápio completo e deixar todas as telas conversando com o banco de dados — entregando um protótipo funcional do começo ao fim.
