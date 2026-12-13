# Relatório Individual — Projeto Final Programação Orientada á Objetos

Durante o projeto, atuei no desenvolvimento de interfaces, modelagem UML e documentação de frentes essenciais do sistema utilizando **Java (JavaFX)**, **Git/GitHub**, **VS Code** e **Scene Builder**. Dentro da divisão de tarefas do grupo, fiquei responsável pela **interface da cozinha**, pelo **sistema de autenticação** e pelos **testes de comunicação e integração da impressora térmica**.

## A interface da cozinha

- Idealizei a interface da cozinha;
- Trata-se de uma tela que ficará na cozinha do restaurante mostrando os pedidos na ordem com que eles foram efetuados, além de mostrar detalhes do pedido e um timer de quanto tempo ele está na cozinha.

<img src="Imagens/cozinha2.jpg" alt="Tela da Cozinha 1" width="250" />

- O pedido chega como `ENVIADO`; ao ser clicado, o status dele muda para `EM_PREPARO` e, depois, clicando novamente, muda para `PRONTO`.

<img src="Imagens/cozinha1.jpg" alt="Tela da Cozinha 2" width="250" />

### Sobre a infraestrutura dessa feature

- Seguindo a arquitetura MVC, a interface da cozinha foi dividida em partes, cada uma com uma responsabilidade. A View mostra os pedidos, os Controllers controlam a tela e as ações feitas pelo usuário, e os Services, DAOs e Modelos cuidam das regras e dos dados.
- A View principal está no arquivo `Interface_Cozinha.fxml`. Nele, o `BorderPane` organiza a tela, o `Label` `lblUltimoPedido` mostra um resumo dos pedidos e o `FlowPane` `painelPedidos`, dentro de um `ScrollPane`, recebe os cartões. O arquivo `CardPedido.fxml` define a estrutura visual de cada cartão: número do pedido, mesa, itens, status e tempo na cozinha.
- O controlador principal é o `CozinhaController`. Ele recebe um objeto `PedidoService` pelo método `setPedidoService` e usa esse serviço para buscar e atualizar os pedidos. Essa separação ajuda a manter cada classe responsável por uma parte do trabalho, já que o controlador trata a interação com a tela e o serviço concentra as operações relacionadas aos pedidos.
- Cada cartão tem seu próprio `CardPedidoController`. O método `exibirPedido` preenche os dados do cartão, `mostrarItens` apresenta os produtos e suas quantidades e `clicarCard` encaminha o clique para o controlador principal. O método `atualizarTempo` calcula há quanto tempo o pedido foi enviado à cozinha. Para manter esse tempo atualizado, `iniciarRelogio` executa uma atualização a cada segundo, e `pararRelogio` encerra o relógio quando o pedido é finalizado ou quando a tela é fechada.

### Fluxo principal da tela

- Quando um funcionário de cozinha acessa o sistema, o `LoginGarcomController` abre `Interface_Cozinha.fxml` e configura o `CozinhaController` com um `PedidoService`. Esse serviço recebe os DAOs necessários para consultar as comandas e os itens no banco.
- A partir daí, `iniciarAtualizacao` agenda a busca dos pedidos para acontecer de cinco em cinco segundos. Em cada ciclo, o método `consultarPedidos` chama `buscarPedidosRecentes`, do `PedidoService`. Esse método consulta as comandas pelo `ComandaDao`, seleciona as que foram enviadas à cozinha, ordena as mais recentes e busca os itens de cada comanda pelo `ItemSolicitadoDao`.
- Com os dados recebidos do banco, o `CozinhaController` chama `mostrarPedidos`. Para cada pedido, ele verifica se já existe um cartão correspondente. Se for um pedido novo, carrega o `CardPedido.fxml` e cria o objeto `CardPedidoController` daquele cartão. Se o cartão já existir, reutiliza os objetos já criados e atualiza seus dados. Depois, organiza os cartões no `FlowPane` e atualiza o texto que informa a quantidade de pedidos.
- Enquanto a tela espera a próxima consulta, o funcionário pode clicar em um cartão. O clique chega ao método `tratarCliqueNoCard`, que chama `avancarStatus`, do `PedidoService`. Depois de atualizar o status, o controlador consulta os pedidos novamente para refletir a mudança na tela. O serviço também atualiza a comanda pelo `ComandaDao`. Assim, o clique do usuário altera os dados e a atualização seguinte mostra o novo estado do pedido.

### Modelagem UML

![UML da Cozinha](Imagens/UMLcozinha1.png)

## Sistema de autenticação via hash

