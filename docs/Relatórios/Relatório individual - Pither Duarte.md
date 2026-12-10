# Relatório individual — Pither Duarte

**Pither Mikael Gonçalves Duarte** ([pitherduarte](https://github.com/POO-EC-2026-2/grupo8/commits/controllers-pither/?author=pitherduarte))  
Matrícula: **202600679**  
**Etapa 1 — atualizado em 05/12/2026**

## 1. Atribuição de cargo e tarefas

No começo do projeto, minha participação seria mais voltada ao desenvolvimento do front-end e à engenharia de software. A proposta inicial era maior, com aplicações e serviços separados. Depois que o escopo foi simplificado para um sistema monolítico, que simula localmente as diferentes áreas de um restaurante, a equipe reorganizou a divisão de trabalho.

Com essa mudança, passei a ficar responsável principalmente pela **criação dos controllers e pela integração entre as partes**. Na prática, isso significou conectar as telas FXML aos controllers, implementar os eventos e a navegação e fazer a comunicação com os models, services e DAOs desenvolvidos pela equipe.

A maior parte das interfaces visuais ficou com o Lucas. Minha responsabilidade foi fazer essas telas funcionarem com o restante do sistema, ajustando os controllers e as chamadas necessárias conforme as outras partes eram desenvolvidas.

## 2. Contribuição de acordo com a atribuição

Durante esta etapa, criei e conectei controllers para as áreas de login, garçom, gerente, mesas, cardápio, teclado virtual, cozinha e interface mobile do garçom. Também implementei a navegação entre telas e conectei ações da interface aos serviços responsáveis pelos dados.

Entre os principais fluxos em que trabalhei estão a consulta e seleção de mesas, a exibição do cardápio, o registro e a visualização de pedidos, o acompanhamento dos pedidos na cozinha e a consulta da pré-conta e do total da comanda. Também ajustei o fechamento da comanda e a atualização do estado da mesa.

**Três commits que representam bem essa parte do trabalho:**

1. [23541aa — Adiciona controllers de garçom, gerente e login](https://github.com/POO-EC-2026-2/grupo8/commit/23541aa451ccfb8517a29b94d3440ec8e2867e81): criei os controllers iniciais de garçom, gerente e login e conectei as respectivas telas. Implementei a listagem e o filtro de mesas, o cadastro de mesa pelo gerente e a limpeza dos campos de login.
2. [fa39abd — Corrige o CozinhaController e agenda a busca de pedidos](https://github.com/POO-EC-2026-2/grupo8/commit/fa39abd8dd4d661d3f7df11c54416d48ed474d16): corrigi uma variável usada em uma lambda que impedia a compilação e programei a atualização da lista de pedidos da cozinha a cada cinco segundos.
3. [5cceb82 — Corrige o total e o fechamento da comanda](https://github.com/POO-EC-2026-2/grupo8/commit/5cceb8272204193218b8c69d5e584cbcd9a9842c): ajustei o cálculo do total para somar os itens registrados, tratei comandas abertas e com pagamento pendente e atualizei a mesa para o estado LIVRE depois do fechamento.

### Organização do desenvolvimento

Como os controllers dependiam de interfaces, services e métodos que também estavam sendo desenvolvidos e atualizados pelos outros integrantes, preferi avançar primeiro na minha cópia local. Fui implementando e organizando os commits em dias diferentes, acompanhando a evolução dessas partes. O objetivo era deixar os controllers e os principais fluxos funcionando com as implementações disponíveis e reduzir a necessidade de refazê-los a cada alteração nas telas ou nos services. Assim, se algum método fosse acrescentado ou modificado, ou se surgisse uma nova implementação em uma dessas partes, a intenção era que os ajustes nos controllers fossem pontuais, sem precisar refazer repetidamente a integração ou alterar várias partes do sistema. Depois, com essa base mais estável, reuni as alterações para integrar e testar o conjunto.

No conjunto de alterações publicado em 28/11, por exemplo, boa parte do código já estava pronta na cópia local. Os commits foram organizados por assunto antes de serem enviados ao repositório. Por isso, a data em que um conjunto de alterações apareceu no GitHub não representa necessariamente o dia em que comecei a desenvolver cada parte.

### O que mudou e o que ficou pendente

A principal mudança em relação à ideia inicial foi que não fiquei responsável por desenvolver a maior parte das interfaces visuais. Essa parte foi concentrada no trabalho do Lucas; fiquei com os controllers e com a ligação dessas telas ao restante do sistema.

Também não considero concluída a validação de todos os fluxos apenas porque os controllers foram implementados. Para a próxima etapa, ainda será necessário testar o sistema de ponta a ponta, principalmente a sequência entre login, seleção de mesa, inclusão de itens, envio e atualização de pedidos na cozinha, consulta pelo mobile, pagamento e fechamento da comanda.

Uma das maiores dificuldades foi trabalhar com partes que evoluíam ao mesmo tempo. Quando interfaces, services ou métodos dos DAOs mudavam, era necessário conferir se os controllers continuavam compatíveis. Também precisei corrigir problemas específicos de carregamento de FXML e de compilação, além de atualizar chamadas depois da padronização dos métodos dos DAOs.

## 3. Contribuição além do atribuído

Além da criação dos controllers e da integração das telas, também fiz ajustes em outras partes do sistema que eram necessários para que os módulos funcionassem juntos:

- **DAOs e services:** padronizei nomes de métodos dos DAOs para inglês e atualizei as chamadas correspondentes nos services e nos testes. Isso foi feito nos commits [13bfda4](https://github.com/POO-EC-2026-2/grupo8/commit/13bfda4043dfff6206f351f856f8bd7fc58f6266), [086d8ad](https://github.com/POO-EC-2026-2/grupo8/commit/086d8adf51772edda5125215f265d3f46ce19f23), [a1b99fc](https://github.com/POO-EC-2026-2/grupo8/commit/a1b99fc1fc2c9f5e8a6ed9beb5086a980078f6bf) e [f0aa553](https://github.com/POO-EC-2026-2/grupo8/commit/f0aa5533a399343aa2484c2fcee44e85d7034fcd).
- **Persistência dos pedidos:** ajustei a relação entre os itens solicitados e os modelos de alimentos e bebidas, incluindo as alterações necessárias no banco de dados ([5841a2d](https://github.com/POO-EC-2026-2/grupo8/commit/5841a2daa7358c0b9368e4501cad40fa307373fd)).
- **Dados iniciais:** trabalhei na criação e inclusão de registros iniciais de mesas e produtos para permitir que o sistema tivesse dados ao ser iniciado ([7d0744d](https://github.com/POO-EC-2026-2/grupo8/commit/7d0744df3e6c1ff426fc28e360474f7402ffbcf7) e [d5564e2](https://github.com/POO-EC-2026-2/grupo8/commit/d5564e2dce3ada95902ff30e8b7153c20107b2dd)).
- **Integração do trabalho dos colegas:** trouxe para minha branch as interfaces FXML desenvolvidas pelo Lucas e conectei essas telas aos controllers ([dfae58c](https://github.com/POO-EC-2026-2/grupo8/commit/dfae58c77d69b54cf7a415c4c7ccff762623d3a9)). Também integrei a branch `Feature-Joao` à `controllers-pither` ([ecf8b9c](https://github.com/POO-EC-2026-2/grupo8/commit/ecf8b9c9fc3fd3999ad5e9a07b0f3d80d9c88365)) e fiz os ajustes necessários para compatibilizar as partes.
- **Correções para o grupo:** resolvi problemas que impediam o carregamento das telas da cozinha e a compilação do controller, além de ajustar a atualização dos pedidos. Essas correções permitiram que a integração avançasse sem deixar esses problemas para os outros integrantes resolverem depois.

Também atualizei documentos do projeto e meu relatório individual durante o desenvolvimento. O histórico completo dos commits está listado ao final.

## 4. Considerações gerais

Durante esta etapa, aprendi mais sobre a ligação entre FXML e controllers, tratamento de eventos, navegação no JavaFX e comunicação entre controllers, services e DAOs. Também tive contato mais direto com a parte de integração do projeto: trabalhar com branches diferentes, incorporar código de outras pessoas e ajustar incompatibilidades sem perder o que já estava funcionando.

Para a próxima etapa, ficam como prioridades executar uma compilação limpa, testar os acessos de cada perfil e percorrer os principais fluxos do sistema de ponta a ponta. Também será necessário conferir a persistência dos pedidos e dos dados iniciais, verificar se a atualização da cozinha acompanha corretamente as mudanças e testar o fechamento das comandas e a liberação das mesas.

**Concluindo, nesta primeira etapa minha principal contribuição foi transformar as interfaces e partes desenvolvidas separadamente em funcionalidades conectadas por controllers.** Além de criar esses controllers, fiz ajustes em DAOs, services e persistência quando eram necessários para a integração. A base dos principais fluxos foi iniciada; a próxima etapa será concentrada em completar os pontos pendentes e validar o funcionamento conjunto do sistema.

## Registro completo dos commits

Abaixo estão os **46 commits que fiz na branch `controllers-pither` até 05/12/2026**, com uma descrição do que implementei, corrigi ou integrei em cada um. [Ver a lista completa dos meus commits no GitHub](https://github.com/POO-EC-2026-2/grupo8/commits/controllers-pither/?author=pitherduarte).

| Data | Commit | Tipo | O que fiz |
| --- | --- | --- | --- |
| 05/12 | [27c1939](https://github.com/POO-EC-2026-2/grupo8/commit/27c1939ccd619acffbffa4a7ca8ba3d89a069f86) | Documentação | Corrigi a identificação dos integrantes e a grafia dos nomes no README do projeto. |
| 05/12 | [5c498ab](https://github.com/POO-EC-2026-2/grupo8/commit/5c498abab5238c2a0d11c8b6900ed98a4aacef22) | Limpeza | Removi o `LoginCozinhaController`, que estava vazio. |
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
| 28/11 | [f0aa553](https://github.com/POO-EC-2026-2/grupo8/commit/f0aa5533a399343aa2484c2fcee44e85d7034fcd) | Integração | Padronizei em inglês os métodos de `ComandaDao` e `ItemSolicitadoDao` e atualizei suas chamadas nos services. |
| 28/11 | [a1b99fc](https://github.com/POO-EC-2026-2/grupo8/commit/a1b99fc1fc2c9f5e8a6ed9beb5086a980078f6bf) | Integração | Corrigi os métodos de `MesaDao` e atualizei as chamadas correspondentes em `MesaService` e `ComandaService`. |
| 28/11 | [086d8ad](https://github.com/POO-EC-2026-2/grupo8/commit/086d8adf51772edda5125215f265d3f46ce19f23) | Integração | Ajustei os métodos dos DAOs de funcionário, garçom e gerente e atualizei os usos correspondentes. |
| 28/11 | [13bfda4](https://github.com/POO-EC-2026-2/grupo8/commit/13bfda4043dfff6206f351f856f8bd7fc58f6266) | Integração | Ajustei os métodos dos DAOs de alimento e bebida e suas chamadas em `CardapioService`. |
| 28/11 | [37ac14a](https://github.com/POO-EC-2026-2/grupo8/commit/37ac14a2b4c3f6f0092d924ace05db93a5262244) | Correção | Corrigi o carregamento das telas da cozinha, ajustando a posição dos comentários nos arquivos FXML. |
| 28/11 | [fa39abd](https://github.com/POO-EC-2026-2/grupo8/commit/fa39abd8dd4d661d3f7df11c54416d48ed474d16) | Correção | Corrigi uma variável usada em uma lambda que impedia a compilação e programei a atualização dos pedidos da cozinha a cada cinco segundos. |
| 28/11 | [1ca4ba7](https://github.com/POO-EC-2026-2/grupo8/commit/1ca4ba7c0aba7edd8179d37b71ac108e2f0a84a2) | Código | Criei o `CardPedidoController`, usado para exibir e controlar os cards de pedidos da cozinha. |
| 28/11 | [dfae58c](https://github.com/POO-EC-2026-2/grupo8/commit/dfae58c77d69b54cf7a415c4c7ccff762623d3a9) | Integração | Trouxe para a branch de trabalho as interfaces FXML desenvolvidas pelo Lucas, a partir da branch `interfaces_lucas`, para conectá-las aos controllers. |
| 28/11 | [ecf8b9c](https://github.com/POO-EC-2026-2/grupo8/commit/ecf8b9c9fc3fd3999ad5e9a07b0f3d80d9c88365) | Merge | Integrei a branch `Feature-Joao` à `controllers-pither` para reunir as alterações antes da continuidade do trabalho. |
| 26/11 | [19caa9a](https://github.com/POO-EC-2026-2/grupo8/commit/19caa9ab631ec49628dbcec9e04eba52b1166ae5) | Documentação | Atualizei o relatório individual com os controllers e commits adicionados. |
| 26/11 | [52158d0](https://github.com/POO-EC-2026-2/grupo8/commit/52158d00de0f7ccef5c947b00fb7169f2580d773) | Merge | Sincronizei a branch local `controllers-pither` com a versão remota antes de continuar. |
| 26/11 | [294e524](https://github.com/POO-EC-2026-2/grupo8/commit/294e524d53669ad3eeec436d8f340a05f23c0731) | Código | Criei o `MesaController` e conectei a tela `Interface_Mesas.fxml` a ele. |
| 26/11 | [9a926a6](https://github.com/POO-EC-2026-2/grupo8/commit/9a926a6c10e785c0f4d85667c0ebdcba51647d80) | Código | Criei o `CardapioController` e conectei a tela `Interface_Cardapio.fxml`, listando comidas e bebidas e atualizando quantidade e valor parcial. |
| 26/11 | [df91371](https://github.com/POO-EC-2026-2/grupo8/commit/df913714eb13286e681afb5e65151f1dc5b3f92b) | Documentação | Atualizei o relatório individual da Etapa 1. |
| 26/11 | [cac5d08](https://github.com/POO-EC-2026-2/grupo8/commit/cac5d08bbb115ab545c8a09b905eaa5afa2f1e39) | Código | Criei o `TecladoVirtualController` e conectei as teclas à tela do teclado virtual. |
| 25/11 | [4590c13](https://github.com/POO-EC-2026-2/grupo8/commit/4590c133616424fc0a545af5d4075adcd5d23dbc) | Documentação | Registrei e atualizei meu relatório individual no repositório. |
| 25/11 | [16863b7](https://github.com/POO-EC-2026-2/grupo8/commit/16863b72e227ff2420851170f748032f0c61baad) | Merge | Sincronizei a branch local `Backend-Exp` com a versão remota. |
| 25/11 | [23541aa](https://github.com/POO-EC-2026-2/grupo8/commit/23541aa451ccfb8517a29b94d3440ec8e2867e81) | Código | Criei os controllers de garçom, gerente e login e conectei as telas; implementei listagem e filtro de mesas, cadastro de mesa pelo gerente e limpeza dos campos de login. |
