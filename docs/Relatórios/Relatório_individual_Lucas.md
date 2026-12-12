# Relatório Individual – Lucas Póvoa Santiago

## 1. Introdução ao projeto

O objetivo do projeto é desenvolver um sistema que permita a um restaurante conectar as atividades de seus funcionários e acompanhá-las de maneira mais prática. Assim, os principais agentes do projeto — garçons, gerentes e cozinheiros/barmen — conseguem realizar suas funções de maneira integrada, aumentando a eficiência e a simplicidade do trabalho.

Como o sistema será utilizado por indivíduos com diferentes formações e níveis de familiaridade com a tecnologia, a aplicação deve se limitar às funções mais relevantes para cada cargo, de forma a tornar seu manuseio simples e acessível.

A fim de atingir esses objetivos e agilizar o desenvolvimento, cada integrante do grupo ficou responsável por uma parte do projeto. As principais funções divididas entre os participantes foram: desenvolvimento do Front-End, desenvolvimento do Back-End, integração e testes.

## 2. Responsabilidades individuais

Durante a realização do projeto, minhas responsabilidades se dividiram entre projetar e desenvolver as interfaces responsáveis pela interação com o usuário e testar a aplicação e os componentes do sistema produzidos pelos outros integrantes do grupo. Assim, meu papel consistiu em pensar na melhor forma de interação entre o usuário e o aplicativo, além de identificar possíveis erros durante os testes.

## 3. Desenvolvimento

Para desenvolver interfaces de interação com o usuário, é necessário determinar que tipos de pessoas utilizarão a ferramenta. Possuem muito ou pouco domínio tecnológico? Estão familiarizadas com sistemas digitais? Estão acostumadas com formatos e padrões comuns da internet, como campos de busca, elementos de design e lógicas de navegação? A escolha foi elaborar interfaces voltadas a pessoas que não possuem muita experiência com aparelhos tecnológicos, priorizando a simplicidade, poucos elementos visuais e uma apresentação limpa.

Foram projetadas interfaces que simulam o comportamento e as funções de três perfis de funcionários: garçom, gerente e cozinha/bar. O garçom precisa ter acesso ao cardápio e à lista de mesas existentes, com a possibilidade de abrir uma comanda, realizar pedidos à cozinha e efetuar o pagamento de uma comanda. O gerente acumula as mesmas funcionalidades do garçom, além de poder criar ou excluir mesas, aplicar descontos a comandas e adicionar ou remover itens do cardápio. Em geral, todas as operações disponíveis ao garçom também podem ser realizadas pelo gerente. Já a interface da cozinha/bar se resume ao recebimento dos pedidos feitos pelos garçons e gerentes, organizando-os em uma lista para auxiliar na produção dos itens solicitados.

Todo o desenvolvimento foi realizado em Java, utilizando ferramentas e tecnologias como Scene Builder, Maven e a biblioteca ORMLite, entre outras.

Assim, dentre todas as minhas realizações durante o projeto, as principais consistem em:

![Commit 1](Imagens/Commits1.png)
--
![Commit 2](Imagens/Commits2.png)
--
![Commit 3](Imagens/Commits3.png)
--
![Commit 4](Imagens/Commits4.png)
--
![Commit 5](Imagens/Commits5.png)
--
![Commit 6](Imagens/Commits6.png)


*Figuras 1,2,3,4,5 e 6 - Principais commits.*

As figuras 1, 2 e 3 estão relacionadas ao desenvolvimento das principais interfaces utilizadas ao longo do projeto, incluindo o envio dos arquivos das interfaces do gerente, do garçom e da cozinha/bar. O desenvolvimento dessas interfaces levou em conta as necessidades de cada usuário, com botões facilmente visíveis e pouca informação na tela, além da seleção de cores que proporcionasse um bom contraste entre o fundo e as regiões de interação. As maiores diferenças ocorrem entre as interfaces do gerente e da cozinha/bar e as interfaces do garçom. Isso decorre do fato de que o garçom foi idealizado para operar em um celular; portanto, suas interfaces se adequam ao formato mobile, com maior restrição de espaçamento. As principais dificuldades encontradas durante a elaboração das interfaces foram a personalização de certas partes específicas, que só poderia ser feita por meio da alteração direta do arquivo FXML da interface, e a padronização da atribuição de IDs e de onAction a cada elemento. Dessa forma, vários erros foram cometidos e corrigidos devido a declarações incorretas desses atributos e de seus respectivos Controllers.