- Além da interface da cozinha, também trabalhei na parte de autenticação dos funcionários. A ideia é permitir que cada funcionário entre com seu e-mail e sua senha e, depois da validação, seja encaminhado para a interface correspondente ao seu nível de acesso.
- A tela de login está no arquivo `Interface_Login.fxml`. Nela, o campo de senha é do tipo `PasswordField`, e o botão “Confirmar” chama o método `confirmarLogin`, que pertence ao `LoginGarcomController`. Esse controller recebe o serviço de autenticação e envia para ele o e-mail e a senha digitados.
- No cadastro de um funcionário, o `AutenticacaoService` verifica se os campos foram preenchidos, se a senha tem pelo menos oito caracteres e se já existe alguém cadastrado com aquele e-mail. O e-mail é normalizado, removendo espaços nas pontas e deixando as letras minúsculas. Depois, o serviço cria um salt aleatório e usa o algoritmo PBKDF2 com HMAC-SHA256 para gerar o hash da senha.
- O salt é um valor aleatório criado para cada senha. Ele é usado junto com a senha no cálculo do hash e ajuda a evitar que senhas iguais gerem o mesmo resultado armazenado. Neste projeto, o salt tem 16 bytes, o cálculo usa 120 mil iterações e o resultado tem 256 bits. Ao final, o sistema empacota as informações em um texto com três partes: o número de iterações, o salt e o hash. O salt e o hash são convertidos para Base64 para que possam ser guardados como texto no banco.
- Esse processo não é uma criptografia que depois pode ser revertida para recuperar a senha. O sistema não precisa descobrir qual era a senha original; ele guarda somente o hash e, no login, calcula um novo hash usando a senha digitada e o salt armazenado. Depois compara os resultados. Se forem iguais, a senha confere. A comparação é feita com `MessageDigest.isEqual`.
- Na autenticação, o `AutenticacaoService` procura o funcionário pelo e-mail usando o `FuncionarioDao`. Se não encontrar o cadastro ou se o hash não corresponder à senha digitada, o método `autenticar` retorna que o acesso não foi validado. O controller mostra a mensagem “E-mail ou senha inválidos”. Se estiver tudo correto, o serviço retorna o objeto `Funcionario` e o `LoginGarcomController` usa o nível de acesso desse objeto para abrir a tela adequada: cozinha, garçom ou gerente.
- A separação das responsabilidades também aparece nesse fluxo. O arquivo FXML define a tela; o `LoginGarcomController` recebe os dados e controla a resposta visual; o `AutenticacaoService` concentra as regras de cadastro, hash e validação; o `FuncionarioDao` consulta e grava os dados; e o modelo `Funcionario` representa o cadastro do funcionário, incluindo seu e-mail, nível de acesso e hash da senha.
- Assim, no cadastro, o DAO cria o registro com o hash; no login, ele busca o funcionário pelo e-mail e o serviço valida a senha. O `FuncionarioDao` também possui métodos para atualizar e excluir registros, embora essas operações não façam parte do fluxo de login descrito aqui. Na inicialização, a classe `Main` prepara as tabelas e cria contas de demonstração pelo mesmo serviço de autenticação, para que as senhas também passem pelo processo de geração do hash.

### Modelagem UML

![UML de Login](Imagens/LoginUML1.png)

## Funcionalidade de impressão térmica

- Além dos testes iniciais de comunicação com a impressora, participei da integração da impressão ao Atlas. A funcionalidade atende dois momentos: o envio dos pedidos para preparo na cozinha e a solicitação da pré-conta de uma mesa. Os pedidos são direcionados à impressora da cozinha e as contas à impressora de contas.
- Quando o garçom confirma os itens, o sistema os registra na comanda, envia o pedido para a cozinha e solicita a impressão da guia de preparo. Ela apresenta data e horário, número da comanda e da mesa, nome do atendente e itens com suas quantidades. Quando um funcionário solicita a pré-conta, o sistema atualiza o estado da comanda e imprime os itens e valores, subtotal, eventual desconto, gorjeta de 10% e total com gorjeta.
- A integração segue a separação MVC usada no projeto: o `ImpressoraController` recebe as solicitações das telas e as encaminha ao `ImpressoraService`, que monta os documentos e concentra a comunicação ESC/POS. Ao imprimir a conta, o serviço consulta o `ItemSolicitadoDao` para obter os itens da comanda. Para o pedido, usa `/dev/impressora_cozinha`; para a conta, `/dev/impressora_contas`. Os fluxos são fechados com `try-with-resources`.
- No Linux usado nos testes, foram avaliadas a escrita direta no dispositivo USB, as filas do CUPS e a biblioteca `escpos-coffee`. A solução integrada escreve diretamente no dispositivo, usando links simbólicos configurados por regras do `udev` para manter nomes de acesso estáveis. A associação depende das regras e portas USB configuradas na máquina, além das permissões de acesso aos dispositivos.
- Como o texto ESC/POS enviado como caracteres apresentou problemas de acentuação durante os testes, no Atlas as linhas são desenhadas em imagens monocromáticas e enviadas como imagem raster. O logotipo também é impresso como imagem. Ao final, o serviço avança o papel e envia o comando de corte.
- A chamada de impressão acontece depois que o pedido ou a solicitação de pré-conta foi registrado. Se a impressora estiver indisponível ou ocorrer outro erro, a tela avisa o funcionário; o registro no sistema permanece salvo. A validação com impressoras físicas descrita no relatório específico foi feita no ambiente Linux utilizado nos testes. Isso documenta os equipamentos e a configuração testados, sem afirmar que a instalação de hardware em outro ambiente foi reproduzida.

### Modelagem UML

- O UML á seguir demosntra o fluxo de trabalho do codigo, além de explicitar o funcionamento dos métodos e a divisão em arquitetura MVC e lógica de try catch.
![UML de impressão](Imagens/UMLimpressao.png)

### Exemplo do resultado
- As imagens de uma comanda e uma conta impressas impressas.
<img src="Imagens/comandaAtlas.jpeg" alt="Comanda Atlas" width="250" />
<img src="Imagens/contaAtlas.jpeg" alt="Conta Atlas" width="250" />

## Outras contribuições

- Além disso, realizei outros commits de adequações estruturais e correções de bugs em funcionalidades desenvolvidas por outros colegas do grupo, contribuindo para a integração na branch `main`.
- Também pesquisei e testei a comunicação em Java com a impressora térmica, e integrei a funcionalidade de impressão aos fluxos de pedidos e pré-conta descritos acima.
