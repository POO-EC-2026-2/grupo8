# Relatório individual — Pither Duarte

Pither Mikael Gonçalves Duarte ([pitherduarte](https://github.com/POO-EC-2026-2/grupo8/commits/main/?author=pitherduarte))\
Ainda em atualização\
Matrícula: 202600679\
Etapa final — atualizado em 10/12/2026

> **Observação sobre autoria.** No retorno da Etapa 1, parte dos meus commits foi considerada de autoria provisória, com o pedido de ratificar o vínculo com a conta cadastrada. Esta observação serve para esclarecer esse ponto. Meus commits aparecem com três nomes de autor: **dinorrex**, **pither** e **Pither Duarte**. Faço os commits pelo GitHub Desktop para Windows. No começo do projeto, o nome de autor configurado nele era **dinorrex**, o usuário de uma conta secundária minha, que eu tinha usado antes no programa. Quando percebi o erro, corrigi o nome de autor. Mesmo assim, todos os commits estão vinculados à minha conta **pitherduarte**: os commits como "dinorrex" e "Pither Duarte" usam o e-mail interno do GitHub dessa conta, e os commits como "pither" usam um e-mail verificado nela. Na página de cada commit, o GitHub mostra o perfil pitherduarte como autor. A lista filtrada pela conta, no link acima, reúne todos eles.

## 1. Atribuição de cargo e tarefas

A priori, meu cargo era de desenvolvedor front-end e engenheiro de software. A proposta inicial era maior, com aplicações e serviços separados para o desktop do gerente e o celular do garçom, e minha participação seria voltada principalmente às interfaces.

Depois que o escopo foi simplificado para um sistema monolítico, que simula localmente as diferentes áreas de um restaurante, a equipe reorganizou a divisão de trabalho. A maior parte das interfaces visuais ficou com o Lucas, e minhas responsabilidades passaram a ser a criação dos controllers e a integração entre as partes: conectar as telas FXML aos controllers, implementar os eventos e a navegação e fazer a comunicação com os models, services e DAOs desenvolvidos pela equipe. Na reta final, a divisão mudou mais uma vez: o Lucas ficou com o controller de adicionar e remover itens do cardápio, e as funções de funcionários ficaram comigo.

Na prática, fiz os controllers de todas as áreas do sistema (login, garçom, gerente, mesas, cardápio, cozinha, teclado virtual e interface mobile) e a ligação das telas do Lucas a eles. O desenho das telas continua sendo trabalho dele; minha parte foi colocar os arquivos na estrutura do projeto e fazer cada tela funcionar com o restante do sistema.

Como os controllers dependem de todas as outras camadas, também precisei mexer em services, DAOs, models e no banco sempre que faltava algo para um fluxo funcionar. Isso está detalhado na seção 3.

## 2. Contribuição de acordo com a atribuição

### O que foi cumprido

Na primeira etapa, criei e conectei controllers para as áreas de login, garçom, gerente, mesas, cardápio, teclado virtual, cozinha e interface mobile do garçom. Também implementei a navegação entre telas e conectei as ações da interface aos serviços responsáveis pelos dados. Os principais fluxos foram a consulta e seleção de mesas, a exibição do cardápio, o registro e a visualização de pedidos, o acompanhamento dos pedidos na cozinha, a pré-conta e o fechamento da comanda.

Na etapa final, o foco foi trocar as telas provisórias pelas interfaces novas do Lucas e completar as funções do gerente:

- **Integração das interfaces novas:** movi as telas novas para `Atlas/src/main`, troquei as telas antigas da cozinha e das mesas pelas novas e liguei o cardápio às telas em cards.
- **Mesas do gerente em ícones:** substituí a tabela de mesas por uma grade de ícones clicáveis, com um card diferente para cada localização (interna, externa e empório). Cada ícone mostra o estado, o garçom e o valor da comanda. Os contadores de mesas livres, ocupadas e com pré-conta passaram a ser calculados a partir da lista exibida.
- **Cozinha e bar por localização:** criei o `CardCozinhaBarController`, que exibe os itens de cada pedido e permite marcar o pedido como "em preparo" ou "pronto". O card certo é escolhido pela localização da mesa.
- **Desconto na comanda:** o gerente pode aplicar um desconto percentual na comanda aberta, por uma janela modal. O desconto é validado (de 0 a 100, só para comanda aberta e só para o nível de gerente), salvo no banco e descontado do total.
- **Quadro de funcionários e controle de sessão:** criei o quadro de funcionários do gerente, com busca por nome ou código, filtros por cargo e situação e contagem de funcionários logados e ausentes. Para a situação funcionar, passei a registrar no banco quando o funcionário entra e sai do sistema.
- **Sessão dos funcionários:** corrigi a inicialização do sistema, que marcava todos os funcionários como ausentes sempre que uma nova janela era aberta. Agora a situação só muda no logout, e a saída também é registrada quando a janela é fechada pelo X.
- **Atualização automática das mesas:** as telas de mesas do gerente e do garçom passaram a recarregar as comandas abertas a cada 10 segundos, sem precisar sair e entrar de novo na tela. A atualização para quando o funcionário sai ou fecha a janela.

### Os 3 commits mais relevantes

- [23541aa — Adiciona controllers de garçom, gerente e login](https://github.com/POO-EC-2026-2/grupo8/commit/23541aa451ccfb8517a29b94d3440ec8e2867e81): criei os controllers iniciais de garçom, gerente e login e conectei as respectivas telas. Implementei a listagem e o filtro de mesas, o cadastro de mesa pelo gerente e a limpeza dos campos de login. Foi a base sobre a qual os outros controllers foram construídos.
- [f2ee420 — Adiciona desconto na comanda pelo gerente](https://github.com/POO-EC-2026-2/grupo8/commit/f2ee4207a0c8c64c34ac309514b9fc0d443749de): criei o `DescontoController` e conectei a tela de desconto. Acrescentei o campo `desconto` em `Comanda`, o método `aplicarDesconto` em `ComandaService` e a coluna correspondente no banco, e ajustei o `calcularTotal` para descontar o percentual. É o exemplo mais completo de um fluxo que passa por todas as camadas (veja o diagrama de sequência abaixo).
- [1057fc4 — Termina o que faltou](https://github.com/POO-EC-2026-2/grupo8/commit/1057fc493c59486628e9806fb0329b2088969ee0): criei o `QuadroFuncionariosController` e o `FuncionarioService`, que só aceita operações feitas pelo gerente (nível 3). Acrescentei o estado `logado` em `Funcionario`, que o `AutenticacaoService` atualiza no login e na saída, e passei o funcionário logado para a tela da cozinha.

Outros commits importantes: [fa39abd](https://github.com/POO-EC-2026-2/grupo8/commit/fa39abd8dd4d661d3f7df11c54416d48ed474d16) (correção do `CozinhaController` e atualização periódica dos pedidos), [5cceb82](https://github.com/POO-EC-2026-2/grupo8/commit/5cceb8272204193218b8c69d5e584cbcd9a9842c) (total e fechamento da comanda), [382aaea](https://github.com/POO-EC-2026-2/grupo8/commit/382aaea0f6aa679942e383f5d610b19584439b07) (cards de cozinha e bar por localização) [50668fc](https://github.com/POO-EC-2026-2/grupo8/commit/50668fce5b0862c9f6dbb2ebe3af0d2e99e0ac28) (mesas do gerente em ícones), [c58f75a](https://github.com/POO-EC-2026-2/grupo8/commit/c58f75a716a48824a5911a176fc94a968a4351fe) (situação dos funcionários ao abrir e fechar o sistema) e [eb0de1f](https://github.com/POO-EC-2026-2/grupo8/commit/eb0de1fca51c308263745c6764bce81d5723fa69) (atualização automática das comandas abertas).

### Documentos mais relevantes

- **Relatório individual:** publicado no repositório na primeira etapa ([ad20e08](https://github.com/POO-EC-2026-2/grupo8/commit/ad20e08e98e66f1c2f2df8928cd22275c13c84c6)) e atualizado nesta versão final.
- **README do projeto:** escrevi a introdução, a apresentação dos integrantes e a seção de diagramas, e coloquei o banner com a nova identidade visual ([3ed1657](https://github.com/POO-EC-2026-2/grupo8/commit/3ed1657a2053095efc0b93aec0bb7053a4e9fd7b) e [6918a81](https://github.com/POO-EC-2026-2/grupo8/commit/6918a811ab045c6788adfbcb1cfe0cab3b55d1b7)).
- **Diagramas deste relatório:** a navegação entre as telas e a sequência do desconto, apresentados a seguir.

### Navegação entre as telas

O diagrama abaixo mostra como as telas que conectei se ligam, a partir do login de cada perfil.

```mermaid
flowchart TD
    L[Login] --> G[Garçom: lista de mesas]
    L --> IG[Gerente: tela intermediária]
    L --> C[Cozinha: cards de pedidos]

    G --> M[Tela da mesa]
    G --> MB[Garçom mobile: busca de mesa]
    MB --> MM[Mesa mobile: pedidos e pré-conta]
    MM --> CM[Cardápio mobile]

    IG --> GM[Gerente: mesas em ícones]
    IG --> QF[Quadro de funcionários]
    GM --> M

    M --> CA[Cardápio]
    CA --> M
    M --> D[Desconto - só gerente]
    M --> F[Fechamento da comanda - só gerente]

    C --> S[Marcar em preparo / pronto]
```

### Sequência do desconto na comanda

O diagrama mostra a passagem pelas camadas quando o gerente aplica um desconto: controller, service, model e DAO.

```mermaid
sequenceDiagram
    actor Gerente
    participant MC as MesaController
    participant DC as DescontoController
    participant CS as ComandaService
    participant C as Comanda
    participant DAO as ComandaDao

    Gerente->>MC: clica em "Aplicar desconto"
    MC->>CS: busca a comanda aberta da mesa
    MC->>DC: abre a janela e chama definirComanda(funcionario, comanda)
    Gerente->>DC: informa o percentual e confirma
    DC->>CS: aplicarDesconto(funcionario, comanda, percentual)
    CS->>CS: confere nível 3 e comanda aberta
    CS->>C: definirDesconto(percentual)
    CS->>DAO: update(comanda)
    DC-->>MC: fecha a janela
    MC->>CS: calcularTotal(comanda)
    MC-->>Gerente: mostra o total com o desconto
```

### Validação dos fluxos

Na etapa anterior, o retorno apontou a falta de evidências de que os fluxos funcionam. Por isso, compilei o sistema e testei os fluxos principais em um banco de teste, chamando as regras pelos services e DAOs e conferindo o resultado gravado. Também carreguei todas as telas envolvidas para garantir que abrem com os seus controllers. O uso clicando nas telas (navegação e teclado virtual) aparece no vídeo de apresentação.

| Fluxo | Passos | Resultado esperado | Resultado obtido |
|---|---|---|---|
| Login por perfil | Entrar como garçom, gerente e cozinha | Cada perfil abre a própria tela | Cada perfil entrou com o nível certo e abriu a sua tela. Com a senha errada, o acesso foi negado. |
| Pedido do garçom | Selecionar mesa, abrir cardápio, adicionar itens | Itens aparecem na mesa e o total é atualizado | Fiz um pedido com um prato e uma bebida. A mesa passou a ocupada e mostrou um item na cozinha, um no bar e o total de R$ 87,00. |
| Pedido na cozinha | Abrir a cozinha após o pedido | Card aparece no modelo da localização da mesa | O pedido apareceu na cozinha. Testei mesas interna, externa e do empório, e cada uma recebeu o card da sua localização. |
| Estado do pedido | Marcar "em preparo" e depois "pronto" | Estado muda no card e no banco | O pedido foi de "em preparo" para "pronto", tanto no card quanto no banco. |
| Garçom mobile | Buscar mesa pelo teclado virtual e adicionar pedido | Pedido e pré-conta aparecem na mesa mobile | As mesas apareceram separadas por localização. Depois de pedir a pré-conta, a mesa mobile mostrou o pedido e o estado de pré-conta. |
| Desconto | Gerente aplica 10% em comanda aberta | Total reduzido em 10%; valor fora de 0–100 é recusado | O total caiu de R$ 87,00 para R$ 78,30, e o desconto ficou salvo. Os valores -5 e 150 foram recusados, assim como o desconto feito pelo garçom e o desconto em comanda fechada. |
| Fechamento | Gerente fecha a comanda | Comanda fechada e mesa volta para LIVRE | A comanda foi fechada e a mesa voltou a ficar livre. Pelo perfil de garçom, o fechamento foi bloqueado, como esperado. |
| Quadro de funcionários | Buscar por nome e filtrar por cargo e situação | Lista e contadores de logados e ausentes corretos | Com dois dos três funcionários logados, o quadro mostrou 2 logados e 1 ausente. A busca por nome e por código e os filtros trouxeram as pessoas certas. |
| Saída do sistema | Sair por cada perfil | Funcionário passa a aparecer como ausente | Depois que garçom, gerente e cozinha saíram, os três passaram a aparecer como ausentes. |

### O que não deu para cumprir

- O cadastro e a exclusão de funcionários, que ficaram comigo, não foram feitos: o quadro de funcionários permite apenas consultar, buscar e filtrar.
- Os testes desta etapa não ficaram salvos no projeto como testes automatizados. O `Testes.java` ainda não cobre os fluxos de comanda, pedido e fechamento.

### Principais dificuldades

- **Partes evoluindo ao mesmo tempo:** quando interfaces, services ou métodos dos DAOs mudavam, era necessário conferir se os controllers continuavam compatíveis.
- **Troca das telas provisórias pelas definitivas:** a tabela de mesas do gerente e o card único de pedidos da cozinha deram lugar a componentes diferentes (ícones e cards por localização), o que exigiu refazer parte dos controllers.
- **Carregamento de FXML e compilação:** precisei corrigir telas que não carregavam e uma lambda que impedia a compilação.
- **Mudanças no banco:** as colunas novas (`desconto` e `logado`) precisavam funcionar em bancos já criados, sem apagar os dados existentes.

## 3. Contribuição além do atribuído

### Como ajudei a equipe

Além da criação dos controllers e da integração das telas, fiz ajustes em outras partes do sistema que eram necessários para que os módulos funcionassem juntos:

- **DAOs e services:** padronizei nomes de métodos dos DAOs para inglês e atualizei as chamadas correspondentes nos services e nos testes ([13bfda4](https://github.com/POO-EC-2026-2/grupo8/commit/13bfda4043dfff6206f351f856f8bd7fc58f6266), [086d8ad](https://github.com/POO-EC-2026-2/grupo8/commit/086d8adf51772edda5125215f265d3f46ce19f23), [a1b99fc](https://github.com/POO-EC-2026-2/grupo8/commit/a1b99fc1fc2c9f5e8a6ed9beb5086a980078f6bf) e [f0aa553](https://github.com/POO-EC-2026-2/grupo8/commit/f0aa5533a399343aa2484c2fcee44e85d7034fcd)). Na etapa final, criei o `FuncionarioService` e acrescentei métodos ao `ComandaService` e ao `AutenticacaoService`.
- **Banco de dados:** ajustei a relação entre os itens solicitados e os produtos ([5841a2d](https://github.com/POO-EC-2026-2/grupo8/commit/5841a2daa7358c0b9368e4501cad40fa307373fd)), criei os dados iniciais de mesas e produtos ([7d0744d](https://github.com/POO-EC-2026-2/grupo8/commit/7d0744df3e6c1ff426fc28e360474f7402ffbcf7) e [d5564e2](https://github.com/POO-EC-2026-2/grupo8/commit/d5564e2dce3ada95902ff30e8b7153c20107b2dd)) e fiz o `ConexaoBanco` acrescentar as colunas novas em bancos já existentes.
- **Organização do repositório:** removi arquivos sem uso e as pastas antigas da raiz ([4423ae5](https://github.com/POO-EC-2026-2/grupo8/commit/4423ae572b0f5ef09d4a22378baeb52ac785e04f), [5c498ab](https://github.com/POO-EC-2026-2/grupo8/commit/5c498abab5238c2a0d11c8b6900ed98a4aacef22) e [90ed50a](https://github.com/POO-EC-2026-2/grupo8/commit/90ed50ac9e9988a3eef4912d3589ff6905c7b7d2)). Isso responde a um dos pontos do retorno da Etapa 1, que apontou protótipos e caminhos antigos convivendo com o projeto.

### Como ajudei outros a resolverem seus problemas

- **Telas do Lucas:** trouxe as interfaces dele para a branch de trabalho ([dfae58c](https://github.com/POO-EC-2026-2/grupo8/commit/dfae58c77d69b54cf7a415c4c7ccff762623d3a9)) e, na etapa final, movi as telas novas para a estrutura do projeto e corrigi as telas da mesa e da cozinha para que carregassem com os controllers ([ae2a26c](https://github.com/POO-EC-2026-2/grupo8/commit/ae2a26c8d85c0ae87afd7c3558f146c7cba1e3ca) e [bc3d33d](https://github.com/POO-EC-2026-2/grupo8/commit/bc3d33dcd65bde446c7fad0ca300eae55e7d360d)). Assim, ele pôde continuar desenhando as telas sem precisar resolver a integração.
- **Branch do João:** integrei a branch Feature-Joao à controllers-pither ([ecf8b9c](https://github.com/POO-EC-2026-2/grupo8/commit/ecf8b9c9fc3fd3999ad5e9a07b0f3d80d9c88365)) e fiz os ajustes necessários para compatibilizar as partes.
- **Correções que travavam o grupo:** resolvi problemas que impediam o carregamento das telas da cozinha ([37ac14a](https://github.com/POO-EC-2026-2/grupo8/commit/37ac14a2b4c3f6f0092d924ace05db93a5262244)) e a compilação do controller ([fa39abd](https://github.com/POO-EC-2026-2/grupo8/commit/fa39abd8dd4d661d3f7df11c54416d48ed474d16)). Com a padronização dos DAOs, também corrigi as chamadas nos services e nos testes escritos pelos colegas, para que o projeto voltasse a compilar.

### Commits e documentos a mais

- **Identidade visual:** apliquei a nova identidade visual do ATLAS nas interfaces e no README. Coloquei a nova logo nas telas de login, garçom mobile, gerente e cozinha e adicionei o banner do README ([3185bc4](https://github.com/POO-EC-2026-2/grupo8/commit/3185bc4a5e4ea2cb93d5493bd695c87321aac7be)). Depois, troquei o banner ([091431e](https://github.com/POO-EC-2026-2/grupo8/commit/091431e968e5d68ecd98be25dbe3293d873b3337)).
- **README:** a documentação de apresentação do projeto, citada na seção 2, também ficou comigo, embora não fizesse parte da atribuição de controllers.

## 4. Considerações gerais

### O que aprendi

Aprendi mais sobre a ligação entre FXML e controllers, tratamento de eventos, navegação no JavaFX e comunicação entre controllers, services e DAOs. Na etapa final, trabalhei também com componentes carregados dinamicamente (cards e ícones criados a partir de um FXML para cada item da lista), janelas modais, controle de acesso por nível de funcionário e alteração da estrutura do banco sem perder os dados existentes.

Também tive contato mais direto com a parte de integração: trabalhar com branches diferentes, incorporar código de outras pessoas e ajustar incompatibilidades sem perder o que já estava funcionando.

### Trabalhos futuros pendentes

- Implementar o cadastro e a exclusão de funcionários no quadro de funcionários.
- Transformar os testes desta etapa em testes automatizados no `Testes.java`, cobrindo comanda, pedido, desconto e fechamento.
- Revisar as telas que ainda estão em `interfaces_nao_usadas` e remover as que não forem aproveitadas.

### Conclusões

Minha principal contribuição foi transformar as interfaces e partes desenvolvidas separadamente em funcionalidades conectadas por controllers. Na etapa final, além de trocar as telas provisórias pelas definitivas, completei as funções do gerente (mesas em ícones, desconto, quadro de funcionários e atualização automática das mesas) e a separação da cozinha e do bar por localização. Quando a integração dependia de outras camadas, fiz os ajustes em DAOs, services e banco para que os fluxos funcionassem de ponta a ponta.

## Registro completo dos commits

Abaixo estão os 71 commits que fiz no projeto até 10/12/2026, desenvolvidos na branch controllers-pither e integrados à main: 46 da primeira etapa e 25 da etapa final. [Ver a lista completa dos meus commits no GitHub](https://github.com/POO-EC-2026-2/grupo8/commits/main/?author=pitherduarte).

### Etapa final

| Data | Commit | Tipo | O que fiz |
|---|---|---|---|
| 10/12 | [0b0cc70](https://github.com/POO-EC-2026-2/grupo8/commit/0b0cc70c943707e565dc04f7bdc0933c58367727) | Merge | Sincronizei a branch local controllers-pither com a versão remota. |
| 10/12 | [eb0de1f](https://github.com/POO-EC-2026-2/grupo8/commit/eb0de1fca51c308263745c6764bce81d5723fa69) | Código | Fiz as telas de mesas do gerente e do garçom recarregarem as comandas abertas a cada 10 segundos, parando a atualização ao sair ou fechar a janela. |
| 10/12 | [c58f75a](https://github.com/POO-EC-2026-2/grupo8/commit/c58f75a716a48824a5911a176fc94a968a4351fe) | Correção | Deixei de marcar todos os funcionários como ausentes ao abrir o sistema e passei a registrar a saída também quando a janela é fechada. |
| 10/12 | [187849d](https://github.com/POO-EC-2026-2/grupo8/commit/187849d745668c508c056deeb2e049b83b6cab6b) | Documentação | Atualizei meu relatório individual para a etapa final. |
| 08/12 | [6918a81](https://github.com/POO-EC-2026-2/grupo8/commit/6918a811ab045c6788adfbcb1cfe0cab3b55d1b7) | Documentação | Atualizei o README, removendo informações antigas e acrescentando a introdução, os integrantes e os diagramas. |
| 08/12 | [091431e](https://github.com/POO-EC-2026-2/grupo8/commit/091431e968e5d68ecd98be25dbe3293d873b3337) | Documentação | Troquei o banner do README. |
| 08/12 | [a99b91e](https://github.com/POO-EC-2026-2/grupo8/commit/a99b91e6ff8bc178466a32e0d8563904d52b987d) | Documentação | Troquei a imagem da estrutura de pastas e ajustei o README. |
| 08/12 | [90ed50a](https://github.com/POO-EC-2026-2/grupo8/commit/90ed50ac9e9988a3eef4912d3589ff6905c7b7d2) | Limpeza | Removi as pastas antigas que estavam na raiz do repositório. |
| 08/12 | [1057fc4](https://github.com/POO-EC-2026-2/grupo8/commit/1057fc493c59486628e9806fb0329b2088969ee0) | Código | Criei o quadro de funcionários do gerente e o `FuncionarioService`, e passei a registrar a entrada e a saída dos funcionários. |
| 08/12 | [f2ee420](https://github.com/POO-EC-2026-2/grupo8/commit/f2ee4207a0c8c64c34ac309514b9fc0d443749de) | Código | Adicionei o desconto percentual na comanda, aplicado pelo gerente, e o desconto no cálculo do total. |
| 08/12 | [50668fc](https://github.com/POO-EC-2026-2/grupo8/commit/50668fce5b0862c9f6dbb2ebe3af0d2e99e0ac28) | Código | Troquei a tabela de mesas do gerente por ícones clicáveis separados por localização e criei o `IconeMesaController`. |
| 08/12 | [3f3af40](https://github.com/POO-EC-2026-2/grupo8/commit/3f3af409360e87cdca568d274c5a192167e20bb9) | Merge | Sincronizei a branch local controllers-pither com a versão remota. |
| 08/12 | [382aaea](https://github.com/POO-EC-2026-2/grupo8/commit/382aaea0f6aa679942e383f5d610b19584439b07) | Código | Criei o `CardCozinhaBarController` e passei a escolher o card da cozinha e do bar pela localização da mesa. |
| 07/12 | [8343386](https://github.com/POO-EC-2026-2/grupo8/commit/8343386647c508c1b6c23d8d5ed63252d99b1f30) | Documentação | Atualizei a introdução do projeto no README. |
| 07/12 | [f641582](https://github.com/POO-EC-2026-2/grupo8/commit/f641582ded6fa7d31a7c45f29fd05ca2a875945d) | Integração | Conectei o cardápio às telas em cards do Lucas e organizei as telas que não seriam usadas. |
| 07/12 | [3185bc4](https://github.com/POO-EC-2026-2/grupo8/commit/3185bc4a5e4ea2cb93d5493bd695c87321aac7be) | Identidade visual | Adicionei a nova logo do projeto nas telas de login, garçom mobile, gerente e cozinha, e o banner do README. |
| 07/12 | [bc3d33d](https://github.com/POO-EC-2026-2/grupo8/commit/bc3d33dcd65bde446c7fad0ca300eae55e7d360d) | Correção | Corrigi a tela da mesa e a tela da cozinha. |
| 07/12 | [ae2a26c](https://github.com/POO-EC-2026-2/grupo8/commit/ae2a26c8d85c0ae87afd7c3558f146c7cba1e3ca) | Integração | Movi as telas novas do Lucas para `Atlas/src/main`, troquei as telas antigas da cozinha e das mesas pelas novas e renomeei a pasta de interfaces não usadas. |
| 05/12 | [42d29b9](https://github.com/POO-EC-2026-2/grupo8/commit/42d29b9bf8df544da90ababa5d86e8388385ba18) | Documentação | Ajustei o README. |
| 05/12 | [a41e17b](https://github.com/POO-EC-2026-2/grupo8/commit/a41e17b17f47e802da08b3f5ede1be789639c053) | Documentação | Atualizei a introdução do projeto e as informações dos integrantes. |
| 05/12 | [ad20e08](https://github.com/POO-EC-2026-2/grupo8/commit/ad20e08e98e66f1c2f2df8928cd22275c13c84c6) | Documentação | Adicionei meu relatório individual ao repositório. |
| 05/12 | [3ed1657](https://github.com/POO-EC-2026-2/grupo8/commit/3ed1657a2053095efc0b93aec0bb7053a4e9fd7b) | Documentação | Acrescentei ao README a visão geral do projeto, os integrantes e os diagramas. |
| 05/12 | [c7ceb18](https://github.com/POO-EC-2026-2/grupo8/commit/c7ceb183c8534cede040bf8a501e26f9351406b7) | Documentação | Revisei a descrição do projeto, os links dos integrantes e a seção de apresentação no README. |
| 05/12 | [7297b83](https://github.com/POO-EC-2026-2/grupo8/commit/7297b83121232059d072ad4821180e65397f70f3) | Documentação | Revisei a introdução, os cargos dos integrantes e os diagramas no README. |
| 05/12 | [20f197c](https://github.com/POO-EC-2026-2/grupo8/commit/20f197c5dd04d2402cc0c3401fcda6220e17df11) | Documentação | Atualizei meu relatório individual da Etapa 1. |

### Primeira etapa

| Data | Commit | Tipo | O que fiz |
|---|---|---|---|
| 05/12 | [27c1939](https://github.com/POO-EC-2026-2/grupo8/commit/27c1939ccd619acffbffa4a7ca8ba3d89a069f86) | Documentação | Corrigi a identificação dos integrantes e a grafia dos nomes no README do projeto. |
| 05/12 | [5c498ab](https://github.com/POO-EC-2026-2/grupo8/commit/5c498abab5238c2a0d11c8b6900ed98a4aacef22) | Limpeza | Removi o LoginCozinhaController, que estava vazio. |
| 05/12 | [d5564e2](https://github.com/POO-EC-2026-2/grupo8/commit/d5564e2dce3ada95902ff30e8b7153c20107b2dd) | Banco de dados | Atualizei o arquivo do banco com os registros iniciais de mesas e produtos. |
| 05/12 | [4423ae5](https://github.com/POO-EC-2026-2/grupo8/commit/4423ae572b0f5ef09d4a22378baeb52ac785e04f) | Limpeza | Removi arquivos que não estavam sendo utilizados: um controller, services e uma tela da cozinha. |
| 05/12 | [e6ee7ea](https://github.com/POO-EC-2026-2/grupo8/commit/e6ee7eae811c63660dfa41ca2416c5d04bc8ffc5) | Código | Conectei o teclado virtual à busca de mesas da interface mobile do garçom. |
| 05/12 | [57097f8](https://github.com/POO-EC-2026-2/grupo8/commit/57097f878d798c4fe8183e4b196e458f59279141) | Correção | Ajustei o cardápio mobile para permitir selecionar produtos e adicionar pedidos à mesa. |
| 05/12 | [2edf0da](https://github.com/POO-EC-2026-2/grupo8/commit/2edf0da310edc328bd738c21d0e76bcc6a6e49c9) | Código | Passei a exibir os pedidos e a pré-conta na tela mobile da mesa. |
| 05/12 | [6b38078](https://github.com/POO-EC-2026-2/grupo8/commit/6b38078700e67e47cdb5e1d1710bb01d5da2e93f) | Código | Integrei a listagem das mesas reais na interface mobile, separando-as por localização. |
| 05/12 | [02d4285](https://github.com/POO-EC-2026-2/grupo8/commit/02d42857135b75d92e71560c526a2f3fb389c515) | Código | Adicionei à tela do garçom o botão que abre a interface mobile. |
| 05/12 | [54f75ed](https://github.com/POO-EC-2026-2/grupo8/commit/54f75ed46b2ff0ab242725fdd75462df147128fb) | Correção | Ajustei a tela da cozinha, acrescentei a opção de sair e corrigi a listagem para ignorar pedidos cancelados e considerar os itens de comida. |
| 05/12 | [26532bb](https://github.com/POO-EC-2026-2/grupo8/commit/26532bb4e5eb3ca66041dc31a831da4e35388410) | Integração | Conectei o login à tela inicial intermediária do gerente, ajustei a passagem dos dados do funcionário e acrescentei a opção de sair. |
| 05/12 | [1458e12](https://github.com/POO-EC-2026-2/grupo8/commit/1458e122737825d2567e7235086cc84904ff286a) | Código | Implementei a listagem de mesas do gerente, com busca por número e filtro por localização. |
| 05/12 | [6ba2873](https://github.com/POO-EC-2026-2/grupo8/commit/6ba2873146781dd70e8e731ddb1be44281e7912b) | Código | Acrescentei a localização das mesas e conectei essa informação aos filtros e à visualização do garçom e do gerente. |
| 05/12 | [729bc05](https://github.com/POO-EC-2026-2/grupo8/commit/729bc05d45a2721962dbafc266f80f808a51d61d) | Integração | Ajustei a tela do cardápio e conectei a localização das mesas ao model, ao banco de dados e aos services. |
| 05/12 | [f72bd0b](https://github.com/POO-EC-2026-2/grupo8/commit/f72bd0bab91a24b4f81af7daa4d5346f1bd6d795) | Código | Passei a mostrar os pedidos e o total na tela da mesa e acrescentei a lista de itens escolhidos e a opção de removê-los no cardápio. |
| 05/12 | [de039ec](https://github.com/POO-EC-2026-2/grupo8/commit/de039ec414b0be20929a6c77f6823cbd38363929) | Código | Completei a tela da mesa com itens separados entre cozinha e bar, total da comanda, solicitação de pré-conta e fechamento pelo gerente. |
| 05/12 | [7d0744d](https://github.com/POO-EC-2026-2/grupo8/commit/7d0744df3e6c1ff426fc28e360474f7402ffbcf7) | Banco de dados | Adicionei a criação automática de mesas e produtos iniciais quando o sistema é iniciado. |
| 05/12 | [5cceb82](https://github.com/POO-EC-2026-2/grupo8/commit/5cceb8272204193218b8c69d5e584cbcd9a9842c) | Correção | Corrigi o cálculo do total com base nos itens registrados e o fechamento da comanda, incluindo a liberação da mesa. |
| 05/12 | [5841a2d](https://github.com/POO-EC-2026-2/grupo8/commit/5841a2daa7358c0b9368e4501cad40fa307373fd) | Integração | Conectei os itens solicitados aos modelos de alimento e bebida e ajustei a estrutura do banco para armazenar essa relação. |
| 05/12 | [45695ff](https://github.com/POO-EC-2026-2/grupo8/commit/45695ff815ca05dc74a687007b15ea248710b091) | Correção | Corrigi o estado inicial da cozinha ao abrir uma comanda. |
| 28/11 | [064dcb2](https://github.com/POO-EC-2026-2/grupo8/commit/064dcb2c8c61c27d654f131d875ab1a5b42d2d61) | Documentação | Atualizei o relatório individual com os novos commits e as informações sobre a organização do trabalho local. |
| 28/11 | [e8aff36](https://github.com/POO-EC-2026-2/grupo8/commit/e8aff36e4f7a8372fb7ae166062c07e0b9a67cea) | Código | Criei a busca de mesa na tela mobile do garçom. |
| 28/11 | [3244d6b](https://github.com/POO-EC-2026-2/grupo8/commit/3244d6bf3819fa3d87ca90bcf2f4378a47d66671) | Código | Criei o controller da tela de mesa mobile. |
| 28/11 | [a195fff](https://github.com/POO-EC-2026-2/grupo8/commit/a195fff97f413ed74485c11899f2d59726158573) | Código | Criei os controllers dos cards de mesa e de pedido mobile e conectei suas telas. |
| 28/11 | [a9a092c](https://github.com/POO-EC-2026-2/grupo8/commit/a9a092c24f3235254cabb9cbcd6833318787ebc5) | Código | Criei o controller do card de pedido da cozinha. |
| 28/11 | [a6dc061](https://github.com/POO-EC-2026-2/grupo8/commit/a6dc0610d6eeec93742a395a5b1e3047db0f74be) | Código | Criei os controllers da tela intermediária do gerente e do cardápio do garçom. |
| 28/11 | [ff26834](https://github.com/POO-EC-2026-2/grupo8/commit/ff268342c86f7cdd291b11c0e047b09ab6824a7b) | Navegação | Conectei os botões de adicionar pedido e voltar à mesa para alternar entre a tela da mesa e o cardápio. |
| 28/11 | [bbf0b19](https://github.com/POO-EC-2026-2/grupo8/commit/bbf0b19c0c7643f0ef91c37aba5fc18caa54b344) | Navegação | Configurei o duplo clique nas listas do garçom e do gerente para abrir a tela da mesa selecionada. |
| 28/11 | [f0aa553](https://github.com/POO-EC-2026-2/grupo8/commit/f0aa5533a399343aa2484c2fcee44e85d7034fcd) | Integração | Padronizei em inglês os métodos de ComandaDao e ItemSolicitadoDao e atualizei suas chamadas nos services. |
| 28/11 | [a1b99fc](https://github.com/POO-EC-2026-2/grupo8/commit/a1b99fc1fc2c9f5e8a6ed9beb5086a980078f6bf) | Integração | Corrigi os métodos de MesaDao e atualizei as chamadas correspondentes em MesaService e ComandaService. |
| 28/11 | [086d8ad](https://github.com/POO-EC-2026-2/grupo8/commit/086d8adf51772edda5125215f265d3f46ce19f23) | Integração | Ajustei os métodos dos DAOs de funcionário, garçom e gerente e atualizei os usos correspondentes. |
| 28/11 | [13bfda4](https://github.com/POO-EC-2026-2/grupo8/commit/13bfda4043dfff6206f351f856f8bd7fc58f6266) | Integração | Ajustei os métodos dos DAOs de alimento e bebida e suas chamadas em CardapioService. |
| 28/11 | [37ac14a](https://github.com/POO-EC-2026-2/grupo8/commit/37ac14a2b4c3f6f0092d924ace05db93a5262244) | Correção | Corrigi o carregamento das telas da cozinha, ajustando a posição dos comentários nos arquivos FXML. |
| 28/11 | [fa39abd](https://github.com/POO-EC-2026-2/grupo8/commit/fa39abd8dd4d661d3f7df11c54416d48ed474d16) | Correção | Corrigi uma variável usada em uma lambda que impedia a compilação e programei a atualização dos pedidos da cozinha a cada cinco segundos. |
| 28/11 | [1ca4ba7](https://github.com/POO-EC-2026-2/grupo8/commit/1ca4ba7c0aba7edd8179d37b71ac108e2f0a84a2) | Código | Criei o CardPedidoController, usado para exibir e controlar os cards de pedidos da cozinha. |
| 28/11 | [dfae58c](https://github.com/POO-EC-2026-2/grupo8/commit/dfae58c77d69b54cf7a415c4c7ccff762623d3a9) | Integração | Trouxe para a branch de trabalho as interfaces FXML desenvolvidas pelo Lucas, a partir da branch interfaces_lucas, para conectá-las aos controllers. |
| 28/11 | [ecf8b9c](https://github.com/POO-EC-2026-2/grupo8/commit/ecf8b9c9fc3fd3999ad5e9a07b0f3d80d9c88365) | Merge | Integrei a branch Feature-Joao à controllers-pither para reunir as alterações antes da continuidade do trabalho. |
| 26/11 | [19caa9a](https://github.com/POO-EC-2026-2/grupo8/commit/19caa9ab631ec49628dbcec9e04eba52b1166ae5) | Documentação | Atualizei o relatório individual com os controllers e commits adicionados. |
| 26/11 | [52158d0](https://github.com/POO-EC-2026-2/grupo8/commit/52158d00de0f7ccef5c947b00fb7169f2580d773) | Merge | Sincronizei a branch local controllers-pither com a versão remota antes de continuar. |
| 26/11 | [294e524](https://github.com/POO-EC-2026-2/grupo8/commit/294e524d53669ad3eeec436d8f340a05f23c0731) | Código | Criei o MesaController e conectei a tela Interface_Mesas.fxml a ele. |
| 26/11 | [9a926a6](https://github.com/POO-EC-2026-2/grupo8/commit/9a926a6c10e785c0f4d85667c0ebdcba51647d80) | Código | Criei o CardapioController e conectei a tela Interface_Cardapio.fxml, listando comidas e bebidas e atualizando quantidade e valor parcial. |
| 26/11 | [df91371](https://github.com/POO-EC-2026-2/grupo8/commit/df913714eb13286e681afb5e65151f1dc5b3f92b) | Documentação | Atualizei o relatório individual da Etapa 1. |
| 26/11 | [cac5d08](https://github.com/POO-EC-2026-2/grupo8/commit/cac5d08bbb115ab545c8a09b905eaa5afa2f1e39) | Código | Criei o TecladoVirtualController e conectei as teclas à tela do teclado virtual. |
| 25/11 | [4590c13](https://github.com/POO-EC-2026-2/grupo8/commit/4590c133616424fc0a545af5d4075adcd5d23dbc) | Documentação | Registrei e atualizei meu relatório individual no repositório. |
| 25/11 | [16863b7](https://github.com/POO-EC-2026-2/grupo8/commit/16863b72e227ff2420851170f748032f0c61baad) | Merge | Sincronizei a branch local Backend-Exp com a versão remota. |
| 25/11 | [23541aa](https://github.com/POO-EC-2026-2/grupo8/commit/23541aa451ccfb8517a29b94d3440ec8e2867e81) | Código | Criei os controllers de garçom, gerente e login e conectei as telas; implementei listagem e filtro de mesas, cadastro de mesa pelo gerente e limpeza dos campos de login. |
