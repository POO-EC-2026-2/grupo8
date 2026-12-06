# Relatório Individual — Gabriel Gonçalves de Oliveira

Grupo 8 · Projeto ATLAS · [commits no repositório](https://github.com/POO-EC-2026-2/grupo8/commits?author=gbril1000) · [gbril1000](https://github.com/gbril1000)

---

## 1. Atribuição de cargo e tarefas

No grupo, fiquei com o back-end e a arquitetura do sistema, ou seja, a base por trás das telas: as classes que representam o restaurante (funcionários, mesas, comandas, produtos, pedidos), a forma de salvar esses dados no banco e as regras de cada situação.

Antes de programar, ajudei a pensar como o sistema ia funcionar por dentro: o que cada classe precisava saber fazer, o que cada parte ia oferecer às outras e como elas iam se comunicar. Por exemplo, abrir uma comanda já marca a mesa como ocupada, e o pedido de comida vai para a cozinha enquanto a bebida vai para o bar. Esse planejamento guiou o que implementei depois e mostrou ao grupo o que podia ser chamado a partir dos controllers.

Também fiquei com o controle de acesso: cada cargo (garçom, gerente etc.) só faz o que cabe à sua função.

---

## 2. Contribuição de acordo com a atribuição

Fiz **34 commits** no trabalho: em 24 e 25/11 montei a persistência e os primeiros serviços; em 05/12 escrevi os serviços da cozinha e dos pedidos e ajustei os modelos à estrutura nova do projeto. A lista completa, com links, está no fim do relatório.

### Os 3 commits mais relevantes

**[`1dccf84` — ComandaService](https://github.com/POO-EC-2026-2/grupo8/commit/1dccf84)**
O coração do atendimento. Por ele a comanda é aberta (ocupando a mesa), recebe itens, tem o total calculado e é fechada. Também dá para buscar a comanda aberta de uma mesa ou listar as que estão em andamento. Cada ação confere o nível de quem pede: consultar é mais liberado, enquanto fechar ou excluir fica com o nível mais alto.

**[`39e015c` — ItemSolicitadoComidaService](https://github.com/POO-EC-2026-2/grupo8/commit/39e015c)** e **[`ec7acd4` — ItemSolicitadoBebidaService](https://github.com/POO-EC-2026-2/grupo8/commit/ec7acd4)**
Meus maiores arquivos, com mais de 330 linhas cada. O de comida coloca o item na comanda e manda o pedido para a cozinha; o de bebida faz o mesmo para o bar, com um ou vários pedidos de uma vez. Os dois controlam quantidade, status e subtotal, e só o gerente apaga itens.

**[`6238b4c` — CozinhaService](https://github.com/POO-EC-2026-2/grupo8/commit/6238b4c)**
A fila da cozinha: o pedido chega como "aguardando", passa a "em preparo", depois "pronto", e sai da fila quando é entregue. Liga o atendimento no salão ao preparo.

### O que mais entreguei

Nos dias 24 e 25/11 preparei as classes para serem salvas no banco com ORMLite ([`4514bff`](https://github.com/POO-EC-2026-2/grupo8/commit/4514bff), [`a3e267e`](https://github.com/POO-EC-2026-2/grupo8/commit/a3e267e), [`0105313`](https://github.com/POO-EC-2026-2/grupo8/commit/0105313), [`2a53274`](https://github.com/POO-EC-2026-2/grupo8/commit/2a53274)) e criei os DAOs de comanda, garçom, item solicitado, mesa, funcionário e gerente ([`f3e1bee`](https://github.com/POO-EC-2026-2/grupo8/commit/f3e1bee), [`e70d301`](https://github.com/POO-EC-2026-2/grupo8/commit/e70d301), [`79d2bef`](https://github.com/POO-EC-2026-2/grupo8/commit/79d2bef), [`6c8dffd`](https://github.com/POO-EC-2026-2/grupo8/commit/6c8dffd)).

Também criei a classe base `Funcionario` ([`4c9e35f`](https://github.com/POO-EC-2026-2/grupo8/commit/4c9e35f)), o `Gerente` e os níveis de acesso de 0 a 3 ([`1a4dc6d`](https://github.com/POO-EC-2026-2/grupo8/commit/1a4dc6d)), e fiz o `Restaurante` trabalhar com funcionários em geral, não só garçons ([`572a3ec`](https://github.com/POO-EC-2026-2/grupo8/commit/572a3ec)). Completei com o serviço de mesas, que impede excluir mesa ocupada ([`b1bf300`](https://github.com/POO-EC-2026-2/grupo8/commit/b1bf300)), e o do cardápio, editável só pelo gerente ([`1b2d7c1`](https://github.com/POO-EC-2026-2/grupo8/commit/1b2d7c1)).

Em 05/12, revisei os modelos da pasta `Atlas/` para encaixá-los nos serviços e controllers: a comanda deixou de quebrar com a lista de itens vazia, o pedido da cozinha ganhou status próprio, o funcionário passou a validar nome e nível, e o `Restaurante` passou a dar acesso a cozinha, mesas, funcionários e comandas ([`8432a7b`](https://github.com/POO-EC-2026-2/grupo8/commit/8432a7b) até [`4a21a12`](https://github.com/POO-EC-2026-2/grupo8/commit/4a21a12)).

### O que não deu para cumprir

Parte do que fiz em 24 e 25/11 ficou na estrutura antiga (`Restaurant-system-POOWork-traducao-pt-br`), e nem todos esses DAOs e serviços foram levados para `Atlas/` na reorganização; essa migração ficou pendente. Também faltaram testes dos serviços, e o pull request [#25](https://github.com/POO-EC-2026-2/grupo8/pull/25), que atualizaria minha branch com a main, segue aberto.

### Principais dificuldades

A maior foi a mudança de estrutura no meio da etapa: muita coisa pronta teve de ser adaptada aos novos pacotes e classes, por isso quase metade dos meus commits é de 05/12.

Também tive trabalho para manter minha branch alinhada com a main: os PRs [#23](https://github.com/POO-EC-2026-2/grupo8/pull/23) e [#24](https://github.com/POO-EC-2026-2/grupo8/pull/24) foram fechados sem merge até eu passar a usar a `Feature-Gabriel`, que entrou na main pelo PR [#26](https://github.com/POO-EC-2026-2/grupo8/pull/26).

Por fim, vários commits saíram como "Add files via upload", por terem sido enviados pelo site do GitHub, o que deixou o histórico difícil de ler. Por isso detalhei cada um na lista abaixo.

---

## 3. Contribuição além do atribuído

Além do código, o que mais ajudou o grupo foi o planejamento de como as peças se encaixariam. Com as responsabilidades de cada classe e o que cada serviço oferecia já pensados, quem estava nas telas e nos controllers sabia o que existia e o que dava para usar.

O controle por nível de acesso também virou regra comum: em vez de cada parte decidir sozinha quem pode fazer o quê, todos os serviços seguem a mesma lógica. E os ajustes de 05/12 nos modelos facilitaram a integração com os controllers, deixando os dados acessíveis sem mexer na lógica interna das classes.

---

## 4. Considerações gerais

### O que aprendi

Aprendi na prática por que separar o sistema em camadas: com modelo, banco e regras de negócio em lugares diferentes, deu para reorganizar o projeto sem reescrever tudo. Usei herança de verdade pela primeira vez num projeto maior, com `Funcionario` como base de `Garcom` e `Gerente`, e entendi melhor como uma classe Java vira tabela no banco. Também aprendi a trabalhar em grupo com branches e pull requests, e a importância de mensagens de commit que expliquem o que foi feito.

### O que ficou para depois

O primeiro passo é levar para `Atlas/` o que ficou na estrutura antiga e ligar os serviços ao banco da versão final e às telas, para que o sistema funcione de ponta a ponta. Depois disso, quero escrever testes, começando pelas regras de acesso, que são as mais sensíveis, e aproveitar para juntar o que os serviços de comida e bebida têm em comum, já que hoje boa parte da lógica se repete entre eles.

### Conclusão

Entreguei boa parte da base do ATLAS: as classes do restaurante, a persistência e as regras de comanda, mesa, cardápio, cozinha e pedidos, todas respeitando o nível de quem usa. O próximo passo é reunir tudo na estrutura final, funcionando junto com as telas.

---

## Meus commits, por frente de trabalho

| Frente | Commits |
|---|---|
| **Persistência** (24/11): mapeamento ORMLite de `Comanda`, `Garcom`, `ItemSolicitado` e `Mesa`, e DAOs de comanda, garçom, item, mesa, funcionário e gerente | [`4514bff`](https://github.com/POO-EC-2026-2/grupo8/commit/4514bff) · [`a3e267e`](https://github.com/POO-EC-2026-2/grupo8/commit/a3e267e) · [`0105313`](https://github.com/POO-EC-2026-2/grupo8/commit/0105313) · [`2a53274`](https://github.com/POO-EC-2026-2/grupo8/commit/2a53274) · [`f3e1bee`](https://github.com/POO-EC-2026-2/grupo8/commit/f3e1bee) · [`e70d301`](https://github.com/POO-EC-2026-2/grupo8/commit/e70d301) · [`79d2bef`](https://github.com/POO-EC-2026-2/grupo8/commit/79d2bef) · [`6c8dffd`](https://github.com/POO-EC-2026-2/grupo8/commit/6c8dffd) |
| **Funcionários e acesso** (25/11): `Funcionario` abstrato, `Gerente`, `NivelAcesso`, ajustes em `Garcom`, `Comanda` e `Restaurante` | [`4c9e35f`](https://github.com/POO-EC-2026-2/grupo8/commit/4c9e35f) · [`572a3ec`](https://github.com/POO-EC-2026-2/grupo8/commit/572a3ec) · [`1a4dc6d`](https://github.com/POO-EC-2026-2/grupo8/commit/1a4dc6d) · [`1b9080c`](https://github.com/POO-EC-2026-2/grupo8/commit/1b9080c) · [`cab622b`](https://github.com/POO-EC-2026-2/grupo8/commit/cab622b) |
| **Serviços de comanda, mesa e cardápio** (25/11) | [`1dccf84`](https://github.com/POO-EC-2026-2/grupo8/commit/1dccf84) · [`195573d`](https://github.com/POO-EC-2026-2/grupo8/commit/195573d) · [`4249278`](https://github.com/POO-EC-2026-2/grupo8/commit/4249278) · [`b1bf300`](https://github.com/POO-EC-2026-2/grupo8/commit/b1bf300) · [`28bd6bd`](https://github.com/POO-EC-2026-2/grupo8/commit/28bd6bd) · [`1b2d7c1`](https://github.com/POO-EC-2026-2/grupo8/commit/1b2d7c1) |
| **Serviços de cozinha e pedidos** (05/12): cozinha, itens de comida e itens de bebida | [`6238b4c`](https://github.com/POO-EC-2026-2/grupo8/commit/6238b4c) · [`39e015c`](https://github.com/POO-EC-2026-2/grupo8/commit/39e015c) · [`ec7acd4`](https://github.com/POO-EC-2026-2/grupo8/commit/ec7acd4) |
| **Revisão dos modelos em `Atlas/`** (05/12): `ItemSolicitado`, `Comanda`, `Mesa`, `PedidoCozinha`, `Funcionario`, `Garcom`, `Gerente`, `Produto`, `Alimento`, `Bebida` e `Restaurante` | [`8432a7b`](https://github.com/POO-EC-2026-2/grupo8/commit/8432a7b) · [`271fc5c`](https://github.com/POO-EC-2026-2/grupo8/commit/271fc5c) · [`9b5270b`](https://github.com/POO-EC-2026-2/grupo8/commit/9b5270b) · [`374bd0f`](https://github.com/POO-EC-2026-2/grupo8/commit/374bd0f) · [`5d6a40f`](https://github.com/POO-EC-2026-2/grupo8/commit/5d6a40f) · [`aedb3e8`](https://github.com/POO-EC-2026-2/grupo8/commit/aedb3e8) · [`1909357`](https://github.com/POO-EC-2026-2/grupo8/commit/1909357) · [`9a0a798`](https://github.com/POO-EC-2026-2/grupo8/commit/9a0a798) · [`cea45b0`](https://github.com/POO-EC-2026-2/grupo8/commit/cea45b0) · [`a8b8f45`](https://github.com/POO-EC-2026-2/grupo8/commit/a8b8f45) · [`9db376d`](https://github.com/POO-EC-2026-2/grupo8/commit/9db376d) · [`4a21a12`](https://github.com/POO-EC-2026-2/grupo8/commit/4a21a12) |
