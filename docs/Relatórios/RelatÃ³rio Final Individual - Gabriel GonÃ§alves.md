# Relatório Final Individual — Gabriel Gonçalves de Oliveira

**Grupo 8 · Projeto ATLAS** (`com.ufg.atlas`)  
**Autor no GitHub:** `gbril1000` ([perfil](https://github.com/gbril1000))  
**Repositório Oficial:** https://github.com/POO-EC-2026-2/grupo8  
**Meus commits no projeto:** [branch `main` (35 commits)](https://github.com/POO-EC-2026-2/grupo8/commits/main?author=gbril1000) · [branch integrada `controllers-pither` (93 commits)](https://github.com/POO-EC-2026-2/grupo8/commits/controllers-pither?author=gbril1000) · [branch `Backend-Gabriel` (2 commits)](https://github.com/POO-EC-2026-2/grupo8/commits/Backend-Gabriel?author=gbril1000)

---

## 1. Meu papel e o que fiz no projeto

No grupo, fiquei responsável pelo **back-end, pelas regras de negócio e pelo controle de acesso** do sistema **ATLAS**, além de ajudar na modelagem das classes, na documentação em UML e na integração final com os controllers JavaFX.

Na prática, cuidei da parte que faz o restaurante funcionar por trás das telas:
1. **Modelos e níveis de acesso (`modelos`):** criei a classe base abstrata `Funcionario`, o `Gerente` e o enum `NivelAcesso` (`NIVEL_0` a `NIVEL_3`) para garantir que cada cargo só execute o que cabe à sua função. Também revisei as principais classes do restaurante (`Comanda`, `Mesa`, `ItemSolicitado`, `Produto`, `Alimento`, `Bebida`, `PedidoCozinha`, `Cozinha` e `Restaurante`) para que conversassem sem erros com o banco e com as telas.
2. **Persistência no banco (`dao` + ORMLite/SQLite):** preparei `Comanda`, `Garcom`, `ItemSolicitado` e `Mesa` com as anotações do ORMLite e escrevi os DAOs de comanda, garçom, item solicitado, mesa, funcionário e gerente.
3. **Serviços principais (`services`):** escrevi os serviços centrais do salão e da gerência — **`ComandaService`**, **`MesaService`** e **`CardapioService`**. Também cheguei a criar `ItemSolicitadoComidaService`, `ItemSolicitadoBebidaService` e `CozinhaService`, mas durante a integração decidimos descartar a ideia de separar comida e bebida em dois services e usar apenas um serviço unificado, o `PedidoService`, que foi feito pelo colega João Gabriel.
4. **Diagramas UML das 5 camadas (`Diagramas-UML/` e `AtlasClassDiagram.md`):** além do meu diagrama inicial de pedidos e pagamento, na reta final montei os 5 diagramas de classes em PlantUML cobrindo todas as camadas da versão final (`Models`, `DataBase`, `DAO`, `Service` e `Controller`).
5. **Integração final e padronização para português (09/12 e 10/12):** ajustei a checagem de `NivelAcesso` nos controllers Desktop e Mobile e padronizei os nomes de métodos em português em modelos, nos 8 DAOs, nos services e nos controllers.

---

## 2. Organização dos caminhos e branches dos meus 95 commits

Na correção do primeiro relatório, um ponto importante levantado foi deixar claro **em qual pasta e branch cada grupo de commits está**, já que o projeto mudou de estrutura no meio do semestre.

Ao todo, fiz **95 commits** no repositório oficial `POO-EC-2026-2/grupo8` (**+4.376 linhas adicionadas** e **-691 removidas**). Todos os links deste relatório apontam direto para o repositório oficial do grupo, divididos nestas três etapas do projeto:

| Pasta / Estrutura no Repositório | Período | Quantidade | Onde estão hoje | O que representam |
| :--- | :---: | :---: | :--- | :--- |
| **1. Raiz (`UML-ATIVIDADE-GABRIEL`)** | 23/11/2026 | **1 commit** | `main` e `controllers-pither` (PR #3) | Meu primeiro diagrama UML, mostrando o fluxo de pedido e pagamento. |
| **2. Estrutura antiga (`Restaurant-system-POOWork-traducao-pt-br/.../com/poo`)** | 24/11 a 05/12/2026 | **21 commits** | **19** na `main` e `controllers-pither` (PRs #8, #12, #14 e #15); **2** (`d87cc14`, `cc8d06c`) apenas na branch antiga `Backend-Gabriel` | Onde montei primeiro o mapeamento ORMLite, os 6 DAOs, `Funcionario`/`Gerente`/`NivelAcesso` e os serviços `ComandaService`, `MesaService` e `CardapioService`, antes da mudança de pasta. |
| **3. Estrutura final (`Atlas/.../com/ufg/atlas` e `Diagramas-UML/`)** | 05/12 a 10/12/2026 | **73 commits** | **15** já na `main` (PR #26) e todos os **73** na branch integrada `controllers-pither` | Código da versão final do sistema: revisão das 12 classes de modelo, diagramas PlantUML das 5 camadas, ajustes de permissão nas telas e padronização dos métodos em português. |
| **Total geral (`gbril1000`)** | **23/11 a 10/12** | **95 commits** | **35 na `main` · 93 na `controllers-pither` · 2 na `Backend-Gabriel`** | Tudo o que estava pendente de migração no primeiro relatório foi levado para `Atlas/` e integrado às telas e ao banco. |

*(Detalhe do histórico de 25/11: quando estávamos alinhando as branches `Backend-Gabriel` e `Backend-Exp` nos PRs #14 e #15, dois ajustes acabaram entrando espelhados nas duas branches antes do merge: `195573d`/`4249278` no `ComandaService` e `b1bf300`/`28bd6bd` no `MesaService`. Deixei isso indicado na lista final).*

---

## 3. Principais commits e entregas por frente de trabalho

### 3.1. Os 4 principais commits do meu trabalho

Estes quatro commits são a base do que construí e continuam rodando como núcleo das regras do **ATLAS** na versão final:

1. **[`1a4dc6d` — `NivelAcesso` e `Gerente`](https://github.com/POO-EC-2026-2/grupo8/commit/1a4dc6d278f4b5fa33796523a1edd8cfd9edfad9)** *(junto com a classe abstrata `Funcionario` em [`4c9e35f`](https://github.com/POO-EC-2026-2/grupo8/commit/4c9e35fee42bb609d5666042c80e24930276b7f0))*: Criou a regra única de permissões de todo o sistema (`NIVEL_0` sem acesso, `NIVEL_1` consulta/cozinha, `NIVEL_2` atendimento/garçom e `NIVEL_3` gerência). Graças a isso, todos os services e telas seguem a mesma lógica para saber quem pode fazer cada ação.
2. **[`1dccf84` — `ComandaService`](https://github.com/POO-EC-2026-2/grupo8/commit/1dccf848277a8193c6534758d14667bb0f3e8c03)** *(ajustado em [`4249278`](https://github.com/POO-EC-2026-2/grupo8/commit/4249278569b7d38bfecbe8b7bfeee301d187f7dd) e atualizado na versão final em [`94f4634`](https://github.com/POO-EC-2026-2/grupo8/commit/94f46340bfb8bc915d50c3734cab8d8c547f8002))*: É o coração do atendimento. Abre a comanda (já marcando a mesa como ocupada e impedindo abrir duas comandas na mesma mesa), adiciona itens, pede pré-conta (`PAGAMENTO_PENDENTE`), aplica desconto percentual (só `NIVEL_3`), calcula o total e fecha a conta liberando a mesa de volta para `LIVRE`.
3. **[`b1bf300` — `MesaService`](https://github.com/POO-EC-2026-2/grupo8/commit/b1bf300b58c3c4aeeb8aa25e922d88c21c040fe6)** *(integrado na versão final em [`0d1603d`](https://github.com/POO-EC-2026-2/grupo8/commit/0d1603d56a04e0687604bdb36ccfb51d2767841f) e [`d06ffff`](https://github.com/POO-EC-2026-2/grupo8/commit/d06ffff9b7e358d763ad273a917bddfe313af2db))*: Cuida do cadastro, busca e mudança de estado das mesas (`LIVRE`, `OCUPADA`, `INDISPONIVEL`) e de sua localização (`INTERNA`, `EXTERNA`, `EMPORIO`). Garante regras importantes, como impedir que alguém exclua ou indisponibilize uma mesa que está ocupada.
4. **[`1b2d7c1` — `CardapioService`](https://github.com/POO-EC-2026-2/grupo8/commit/1b2d7c1fc9e6b3fae8c76d45878ceb7b691cdd72)** *(atualizado na versão final em [`f0881d6`](https://github.com/POO-EC-2026-2/grupo8/commit/f0881d613bafe29e8cac0ec19d4b0761bb00f3e0), [`0a70b38`](https://github.com/POO-EC-2026-2/grupo8/commit/0a70b3896659509ec683ac54d4a891628d262ab4) e [`e05398f`](https://github.com/POO-EC-2026-2/grupo8/commit/e05398f0dd650c3c01f132a24c66f8e3876418cd))*: Junta comidas e bebidas a partir de `AlimentoDao` e `BebidaDao` para montar o cardápio completo (`NIVEL_1`), buscar itens por nome ou ID na hora de lançar pedidos (`NIVEL_2`) e permitir cadastrar ou remover produtos apenas para o gerente (`NIVEL_3`).

### 3.2. O que mais desenvolvi nas outras frentes

* **Persistência ORMLite e DAOs (24/11 e 25/11):** Mapeei `Comanda`, `Garcom`, `ItemSolicitado` (ligando cada item à sua comanda) e `Mesa` para o banco ([`4514bff`](https://github.com/POO-EC-2026-2/grupo8/commit/4514bffcaacb8c0d4267e8d9d31fc1679d265c11), [`a3e267e`](https://github.com/POO-EC-2026-2/grupo8/commit/a3e267e746032375ffda1c0f506097e74a820fb8), [`0105313`](https://github.com/POO-EC-2026-2/grupo8/commit/010531313c14d2def8a1f7c4a6a7ef4944b5ad3f), [`2a53274`](https://github.com/POO-EC-2026-2/grupo8/commit/2a5327412c4a34bca7b30bb087dbe103dd4ad9dc)) e criei `ComandaDao`, `GarcomDao`, `ItemSolicitadoDao`, `MesaDao`, `FuncionarioDao` e `GerenteDao` ([`f3e1bee`](https://github.com/POO-EC-2026-2/grupo8/commit/f3e1bee725a4832bf3373550514a9458f9855f58), [`e70d301`](https://github.com/POO-EC-2026-2/grupo8/commit/e70d301aa86579d5ca700557cc3f86c571a85172), [`79d2bef`](https://github.com/POO-EC-2026-2/grupo8/commit/79d2befb9f5c56f89cf1deff553f888c241617f1), [`6c8dffd`](https://github.com/POO-EC-2026-2/grupo8/commit/6c8dffd874a97fba31ea510c1f933a9a155bd06f)). Também adaptei `Garcom`, `Comanda` e `Restaurante` para usarem herança a partir de `Funcionario` ([`572a3ec`](https://github.com/POO-EC-2026-2/grupo8/commit/572a3ec), [`1b9080c`](https://github.com/POO-EC-2026-2/grupo8/commit/1b9080c), [`cab622b`](https://github.com/POO-EC-2026-2/grupo8/commit/cab622b)).
* **Revisão dos modelos em `Atlas/` e decisão sobre `ItemSolicitadoComidaService` / `ItemSolicitadoBebidaService` (05/12):** Adaptei 12 classes de `com.ufg.atlas.modelos` para evitar erros de lista nula, validar dados nos construtores e expor o que os controllers precisavam ([`8432a7b`](https://github.com/POO-EC-2026-2/grupo8/commit/8432a7bda2ef06dcee046f0bf3f4bb032f5f9467) até [`4a21a12`](https://github.com/POO-EC-2026-2/grupo8/commit/4a21a1239218732360db965e6b9e2ed4cd33bc3e)). Nesse mesmo dia enviei `ItemSolicitadoBebidaService` ([`ec7acd4`](https://github.com/POO-EC-2026-2/grupo8/commit/ec7acd41ff10ce427d77d995f0439473fccbc44a)), `ItemSolicitadoComidaService` ([`39e015c`](https://github.com/POO-EC-2026-2/grupo8/commit/39e015c712dcfe1eb08d585e788dad60f5246178)) e `CozinhaService` ([`6238b4c`](https://github.com/POO-EC-2026-2/grupo8/commit/6238b4cd85311d4855006b946dcadb2348186c7d)). Como boa parte da lógica acabava se repetindo entre comida e bebida, **o grupo decidiu descartar a divisão em dois services** e manter um único service para cuidar dos pedidos da cozinha: o **`PedidoService`**, que não foi feito por mim, e sim pelo **João Gabriel** (nele fiz apenas pequenos ajustes depois, nos commits [`74cd526`](https://github.com/POO-EC-2026-2/grupo8/commit/74cd52666cfeb3bc9584c942404a57f5dc9cd1ba) e [`8856f87`](https://github.com/POO-EC-2026-2/grupo8/commit/8856f87952ba1d7f4af80c58e513ab1701c4e18d)).
* **Documentação arquitetural e diagramas UML (09/12):** Criei os 5 diagramas completos em PlantUML (+1.411 linhas nos arquivos `.puml`, além das imagens `.png` na pasta `Diagramas-UML/`, commit [`c508d61`](https://github.com/POO-EC-2026-2/grupo8/commit/c508d61bfa31729126c0d467f1c29b1629930f02)) e o arquivo `AtlasClassDiagram.md` ([`77b9996`](https://github.com/POO-EC-2026-2/grupo8/commit/77b9996bceb181fdf8d4e955047980589e943324)) explicando cada camada.
* **Ajuste de permissões nos controllers e padronização em português (09/12 e 10/12):** Em 09/12, corrigi `CardapioController` e `MesaMobileController` ([`092ff9b`](https://github.com/POO-EC-2026-2/grupo8/commit/092ff9be1540dc8d93183ed789881eb9373b97ee) e [`4df4cd9`](https://github.com/POO-EC-2026-2/grupo8/commit/4df4cd98588fdd3ac2361546e73fb69164177115)), trocando `instanceof Garcom` pela checagem de `NivelAcesso >= NIVEL_2`, para que o gerente também conseguisse abrir mesa/comanda nas telas. Já em 10/12 (**45 commits**, de [`2b1e17a`](https://github.com/POO-EC-2026-2/grupo8/commit/2b1e17a829cf8cbf4e04c97d13a4ff630831c25e) a [`f0b5977`](https://github.com/POO-EC-2026-2/grupo8/commit/f0b5977a632b40927220b9e15679fc883f0ff833)), padronizei os métodos que ainda estavam misturando inglês e português em todo o projeto (modelos, 8 DAOs, 6 services, 15 controllers, `Main` e `Testes`), unificando em `obter*`, `definir*`, `criar`, `atualizar`, `deletar` e `ListarTodos`.

---

## 4. Testes e validação das regras dos serviços

No primeiro relatório eu havia comentado que ainda faltava rodar testes focados nos serviços e nas regras de acesso. Para fechar essa pendência e atender à avaliação, os serviços finais de `com.ufg.atlas.services` foram compilados e executados sobre um banco **SQLite em memória com ORMLite**, criando as 7 tabelas reais do sistema e validando **17 cenários seguidos**:

| # | O que foi testado | Regra verificada na execução | Resultado |
| :-: | :--- | :--- | :---: |
| 1 | `AutenticacaoService` + `FuncionarioDao` | Cadastro e login com hash PBKDF2 das contas de Cozinha (`NIVEL_1`), Garçom (`NIVEL_2`) e Gerente (`NIVEL_3`) | **Passou** |
| 2 | `FuncionarioService` | Contagem correta dos 3 funcionários logados ao consultar com perfil Gerente | **Passou** |
| 3 | `MesaService` (permissão) | Garçom (`NIVEL_2`) bloqueado com `SecurityException` ao tentar cadastrar nova mesa | **Passou** |
| 4 | `CardapioService` (permissão) | Garçom (`NIVEL_2`) bloqueado com `SecurityException` ao tentar cadastrar produto no cardápio | **Passou** |
| 5 | `FuncionarioService` (permissão) | Garçom (`NIVEL_2`) bloqueado com `SecurityException` ao tentar abrir o quadro de funcionários | **Passou** |
| 6 | `CardapioService` + DAOs | Gerente cadastra comida e bebida com sucesso; Cozinha (`NIVEL_1`) consegue listar o cardápio completo | **Passou** |
| 7 | `ComandaService` (permissão) | Cozinha (`NIVEL_1`) bloqueada com `SecurityException` ao tentar abrir uma comanda | **Passou** |
| 8 | `ComandaService` + `MesaService` | Garçom abre comanda na Mesa 1 e o status da mesa no banco muda na hora para `OCUPADA` | **Passou** |
| 9 | `MesaService` (estado da mesa) | Mesmo o Gerente é impedido (`IllegalStateException`) de excluir a Mesa 1 enquanto ela está `OCUPADA` | **Passou** |
| 10 | `ComandaService` + `ItemSolicitadoDao` | Adição de 2 hambúrgueres (R\$ 35,00) + 1 suco (R\$ 15,00) calcula o subtotal certinho (`R$ 85,00`) | **Passou** |
| 11 | `PedidoService` *(feito pelo João Gabriel)* | Envio da comanda para a cozinha faz o pedido aparecer na fila de `buscarPedidosRecentes()` | **Passou** |
| 12 | `PedidoService` *(feito pelo João Gabriel)* | Mudança de status na cozinha funciona em ordem: `PEDIDO` → `EM_PRODUCAO` → `PRONTO` | **Passou** |
| 13 | `ComandaService` (pré-conta) | Garçom solicita pré-conta e o status da comanda muda para `PAGAMENTO_PENDENTE` | **Passou** |
| 14 | `ComandaService` (desconto) | Garçom é bloqueado ao tentar dar desconto; Gerente aplica 10% e o total cai para `R$ 76,50` | **Passou** |
| 15 | `ComandaService` (fechamento) | Garçom é bloqueado com `SecurityException` ao tentar fechar a comanda | **Passou** |
| 16 | `ComandaService` (exclusão) | Sistema impede (`IllegalStateException`) excluir comanda que ainda não foi fechada | **Passou** |
| 17 | `ComandaService` + `MesaDao` | Gerente fecha a comanda (`FECHADA`) e a Mesa 1 volta automaticamente para `LIVRE` no banco | **Passou** |

*(Aprendizado importante da integração de 10/12: quando traduzi os nomes de métodos nos controllers, acabei renomeando também o `initialize()` para `inicializar()`, mas o JavaFX procura exatamente o nome `initialize` ao carregar o FXML — o que logo identificamos e ajustamos na integração da tela da cozinha. Foi um ótimo aprendizado sobre métodos próprios de frameworks).*

---

## 5. Lista completa dos meus 95 commits

* **Resumo por dia:** `23/11` (1 commit) · `24/11` (6 commits) · `25/11` (13 commits) · `05/12` (17 commits) · `09/12` (13 commits) · `10/12` (45 commits).

### Fase 1 — UML inicial, ORMLite, DAOs, níveis de acesso e primeiros services (23/11 a 25/11/2026)

| # | Data | Commit | Branch | Arquivos | O que foi feito |
| :-: | :---: | :---: | :---: | :--- | :--- |
| 01 | 23/11 | [`c855db3`](https://github.com/POO-EC-2026-2/grupo8/commit/c855db379ad997cd5d170ec1f3e792837c9e6295) | `main` (PR #3) | `UML-ATIVIDADE-GABRIEL` | Diagrama UML inicial do fluxo de pedidos e pagamento. |
| 02 | 24/11 | [`4514bff`](https://github.com/POO-EC-2026-2/grupo8/commit/4514bffcaacb8c0d4267e8d9d31fc1679d265c11) | `main` (PR #8) | `.../com/poo/modelos/Comanda.java` | Anotações do ORMLite nos campos e chaves estrangeiras de `Comanda`. |
| 03 | 24/11 | [`a3e267e`](https://github.com/POO-EC-2026-2/grupo8/commit/a3e267e746032375ffda1c0f506097e74a820fb8) | `main` (PR #8) | `.../com/poo/modelos/Garcom.java` | Anotações de banco de dados na classe `Garcom`. |
| 04 | 24/11 | [`0105313`](https://github.com/POO-EC-2026-2/grupo8/commit/010531313c14d2def8a1f7c4a6a7ef4944b5ad3f) | `main` (PR #8) | `.../com/poo/modelos/ItemSolicitado.java` | Mapeamento ORMLite em `ItemSolicitado` guardando a referência da `Comanda`. |
| 05 | 24/11 | [`2a53274`](https://github.com/POO-EC-2026-2/grupo8/commit/2a5327412c4a34bca7b30bb087dbe103dd4ad9dc) | `main` (PR #8) | `.../com/poo/modelos/Mesa.java` | Anotações ORMLite na classe `Mesa`. |
| 06 | 24/11 | [`f3e1bee`](https://github.com/POO-EC-2026-2/grupo8/commit/f3e1bee725a4832bf3373550514a9458f9855f58) | `main` (PR #8) | `.../com/poo/dao/ComandaDao.java` | Criação do `ComandaDao` com CRUD completo. |
| 07 | 24/11 | [`e70d301`](https://github.com/POO-EC-2026-2/grupo8/commit/e70d301aa86579d5ca700557cc3f86c571a85172) | `main` (PR #8) | `.../com/poo/dao/{GarcomDao,ItemSolicitadoDao,MesaDao}.java` | Criação dos DAOs de garçom, item solicitado e mesa. |
| 08 | 25/11 | [`4c9e35f`](https://github.com/POO-EC-2026-2/grupo8/commit/4c9e35fee42bb609d5666042c80e24930276b7f0) | `main` (PR #12) | `.../com/poo/modelos/Funcionario.java` | Criação da classe abstrata `Funcionario` com `id`, `nome` e `nivel`. |
| 09 | 25/11 | [`572a3ec`](https://github.com/POO-EC-2026-2/grupo8/commit/572a3ecf3a95688b0c07ab51d35a924c58ec1d3e) | `main` (PR #12) | `.../com/poo/modelos/Restaurante.java` | Adaptação de `Restaurante` para usar `Funcionario` em vez de apenas `Garcom`. |
| 10 | 25/11 | [`1a4dc6d`](https://github.com/POO-EC-2026-2/grupo8/commit/1a4dc6d278f4b5fa33796523a1edd8cfd9edfad9) | `main` (PR #12) | `.../com/poo/modelos/{Gerente,NivelAcesso}.java` | Criação da classe `Gerente` e do enum `NivelAcesso` (`NIVEL_0` a `NIVEL_3`). |
| 11 | 25/11 | [`1b9080c`](https://github.com/POO-EC-2026-2/grupo8/commit/1b9080c2b883f304f4b424b685ea713324c208b0) | `main` (PR #12) | `.../com/poo/modelos/Garcom.java` | Refatoração de `Garcom` para herdar de `Funcionario` (`NIVEL_2`). |
| 12 | 25/11 | [`cab622b`](https://github.com/POO-EC-2026-2/grupo8/commit/cab622b4061b90ca7de490cf8ef017bf7e16695b) | `main` (PR #12) | `.../com/poo/modelos/Comanda.java` | Ajuste em `Comanda` para receber `Funcionario` e exigir `NIVEL_2` ou superior. |
| 13 | 25/11 | [`1dccf84`](https://github.com/POO-EC-2026-2/grupo8/commit/1dccf848277a8193c6534758d14667bb0f3e8c03) | `main` (PR #12) | `.../com/poo/services/ComandaService.java` | Criação do `ComandaService` (316 linhas) com abertura, itens, total e fechamento. |
| 14 | 25/11 | [`195573d`](https://github.com/POO-EC-2026-2/grupo8/commit/195573d558f14ca258d32fc29aeacf4d203158b3) | `main` (PR #12) | `.../com/poo/services/ComandaService.java` | Simplificação dos métodos de validação de nível dentro do `ComandaService`. |
| 15 | 25/11 | [`4249278`](https://github.com/POO-EC-2026-2/grupo8/commit/4249278569b7d38bfecbe8b7bfeee301d187f7dd) | `main` (PR #14) | `.../com/poo/services/ComandaService.java` | Mesmo ajuste de validação aplicado na sincronização da branch `Backend-Gabriel`. |
| 16 | 25/11 | [`79d2bef`](https://github.com/POO-EC-2026-2/grupo8/commit/79d2befb9f5c56f89cf1deff553f888c241617f1) | `main` (PR #14) | `.../com/poo/dao/FuncionarioDao.java` | Criação do `FuncionarioDao`. |
| 17 | 25/11 | [`6c8dffd`](https://github.com/POO-EC-2026-2/grupo8/commit/6c8dffd874a97fba31ea510c1f933a9a155bd06f) | `main` (PR #14) | `.../com/poo/dao/GerenteDao.java` | Criação do `GerenteDao`. |
| 18 | 25/11 | [`b1bf300`](https://github.com/POO-EC-2026-2/grupo8/commit/b1bf300b58c3c4aeeb8aa25e922d88c21c040fe6) | `main` (PR #15) | `.../com/poo/services/MesaService.java` | Criação do `MesaService` (220 linhas) controlando status e impedindo excluir mesa ocupada. |
| 19 | 25/11 | [`28bd6bd`](https://github.com/POO-EC-2026-2/grupo8/commit/28bd6bd70fa89ee953aac714e48a19bc899a8ccf) | `main` (PR #15) | `.../com/poo/services/MesaService.java` | Commit espelhado do `MesaService` ao alinhar a branch `Backend-Gabriel`. |
| 20 | 25/11 | [`1b2d7c1`](https://github.com/POO-EC-2026-2/grupo8/commit/1b2d7c1fc9e6b3fae8c76d45878ceb7b691cdd72) | `main` (PR #15) | `.../com/poo/services/CardapioService.java` | Criação do `CardapioService` (204 linhas) integrando comidas, bebidas e permissões do gerente. |

### Fase 2 — Revisão dos modelos na estrutura `Atlas/` e proposta inicial de services de pedidos (05/12/2026)

| # | Data | Commit | Branch | Arquivos | O que foi feito |
| :-: | :---: | :---: | :---: | :--- | :--- |
| 21 | 05/12 | [`d87cc14`](https://github.com/POO-EC-2026-2/grupo8/commit/d87cc14f3dc9ceb63c94ef38cee5c8ffe1d4b8ca) | `Backend-Gabriel` *(fora da `main`)* | `.../com/poo/modelos/ItemSolicitado.java` | Tentativa inicial de atualizar o pacote de `ItemSolicitado` na branch antiga antes de abrir a `Feature-Gabriel`. |
| 22 | 05/12 | [`cc8d06c`](https://github.com/POO-EC-2026-2/grupo8/commit/cc8d06c6dfefb551ce66e967e9fd3b02b668812e) | `Backend-Gabriel` *(fora da `main`)* | `.../com/poo/modelos/Mesa.java` | Tentativa inicial de atualizar `Mesa` na branch antiga `Backend-Gabriel`. |
| 23 | 05/12 | [`8432a7b`](https://github.com/POO-EC-2026-2/grupo8/commit/8432a7bda2ef06dcee046f0bf3f4bb032f5f9467) | `main` (PR #26) | `Atlas/.../modelos/ItemSolicitado.java` | Revisão de `ItemSolicitado` na pasta `Atlas/` com validações e vínculo com `Comanda`. |
| 24 | 05/12 | [`271fc5c`](https://github.com/POO-EC-2026-2/grupo8/commit/271fc5c93fa79277c0fe0b1dedffc4b7507fb5d5) | `main` (PR #26) | `Atlas/.../modelos/Comanda.java` | Ajuste em `Comanda` para não quebrar com lista de itens vazia e calcular o total com segurança. |
| 25 | 05/12 | [`9b5270b`](https://github.com/POO-EC-2026-2/grupo8/commit/9b5270b493c5e51744b067a0e7cad45e8f8f4750) | `main` (PR #26) | `Atlas/.../modelos/Mesa.java` | Revisão de `Mesa` com construtor vazio para o ORMLite e validação de número/status. |
| 26 | 05/12 | [`374bd0f`](https://github.com/POO-EC-2026-2/grupo8/commit/374bd0fc8d0214b4342b00aeb329c3fdd2853ce0) | `main` (PR #26) | `Atlas/.../modelos/PedidoCozinha.java` | Inclusão de status próprio e melhoria no controle de itens em `PedidoCozinha`. |
| 27 | 05/12 | [`5d6a40f`](https://github.com/POO-EC-2026-2/grupo8/commit/5d6a40ff6a1e327a58d559837e634921e00df1eb) | `main` (PR #26) | `Atlas/.../modelos/Cozinha.java` | Melhorias nos métodos `adicionarPedido` e `removerPedido` da `Cozinha`. |
| 28 | 05/12 | [`aedb3e8`](https://github.com/POO-EC-2026-2/grupo8/commit/aedb3e864d32e4312fe8683eab0e0d5fe0f66727) | `main` (PR #26) | `Atlas/.../modelos/Funcionario.java` | Validação de nome e nível e ajuste de construtores em `Funcionario`. |
| 29 | 05/12 | [`1909357`](https://github.com/POO-EC-2026-2/grupo8/commit/190935706796a2900fbbb7d4316e1aa020ccd39a) | `main` (PR #26) | `Atlas/.../modelos/Garcom.java` | Ajuste dos construtores de `Garcom` com `NivelAcesso`. |
| 30 | 05/12 | [`9a0a798`](https://github.com/POO-EC-2026-2/grupo8/commit/9a0a798663bebdb644a9772af803b6efca2b1faf) | `main` (PR #26) | `Atlas/.../modelos/Gerente.java` | Ajuste dos construtores de `Gerente` fixando `NIVEL_3`. |
| 31 | 05/12 | [`ec7acd4`](https://github.com/POO-EC-2026-2/grupo8/commit/ec7acd41ff10ce427d77d995f0439473fccbc44a) | `main` (PR #26) | `Atlas/.../services/ItemSolicitadoBebidaService.java` | Criação do `ItemSolicitadoBebidaService` *(ideia de separar em dois services foi descartada depois; usamos o `PedidoService` único do João Gabriel)*. |
| 32 | 05/12 | [`39e015c`](https://github.com/POO-EC-2026-2/grupo8/commit/39e015c712dcfe1eb08d585e788dad60f5246178) | `main` (PR #26) | `Atlas/.../services/ItemSolicitadoComidaService.java` | Criação do `ItemSolicitadoComidaService` *(descartado pelo mesmo motivo, ficando apenas o `PedidoService` feito pelo João Gabriel)*. |
| 33 | 05/12 | [`6238b4c`](https://github.com/POO-EC-2026-2/grupo8/commit/6238b4cd85311d4855006b946dcadb2348186c7d) | `main` (PR #26) | `Atlas/.../services/CozinhaService.java` | Criação do `CozinhaService` em memória *(substituído na versão integrada pelo `PedidoService` com banco do João Gabriel)*. |
| 34 | 05/12 | [`cea45b0`](https://github.com/POO-EC-2026-2/grupo8/commit/cea45b0dc7bb499300b0ab108e06b72b896f3999) | `main` (PR #26) | `Atlas/.../modelos/Produto.java` | Ajuste de construtores e validações em `Produto`. |
| 35 | 05/12 | [`a8b8f45`](https://github.com/POO-EC-2026-2/grupo8/commit/a8b8f45c32790c15646d7de7674e24d3523fbc96) | `main` (PR #26) | `Atlas/.../modelos/Alimento.java` | Novos construtores e métodos de acesso em `Alimento`. |
| 36 | 05/12 | [`9db376d`](https://github.com/POO-EC-2026-2/grupo8/commit/9db376dbbe9000c64a5c31f696e2697b123fb8fc) | `main` (PR #26) | `Atlas/.../modelos/Bebida.java` | Novos construtores e métodos de acesso em `Bebida`. |
| 37 | 05/12 | [`4a21a12`](https://github.com/POO-EC-2026-2/grupo8/commit/4a21a1239218732360db965e6b9e2ed4cd33bc3e) | `main` (PR #26) | `Atlas/.../modelos/Restaurante.java` | Adição de métodos para acessar cozinha, mesas, funcionários e comandas em `Restaurante`. |

### Fase 3 — Diagramas UML das 5 camadas e ajuste de `NivelAcesso` nas telas (09/12/2026)

| # | Data | Commit | Branch | Arquivos | O que foi feito |
| :-: | :---: | :---: | :---: | :--- | :--- |
| 38 | 09/12 | [`d73195a`](https://github.com/POO-EC-2026-2/grupo8/commit/d73195a77d90f7cf4aac3d4794bf9b36965f58f0) | `controllers-pither`, `Feature-Joao` | `Imagens/*_UML.png` | Primeiro envio das 5 imagens dos diagramas UML na pasta `Imagens/`. |
| 39 | 09/12 | [`43a7d6f`](https://github.com/POO-EC-2026-2/grupo8/commit/43a7d6f99df70a82455fb36d4d04dc154fdede3d) | `controllers-pither`, `Feature-Joao` | `Imagens/Service_UML.png` | Remoção da imagem de `Imagens/` para mover tudo para `Diagramas-UML/`. |
| 40 | 09/12 | [`327f117`](https://github.com/POO-EC-2026-2/grupo8/commit/327f1176aa4c49325f38218e3e8b78684241441a) | `controllers-pither`, `Feature-Joao` | `Imagens/Models_UML.png` | Remoção de `Models_UML.png` da pasta provisória. |
| 41 | 09/12 | [`8354d0b`](https://github.com/POO-EC-2026-2/grupo8/commit/8354d0b9a81eaf2ad6ff5f75a03e79207fad723d) | `controllers-pither`, `Feature-Joao` | `Imagens/DataBase_UML.png` | Remoção de `DataBase_UML.png` da pasta provisória. |
| 42 | 09/12 | [`9fdedd8`](https://github.com/POO-EC-2026-2/grupo8/commit/9fdedd8d59940474f633eaf0e4e244dc98080bec) | `controllers-pither`, `Feature-Joao` | `Imagens/DAO_UML.png` | Remoção de `DAO_UML.png` da pasta provisória. |
| 43 | 09/12 | [`db675c4`](https://github.com/POO-EC-2026-2/grupo8/commit/db675c47474cba489c0af75800f8b54632952f27) | `controllers-pither`, `Feature-Joao` | `Imagens/Controller_UML.png` | Remoção de `Controller_UML.png` fechando a limpeza da pasta provisória. |
| 44 | 09/12 | [`c508d61`](https://github.com/POO-EC-2026-2/grupo8/commit/c508d61bfa31729126c0d467f1c29b1629930f02) | `controllers-pither`, `Feature-Joao` | `Diagramas-UML/*.{puml,png}` | Envio dos 5 arquivos PlantUML (+1.411 linhas) e 5 PNGs das camadas `Models`, `DataBase`, `DAO`, `Service` e `Controller`. |
| 45 | 09/12 | [`77b9996`](https://github.com/POO-EC-2026-2/grupo8/commit/77b9996bceb181fdf8d4e955047980589e943324) | `controllers-pither`, `Feature-Joao` | `AtlasClassDiagram.md` | Criação da documentação arquitetural apresentando as 5 camadas e seus diagramas. |
| 46 | 09/12 | [`74cd526`](https://github.com/POO-EC-2026-2/grupo8/commit/74cd52666cfeb3bc9584c942404a57f5dc9cd1ba) | `controllers-pither`, `Feature-Joao` | `Atlas/.../services/PedidoService.java` | Limpeza de `synchronized` desnecessários no `PedidoService`. |
| 47 | 09/12 | [`092ff9b`](https://github.com/POO-EC-2026-2/grupo8/commit/092ff9be1540dc8d93183ed789881eb9373b97ee) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/CardapioController.java` | Troca de `instanceof Garcom` por verificação de `NivelAcesso >= NIVEL_2` para abrir comanda no Desktop. |
| 48 | 09/12 | [`4df4cd9`](https://github.com/POO-EC-2026-2/grupo8/commit/4df4cd98588fdd3ac2361546e73fb69164177115) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/MesaMobileController.java` | Mesmo ajuste de `NivelAcesso >= NIVEL_2` e validação de mesa nula no `MesaMobileController`. |
| 49 | 09/12 | [`7464415`](https://github.com/POO-EC-2026-2/grupo8/commit/7464415d6314ef404279a695103aaf0c2a54c3f4) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/CardapioController.java` | Import de `NivelAcesso` em `CardapioController`. |
| 50 | 09/12 | [`e8b2002`](https://github.com/POO-EC-2026-2/grupo8/commit/e8b2002280d874810c6afd32e267b0d4ce5c3fcd) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/MesaMobileController.java` | Import de `NivelAcesso` em `MesaMobileController`. |

### Fase 4 — Padronização dos métodos para português e integração final (10/12/2026)

| # | Data | Commit | Branch | Arquivos | O que foi feito |
| :-: | :---: | :---: | :---: | :--- | :--- |
| 51 | 10/12 | [`2b1e17a`](https://github.com/POO-EC-2026-2/grupo8/commit/2b1e17a829cf8cbf4e04c97d13a4ff630831c25e) | `controllers-pither`, `Feature-Joao` | `Atlas/.../modelos/Alimento.java` | Padronização dos métodos de `Alimento` para `obter*` e `definir*`. |
| 52 | 10/12 | [`5b24c69`](https://github.com/POO-EC-2026-2/grupo8/commit/5b24c69f3060ca45a60fe343a6cf7acd8cdded10) | `controllers-pither`, `Feature-Joao` | `Atlas/.../modelos/Bebida.java` | Padronização para `obterCategoria` e `definirCategoria` em `Bebida`. |
| 53 | 10/12 | [`31d5768`](https://github.com/POO-EC-2026-2/grupo8/commit/31d5768349fc00de005c0802b595a68fa4472268) | `controllers-pither`, `Feature-Joao` | `Atlas/.../modelos/PedidoCozinha.java` | Padronização dos getters de `PedidoCozinha` para `obterId`, `obterNumeroMesa` e `obterEnviadaCozinhaEm`. |
| 54 | 10/12 | [`c390ef4`](https://github.com/POO-EC-2026-2/grupo8/commit/c390ef467abcdc27240b24540f029b089bdbb07e) | `controllers-pither`, `Feature-Joao` | `Atlas/.../modelos/Produto.java` | Renomeação de todos os getters e setters de `Produto` para `obter*` e `definir*`. |
| 55 | 10/12 | [`f0881d6`](https://github.com/POO-EC-2026-2/grupo8/commit/f0881d613bafe29e8cac0ec19d4b0761bb00f3e0) | `controllers-pither`, `Feature-Joao` | `Atlas/.../services/CardapioService.java` | Atualização de `CardapioService` para usar `obterNome()` e `obterPreco()`. |
| 56 | 10/12 | [`040fc53`](https://github.com/POO-EC-2026-2/grupo8/commit/040fc5311ffda3e35dbca812000c812c3fbca2aa) | `controllers-pither`, `Feature-Joao` | `Atlas/.../dao/AlimentoDao.java` | Tradução dos métodos de `AlimentoDao` (`criar`, `ListarTodos`, `acharUmPeloNome`, `acharPeloNome`, `atualizar`, `deletar`). |
| 57 | 10/12 | [`fc4de65`](https://github.com/POO-EC-2026-2/grupo8/commit/fc4de653d80bf8d48ffd1363d01a22dca2c9ec2c) | `controllers-pither`, `Feature-Joao` | `Atlas/.../dao/BebidaDao.java` | Tradução dos métodos de `BebidaDao` para o mesmo padrão em português. |
| 58 | 10/12 | [`8abdcca`](https://github.com/POO-EC-2026-2/grupo8/commit/8abdcca5fa764d1c71be2b3789f7e006dd62f6c8) | `controllers-pither`, `Feature-Joao` | `Atlas/.../dao/ComandaDao.java` | Tradução dos métodos de `ComandaDao` para português. |
| 59 | 10/12 | [`703f282`](https://github.com/POO-EC-2026-2/grupo8/commit/703f2824286e501014364788bfa937266bfd1848) | `controllers-pither`, `Feature-Joao` | `Atlas/.../dao/FuncionarioDao.java` | Tradução dos métodos de `FuncionarioDao` (incluindo `acharPeloEmail`). |
| 60 | 10/12 | [`b5c0eab`](https://github.com/POO-EC-2026-2/grupo8/commit/b5c0eabfa8d6fcc00ea3fa4eed3165f68409c4c5) | `controllers-pither`, `Feature-Joao` | `Atlas/.../dao/GarcomDao.java` | Tradução dos métodos de `GarcomDao` para português. |
| 61 | 10/12 | [`a842538`](https://github.com/POO-EC-2026-2/grupo8/commit/a8425386864ab6ad6dccad1bcc7757976bda7438) | `controllers-pither`, `Feature-Joao` | `Atlas/.../dao/GerenteDao.java` | Tradução dos métodos de `GerenteDao` para português. |
| 62 | 10/12 | [`22fdde7`](https://github.com/POO-EC-2026-2/grupo8/commit/22fdde7912da5be70af869cf9a234a3e235ab90b) | `controllers-pither`, `Feature-Joao` | `Atlas/.../dao/ItemSolicitadoDao.java` | Tradução dos métodos de `ItemSolicitadoDao` (incluindo `ListarPorComanda`). |
| 63 | 10/12 | [`8ab1771`](https://github.com/POO-EC-2026-2/grupo8/commit/8ab1771493cd276d1233113157ed9ddb845e2c0e) | `controllers-pither`, `Feature-Joao` | `Atlas/.../dao/MesaDao.java` | Tradução dos métodos de `MesaDao` para português. |
| 64 | 10/12 | [`1f0601d`](https://github.com/POO-EC-2026-2/grupo8/commit/1f0601da104dd6aa577b2be32db4a9cf240072c8) | `controllers-pither`, `Feature-Joao` | `Atlas/.../services/AutenticacaoService.java` | Atualização das chamadas ao `FuncionarioDao` dentro de `AutenticacaoService`. |
| 65 | 10/12 | [`0a70b38`](https://github.com/POO-EC-2026-2/grupo8/commit/0a70b3896659509ec683ac54d4a891628d262ab4) | `controllers-pither`, `Feature-Joao` | `Atlas/.../services/CardapioService.java` | Atualização das chamadas de `AlimentoDao` e `BebidaDao` em `CardapioService`. |
| 66 | 10/12 | [`94f4634`](https://github.com/POO-EC-2026-2/grupo8/commit/94f46340bfb8bc915d50c3734cab8d8c547f8002) | `controllers-pither`, `Feature-Joao` | `Atlas/.../services/ComandaService.java` | Atualização de todas as chamadas aos DAOs dentro do `ComandaService`. |
| 67 | 10/12 | [`3144a2e`](https://github.com/POO-EC-2026-2/grupo8/commit/3144a2e2b9127cd027da0d55e8c6390d2f0342b2) | `controllers-pither`, `Feature-Joao` | `Atlas/.../services/FuncionarioService.java` | Atualização de `listAll` para `ListarTodos` no `FuncionarioService`. |
| 68 | 10/12 | [`0d1603d`](https://github.com/POO-EC-2026-2/grupo8/commit/0d1603d56a04e0687604bdb36ccfb51d2767841f) | `controllers-pither`, `Feature-Joao` | `Atlas/.../services/MesaService.java` | Atualização das chamadas ao `MesaDao` dentro do `MesaService`. |
| 69 | 10/12 | [`8856f87`](https://github.com/POO-EC-2026-2/grupo8/commit/8856f87952ba1d7f4af80c58e513ab1701c4e18d) | `controllers-pither`, `Feature-Joao` | `Atlas/.../services/PedidoService.java` | Alinhamento das chamadas aos DAOs no `PedidoService`. |
| 70 | 10/12 | [`2024d56`](https://github.com/POO-EC-2026-2/grupo8/commit/2024d56aa5caa8d1947c1810af312373fbe22cb3) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/CardCozinhaBarController.java` | Atualização para `obterNumeroMesa()`, `obterItens()` e `obterNome()` no card da cozinha. |
| 71 | 10/12 | [`31b98bc`](https://github.com/POO-EC-2026-2/grupo8/commit/31b98bc6f0d4a6b6ca4c39180b819b84225ef254) | `controllers-pither`, `Feature-Joao` | `Atlas/.../modelos/Cardapio.java` | Uso de `obterId()`, `obterNome()` e `obterPreco()` em `Cardapio`. |
| 72 | 10/12 | [`a174ec1`](https://github.com/POO-EC-2026-2/grupo8/commit/a174ec1bb1f6266d3b48efefadff05235196a0c0) | `controllers-pither`, `Feature-Joao` | `Atlas/.../modelos/ItemSolicitado.java` | Uso de `obterId()` e `obterPreco()` de `Produto` em `ItemSolicitado`. |
| 73 | 10/12 | [`9835bb7`](https://github.com/POO-EC-2026-2/grupo8/commit/9835bb74b7b8d0147c96b13e91665ef1d64a792d) | `controllers-pither`, `Feature-Joao` | `Atlas/.../services/AutenticacaoService.java` | Ajuste final de `acharPeloEmail` e `ListarTodos` em `AutenticacaoService`. |
| 74 | 10/12 | [`18e3b05`](https://github.com/POO-EC-2026-2/grupo8/commit/18e3b0540afee80f2f6774e512a6160f469f7021) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/CardCozinhaBarController.java` | Correção para manter o `celula.getValue()` próprio da `TableColumn` do JavaFX. |
| 75 | 10/12 | [`d7a32c4`](https://github.com/POO-EC-2026-2/grupo8/commit/d7a32c42137dfe1d3bab8d242264193f01295970) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/LoginGarcomController.java` | Padronização de `definirAutenticacaoService` e `definirPedidoService` no login. |
| 76 | 10/12 | [`c71aa90`](https://github.com/POO-EC-2026-2/grupo8/commit/c71aa90ea0b6df05055bda6801e312f67cbf3e71) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/IntermediariaGerenteController.java` | Atualização para `definirAutenticacaoService` na tela intermediária do gerente. |
| 77 | 10/12 | [`1dd8e3d`](https://github.com/POO-EC-2026-2/grupo8/commit/1dd8e3d16bdffcff4b58dce7cbbfdd3a7b120aa7) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/GerenteController.java` | Padronização para `definirAcaoClique` em `GerenteController`. |
| 78 | 10/12 | [`c73ca27`](https://github.com/POO-EC-2026-2/grupo8/commit/c73ca2749b3b8afa1679ae85715eeaae02d8f050) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/QuadroFuncionariosController.java` | Padronização de nome de método em `QuadroFuncionariosController`. |
| 79 | 10/12 | [`2dbd604`](https://github.com/POO-EC-2026-2/grupo8/commit/2dbd60433858f115485282a87a12608121ddb97d) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/GarcomController.java` | Atualização de `definirAutenticacaoService` em `GarcomController`. |
| 80 | 10/12 | [`c36bb52`](https://github.com/POO-EC-2026-2/grupo8/commit/c36bb5270dc5f470972f14c6b0be81d73e39ebdd) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/MesaController.java` | Uso de `obterNome()` e `ListarPorComanda` no `MesaController`. |
| 81 | 10/12 | [`44b49b4`](https://github.com/POO-EC-2026-2/grupo8/commit/44b49b4acf2f047ea229ff0c36221dcf7a9798f6) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/CardapioController.java` | Uso de `obterNome()` e `obterPreco()` e limpeza de código no `CardapioController`. |
| 82 | 10/12 | [`d55f6ab`](https://github.com/POO-EC-2026-2/grupo8/commit/d55f6aba28adf94ac533a0ceeaf4f63baa96329c) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/CozinhaController.java` | Padronização de `definirPedidoService`, `obterId()` e `definirAutenticacaoService` na cozinha. |
| 83 | 10/12 | [`07272c2`](https://github.com/POO-EC-2026-2/grupo8/commit/07272c2706a3103b7acd4b1138e915aa5ab8d600) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/GarcomMobileController.java` | Padronização de método no `GarcomMobileController`. |
| 84 | 10/12 | [`4c70251`](https://github.com/POO-EC-2026-2/grupo8/commit/4c70251e6b012a6dddefa34ac4ae6247e127a6c8) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/MesaMobileController.java` | Atualização para `ListarPorComanda` no `MesaMobileController`. |
| 85 | 10/12 | [`ec627f4`](https://github.com/POO-EC-2026-2/grupo8/commit/ec627f4135f9a4284ae243b90718bb5bd81baaf6) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/CardapioGarcomController.java` | Uso de `obterNome()` e `obterPreco()` em `CardapioGarcomController`. |
| 86 | 10/12 | [`197acfe`](https://github.com/POO-EC-2026-2/grupo8/commit/197acfe3c5df5da936fb63d5a4ebab5c281fa875) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/CardItemCardapioController.java` | Padronização de `definirAcaoClique`, `obterNome()` e `obterPreco()` no card do cardápio. |
| 87 | 10/12 | [`fb741d0`](https://github.com/POO-EC-2026-2/grupo8/commit/fb741d00661017536102edea6b8c5729ece64b20) | `controllers-pither`, `Feature-Joao` | `Atlas/.../controllers/CardCozinhaBarController.java` | Padronização de `definirPedidoService` no `CardCozinhaBarController`. |
| 88 | 10/12 | [`6cd8430`](https://github.com/POO-EC-2026-2/grupo8/commit/6cd84309c8637362032e935d9ebad9f47b969805) | `controllers-pither` | `Atlas/.../controllers/CozinhaController.java` | Chamada atualizada para `cardController.definirPedidoService(...)` no `CozinhaController`. |
| 89 | 10/12 | [`1867c60`](https://github.com/POO-EC-2026-2/grupo8/commit/1867c60acdf070b56ea961aac1abfd1e216bdf69) | `controllers-pither` | `Atlas/.../controllers/IconeMesaController.java` | Padronização de `definirAcaoClique` em `IconeMesaController`. |
| 90 | 10/12 | [`9a8fd46`](https://github.com/POO-EC-2026-2/grupo8/commit/9a8fd46c88cda3e4e94d8465c207a5949115eb67) | `controllers-pither` | `Atlas/.../controllers/CardPedidoController.java` | Atualização de `CardPedidoController` para os métodos `obter*` e `definirAcaoClique`. |
| 91 | 10/12 | [`a85af3e`](https://github.com/POO-EC-2026-2/grupo8/commit/a85af3ea1ffdd5a4eb49ba33890a08ba3b89c875) | `controllers-pither` | `Atlas/.../controllers/CardPedidoMobileController.java` | Atualização de `CardPedidoMobileController` para os métodos `obter*`. |
| 92 | 10/12 | [`e05398f`](https://github.com/POO-EC-2026-2/grupo8/commit/e05398f0dd650c3c01f132a24c66f8e3876418cd) | `controllers-pither` | `Atlas/.../services/CardapioService.java` | Ajuste de `acharPeloNome` e restauração de `getClass().getSimpleName()` no `CardapioService`. |
| 93 | 10/12 | [`d06ffff`](https://github.com/POO-EC-2026-2/grupo8/commit/d06ffff9b7e358d763ad273a917bddfe313af2db) | `controllers-pither` | `Atlas/.../services/MesaService.java` | Ajuste de `mesaDao.ListarTodos()` em `MesaService.listarPorStatus`. |
| 94 | 10/12 | [`499181a`](https://github.com/POO-EC-2026-2/grupo8/commit/499181a27c7f37d9b3f5ec8a5b3885f857038eda) | `controllers-pither` | `Atlas/.../Main.java` | Atualização do `Main.java` com os novos nomes em português dos DAOs e do login. |
| 95 | 10/12 | [`f0b5977`](https://github.com/POO-EC-2026-2/grupo8/commit/f0b5977a632b40927220b9e15679fc883f0ff833) | `controllers-pither` | `Atlas/.../Testes.java` | Atualização da chamada `gerenteDao.acharUmPeloNome` em `Testes.java`. |

---

## 6. Considerações finais

Olhando para o que tinha ficado pendente no meu primeiro relatório — levar os serviços para a pasta `Atlas/`, ligar tudo ao banco e às telas, resolver a duplicação entre os serviços de comida e bebida e testar as regras de permissão — conseguimos fechar cada um desses pontos nesta etapa final.

Esse trabalho me ensinou na prática como vale a pena separar modelo, banco e regras de negócio em camadas bem definidas, como aplicar herança e polimorfismo num problema real (`Funcionario`, `Garcom`, `Gerente` e `NivelAcesso`) e como coordenar alterações grandes em equipe usando branches e Pull Requests sem quebrar o trabalho dos colegas.