Em seguida, as figuras 4 e 5 demonstram os commits realizados para corrigir erros encontrados durante os testes. Os erros, embora impedissem a compilação do código, exigiam apenas correções simples nos parâmetros dos métodos e a adição dos imports necessários que estavam ausentes. Além disso, criou-se uma lógica que permite ao gerente acessar o cardápio diretamente pela interface intermediária criada anteriormente, agilizando seu acesso e adicionando botões que seriam futuramente responsáveis por adicionar e remover itens do cardápio. Para evitar a ocorrência de erros, estipulou-se uma lógica em que, dependendo de como o gerente acessasse o cardápio, determinados botões ficariam indisponíveis.

A figura 6 está relacionada ao desenvolvimento de um Controller e à alteração da lógica de uma das interfaces. Com essa atualização, tornou-se possível ao gerente adicionar e remover itens do cardápio por meio de uma interface própria, funcionalidade que anteriormente já estava prevista na lógica do sistema, mas ainda não possuía uma interface correspondente nem os Controllers necessários para a navegação e a integração entre os botões. Isso foi feito aproveitando os códigos já existentes nos Services e integrando-os ao novo Controller da interface, que passou a contar com os botões necessários para realizar essas ações. Assim como antes, a declaração indevida de IDs e de onAction tornou o trabalho mais longo, e alguns testes precisaram ser repetidos para garantir a compilação e o funcionamento correto da lógica de navegação.

## 4. Estudos e conhecimentos aplicados

Como o projeto faz parte da disciplina de Programação Orientada a Objetos, foi necessário estudar diferentes aspectos da linguagem Java para dar continuidade ao desenvolvimento do sistema. Embora minha função tenha ficado voltada ao desenvolvimento das interfaces, também foi necessário estudar conceitos como MVC, SQLite, ORMLite e DAO, a fim de auxiliar os outros integrantes do grupo no desenvolvimento do código, oferecendo ideias e alternativas tanto em situações de erros de compilação quanto durante a elaboração da lógica da aplicação.

Dessa forma, consegui acompanhar o trabalho dos outros integrantes, responsáveis pelo desenvolvimento dos Controllers, pela elaboração das regras da camada Service — cuja função é evitar que a lógica de negócios fique concentrada exclusivamente nos Controllers — e pela comunicação com o banco de dados SQLite por meio de DAO e da biblioteca ORMLite.

As principais ferramentas utilizadas foram o Scene Builder, para o desenvolvimento das interfaces, e o VS Code, para a visualização e edição do código. Também houve pequenos usos do BlueJ para visualizar a divisão de classes e compartilhar a ferramenta utilizada por outros integrantes. Além disso, foi necessário utilizar o repositório do GitHub para organizar a produção de cada participante do grupo, tornando necessário familiarizar-me com conceitos como commit, push, criação de branches e merge, além da elaboração de documentação em formato Markdown.

## 5. Resultado

Com o desenvolvimento e as alterações realizadas, o protótipo do sistema de restaurante encontra-se funcional, com a navegação entre interfaces, a lógica de negócios e a persistência no banco de dados integradas e operacionais. Durante a realização do projeto, foi possível estudar, compreender e aplicar os conteúdos vistos nas aulas de Programação Orientada a Objetos, tais como hierarquia, herança, polimorfismo, JavaFX, SQLite, operações CRUD, MVC e a biblioteca ORMLite, entre outros.

A realização deste projeto me permitiu compreender a complexidade envolvida não apenas na criação de uma tela, mas também na organização do funcionamento interno e de sua integração com o sistema propriamente dito, além da necessidade de considerar a forma como um usuário qualquer utilizará o programa. Ao final do projeto, passei a ter uma compreensão muito maior sobre as diferentes camadas existentes em um projeto de desenvolvimento de software em Java, em comparação com o início do trabalho.

