# Relatório Individual – Lucas Póvoa Santiago

## 1. Introdução ao projeto

O objetivo do projeto é desenvolver um sistema que permita a um restaurante conectar as atividades de seus funcionários e acompanhá-las de maneira mais prática. Assim, os principais agentes do projeto — garçons, gerentes e cozinheiros/barmen — conseguem realizar suas funções de maneira integrada, aumentando a eficiência e a simplicidade do trabalho.

Como o sistema será utilizado por indivíduos com diferentes formações e origens, a aplicação deve se limitar às funções mais relevantes para cada cargo, de forma a tornar o manuseio simples e acessível.

A fim de atingir esses objetivos e agilizar o desenvolvimento, cada integrante do grupo ficou responsável por uma parte do projeto. As principais funções divididas entre os participantes foram: desenvolvimento do Front-End, desenvolvimento do Back-End, integração e testes.

## 2. Responsabilidades individuais

Minha atuação no projeto ficou dividida em duas partes: desenvolver o Front-End e testar os códigos em busca de erros. Assim, fiquei responsável pelo desenvolvimento das interfaces com as quais o usuário irá interagir, respeitando os objetivos da aplicação e considerando sua aplicabilidade em um cenário real. Na primeira etapa do projeto, não tive tempo para fazer os testes.

## 3. Desenvolvimento

Para desenvolver interfaces de interação com o usuário, é necessário determinar que tipos de pessoas utilizarão a ferramenta. Possuem muito ou pouco domínio tecnológico? Estão familiarizadas com sistemas digitais? Estão acostumadas com formatos e padrões comuns da internet, como regiões de busca, design e lógica de navegação? A escolha foi elaborar interfaces voltadas a pessoas que não possuem muita experiência com aparelhos tecnológicos, priorizando simplicidade, poucos elementos visuais e uma apresentação limpa.

Foram desenvolvidas interfaces para três categorias principais de funcionários: garçom, gerente e cozinheiro/barman. Cada uma possui interfaces próprias, com funções e características específicas. A interface do garçom simula uma aplicação mobile, levando em consideração que esse funcionário é aquele que mais permanece em movimento dentro de um restaurante. Já o gerente e o cozinheiro/barman receberam interfaces desktop. O gerente apresenta, em sua maioria, as mesmas funções do garçom, mas, devido à diferença hierárquica, é capaz de executar algumas ações adicionais. As interfaces do cozinheiro e do barman permitem a visualização de suas tarefas e dos pedidos recebidos, podendo ser exibidas em uma TV ou em uma tela maior, visto que foi implementada uma função de adaptação ao tamanho da tela.

![Diagrama de uso - Garçom](Imagens/Diagrama_Uso_Garcom.png)

*Figura 1 – Diagrama de casos de uso do funcionário Garçom.*

![Diagrama de uso - Gerente](Imagens/Diagrama_Uso_Gerente.png)

*Figura 2 – Diagrama de casos de uso do funcionário Gerente.*

![Diagrama de uso - Cozinha](Imagens/Diagrama_Uso_Cozinha.png)
![Diagrama de uso - Bar](Imagens/Diagrama_Uso_Bar.png)

*Figura 3 e 4– Diagramas de casos de uso dos funcionários da Cozinha e do Bar.*

Os commits mais relevantes foram os seguintes:

![Commit 1](Imagens/Commits1.png)
![Commit 2](Imagens/Commits2.png)
![Commit 3](Imagens/Commits3.png)

*Figuras 5,6 e 7 - Principais commits.*

O registro geral de commits, com adições, remoções e alterações nas interfaces e arquivos são estes: 
![Registro de Commits](Imagens/Registro_Commits1.png)
![Registro de Commits](Imagens/Registro_Commits2.png)

*Figuras 8 e 9, respectivamente - Registro de commits

A maior dificuldade durante o desenvolvimento foi elaborar cards simples para a visualização dos usuários e posicioná-los corretamente nas interfaces, além de me organizar para fazer os testes necessários no código gerado pelos integrantes do grupo. A ferramenta utilizada, Scene Builder, apresenta algumas restrições, que só foram superadas após pesquisas e testes. Outra dificuldade foi adaptar as interfaces ao modelo mobile do garçom, devido à necessidade de trabalhar com uma tela mais rígida em suas dimensões e com funcionalidades próprias.

O resultado final não é definitivo. Caso haja necessidade de alterações em função de alguma limitação ou de mudanças no código e/ou na lógica de utilização, as interfaces poderão ser modificadas.

## 4. Estudos e conhecimentos aplicados

Como o projeto faz parte da disciplina de Programação Orientada a Objetos, foi necessário estudar diferentes aspectos da linguagem Java para dar continuidade ao desenvolvimento do sistema. Embora minha função tenha ficado relativamente restrita nesta primeira etapa da atividade, também foi necessário estudar conceitos como MVC, SQLite, ORMLite e DAO, a fim de auxiliar os outros integrantes do grupo no desenvolvimento do código, oferecendo ideias e alternativas tanto em casos de erros de compilação quanto durante a elaboração da lógica da aplicação.

Dessa forma, consegui acompanhar o trabalho dos outros integrantes, responsáveis pelo desenvolvimento dos Controllers, pela elaboração das regras da camada Service — cuja função é evitar que a lógica de negócios fique concentrada exclusivamente nos Controllers — e pela comunicação com o banco de dados SQLite por meio de DAO e da biblioteca ORMLite.

As principais ferramentas utilizadas foram o Scene Builder, para o desenvolvimento das interfaces, e o VS Code, para a visualização e edição do código. Também houve pequenos usos do BlueJ para visualizar a divisão de classes e compartilhar a ferramenta utilizada por outros integrantes. Além disso, foi necessário utilizar o repositório do GitHub para organizar a produção de cada participante do grupo, tornando necessário familiarizar-me com conceitos como commit, push, criação de branches e merge, além da elaboração de documentação em formato Markdown.

## 5. Resultado

Na primeira etapa do projeto, foi possível finalizar todas as interfaces principais, mas não consegui realizar testes significativos. Todos os principais agentes do sistema tiveram suas interfaces concluídas. As principais dificuldades foram superadas de alguma forma, seja por meio da correção dos erros, seja pela busca de alternativas mais viáveis, como no caso dos cards.

Considero que, ao final dessa primeira etapa, adquiri boa proficiência no uso do GitHub e do Scene Builder, além de uma boa quantidade de conhecimentos teóricos sobre assuntos abordados nas aulas da disciplina de Programação Orientada a Objetos, como MVC, banco de dados SQLite e a biblioteca ORMLite.

Para a proxima etapa do projeto, devo testar o código gerado pelos outras participantes e sugerir correções caso necessário.