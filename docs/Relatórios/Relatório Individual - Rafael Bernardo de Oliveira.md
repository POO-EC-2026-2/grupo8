# Relatório Individual - Rafael Bernardo de Oliveira

## 1. Introdução ao projeto

Esse projeto possui como objetivo criar um sistema de gerenciamento de pedidos para um restaurante de forma simples, funcional e prototípica, tendo em vista o que se espera de alunos do segundo semestre na disciplina de Programação Orientada a Objetos[cite: 1].

Nesse sentido, o projeto serviu para aprender de forma efetiva a usar o GitHub, a conhecer conceitos de arquitetura de software e desenvolver o trabalho em equipe[cite: 1]. Além disso, eu pude aprender a trabalhar com o java de forma um pouco melhor, já que antes do início da graduação já vinha estudando o ecossistema[cite: 1].

No projeto, há herança de classes, uso da arquitetura MVC, uso do ORMLite, a expansão da arquitetura padrão MVC com o package DAO e Services, adicionando duas camadas a mais na divisão de tarefas das classes e objetos[cite: 1]. Ademais, essa aplicação é um monolito simples que foi simplificado por recomendações do professor, já que a ideia inicial era criar um sistema complexo com desktop, web e mobile, usando MQTT e integração ao hardware com uma impressora térmica[cite: 1].

---

## 2. Responsabilidades Individuais

As minhas responsabilidades no projeto foram sobretudo gerenciais e de distribuição de tarefas, além da revisão e integração entre todos os desenvolvedores[cite: 1].

Como líder, eu criei toda a modelagem inicial, presente atualmente na classe model[cite: 1]. Como o professor criou o nosso repositório no final do semestre, e já tínhamos o nosso repositório, eu, no meu commit inicial, subi todo o código que eu tinha desenvolvido[cite: 1]. Esse código pode ser visto nesse repositório, o qual eu usei antes do criado pelo professor Akira:
https://github.com/rafaoliveira-developer/Restaurant-system-POOWork[cite: 1, 2]

Nesse projeto, as funções iniciais, modelagem inicial foi toda feita por mim[cite: 2].

Estudei também um tipo de classe em java chamada Enum que instancia variáveis com valores já predefinidos na classe o que foi útil para definir categorias de produtos, de preparação de pedidos e de nível de acesso de funcionários[cite: 2].

Logo após a criação do repositório pelo professor Akira, eu commitei o código que eu tinha e comecei colocando o ORMLite e o Maven, que eu preferi usar na minha máquina por facilitar algumas partes técnicas, como o uso do javafx e do ORMLite, além de permitir testar o código de uma maneira mais simples, dada o tamanho e a complexidade do projeto[cite: 2].

Após isso, após pesquisar, eu decidi criar um pacote extra que não está presente na arquitetura MVC original[cite: 2]. Esse pacote chama-se DAO (Data Access Object) e funciona como um CRUD para as diversas classes que são instanciadas no projeto, separando essa função do controller original da arquitetura MVC[cite: 2].

![Captura de tela dos arquivos do pacote DAO no GitHub](<Imagens/Captura de tela 2026-12-05 200217.png>)


Dente esses DAOs, Alimento e Bebida foram feitos integralmente por mim[cite: 2]. Além de criar os files que seriam utilizados e feitos pelos outros membros[cite: 2]. Assim, com esse modelo feito por mim, meu colega, Gabriel, e sob a minha tutoria e orientação pode criar outros DAOs para o projeto[cite: 2, 3]. Depois disso eu testei os CRUDs[cite: 3].

Em seguida, eu separei o projeto seguindo o MVC, mas com algumas adições:
* Modelos
* Views
* Controller
* Services
* DAO[cite: 3]

A camada Service foi uma arquitetura sugerida por mim, a sua função é receber do controller as ações do usuário, fazer as operações lógicas do projeto e chamar o pacote DAO e Modelos do projeto[cite: 3]. Assim, essa arquitetura serviu para reduzir a complexidade de concentrar todas as operações gerenciais e operacionais na classe controller, a qual ficou responsável por apenas receber as ações do usuário[cite: 3].

Assim, eu deleguei para os meus colegas Gabriel e João Uchoa fazerem os services do projeto, sinalizando para cada um quais services o projeto deveria conter e qual a funcionalidade de cada um[cite: 3]. Além disso, eu pude testar os services feito por eles, bem como revisar problemas nos commits iniciais feitos por eles, como erros de compilação, erros de modelagem do banco de dados e de lógica, avançando em mais uma etapa do projeto[cite: 3].

Também passei para o meu colega Pither o desenvolvimento dos controllers, que receberiam as ações do usuário e seriam mandados ao service[cite: 3].

Após essas tarefas, demos uma pequena pausa para nos dedicarmos a semana de provas final, a qual foi bastante exigente[cite: 3]. No entanto, diria que o trabalho nessa altura já estava cerca de 50-60% pronto[cite: 3].

Após isso, voltamos ao desenvolvimento[cite: 3]. Eu fiquei encarregado de repassar os fluxos de tarefas, fazer o MD e revisar erros, fazendo o código compilar adequadamente[cite: 3, 4]. Nessa etapa, fiz tarefas mais simples, como revisar erros, testar código, mas sobretudo organizar as tarefas individuais de acordo com aquilo que precisaríamos para o desenvolvimento adequado do projeto[cite: 4].

Por conseguinte, essa foi minha atuação como líder do projeto: organizei toda a modelagem inicial, criei modelos de arquietura, pacotes novos, testei, revisei e deleguei tarefas aos meus colegas, além de dar pull request, é claro[cite: 4].

Assim, do que me foi atribuído originalmente, que era a arquitetura, a liderança, a revisão e a distribuição e organização de tarefas, acredito que fiz corretamente[cite: 4].

Além do mais, atuei muito no desenvolvimento direto de funcionalidades no backend, como nas classes que citei, que acredito ser algo um pouco além do que era esperado de mim[cite: 4].

Acredito que ajudei sobretudo organizando a estrutura, o fluxo de serviços e progresso, sem o qual ficaríamos em uma névoa, onde ninguém saberia exatamente o que deveria fazer[cite: 4].

Sempre estive à disposição dos colegas, esclareci dúvidas de código e da arquitetura que eu criei para o projeto[cite: 4].

Por fim, os diagramas presentes no `README_INTRODUCAO.md` foram de minha responsabilidade, indicando uma compreensão do UML[cite: 4].

---

## Lista geral de commits:

### Todos os commits feitos por mim

![Captura de tela do histórico de commits - Parte 1](imagens/historico-commits-1.png)

* **remove pastas antigas** — `rafaoliveira-developer` committed 9 hours ago (`5c050df`)
* **Merge pull request #22 from POO-EC-2026-2/Integracao** — `rafaoliveira-developer` authored 9 hours ago (`915fb52`) [Verified]
* **Merge pull request #20 from POO-EC-2026-2/Feature-Joao** — `rafaoliveira-developer` authored 5 days ago (`d6072e2`) [Verified]
* **Merge pull request #16 from POO-EC-2026-2/interfaces_lucas** — `rafaoliveira-developer` authored 5 days ago (`fa5afae`) [Verified]
* **arruma o service de Itens Solicitados** — `rafaoliveira-developer` committed 6 hours ago (`8a62e37`)
* **tira a divisão de services de bebida e comida** — `rafaoliveira-developer` committed 6 hours ago (`2eda6b3`)
* **resolve erros nos daos e services** — `rafaoliveira-developer` committed 6 hours ago (`0d16fad`)
* **Delete docs/UML directory** — `rafaoliveira-developer` authored 7 hours ago (`f4be945`) [Verified]
* **Update README_INTRO.md** — `rafaoliveira-developer` authored 7 hours ago (`3eada72`) [Verified]
* **Merge pull request #26 from POO-EC-2026-2/Feature-Gabriel** — `rafaoliveira-developer` authored 7 hours ago (`f8225c7`) [Verified]
* **Testes e mudanças em DAOs (metodo listarUm)** — `rafaoliveira-developer` committed last week (`96175f6`)
* **Retira a herança de classes e configura ids, retoma funcionarioDao** — `rafaoliveira-developer` committed last week (`e13e27a`)
* **Interfaces Gerente** — `Povoakk` authored last week (`ddbd44a`) [Verified]
* **Renomeia o projeto, arruma o banco para classes abstratas e cria construtores sem parametro** — `rafaoliveira-developer` committed last week (`e32cff4`)
* **Merge pull request #15 from POO-EC-2026-2/Backend-Gabriel** — `rafaoliveira-developer` authored last week (`e25cd89`) [Verified][cite: 5]

![Captura de tela do histórico de commits - Parte 2](imagens/historico-commits-2.png)

* **Merge pull request #12 from POO-EC-2026-2/Backend-Exp** — `rafaoliveira-developer` authored last week (`31859...`)
* **Merge pull request #11 from POO-EC-2026-2/main** — `rafaoliveira-developer` authored last week
* **Excluir Teclado_Virtual.fxml** — `rafaoliveira-developer` (`5601711`) [Verified]
* **Excluir Interface Principal Gerente.fxml** — `rafaoliveira-developer` authored last week (`225a5fe`) [Verified]
* **Excluir Interface_Principal.fxml** — `rafaoliveira-developer` (`b1d5376`) [Verified]
* **Excluir Interface Mesas.fxml** — `rafaoliveira-developer` authored (`5c40d35`) [Verified]
* **Excluir Interface_Login.fxml** — `rafaoliveira-developer` (`1777199`)
* **Excluir Interface_Cardapio.fxml** — `rafaoliveira-developer` authored last week (`246d4d3`)
* **Merge pull request #8 from POO-EC-2026-2/Backend-Exp-(Persistencia)** — `rafaoliveira-developer` authored last week (`964930...`)
* **CRUD funcional para bebidas e comidas** — `rafaoliveira-developer` committed 2 weeks ago (`c10d9c7`)
* **Persiste objetos instanciados em alimentos e bebidas por meio das classes de DAO** — `rafaoliveira-developer` committed 2 weeks ago (`9695191`)
* **Cria tabela de alimentos e de bebidas usando o ORMLite** — `rafaoliveira-developer` committed 2 weeks ago (`afaabda`)
* **Mapeia atributos de Alimento e Bebida** — `rafaoliveira-developer` committed 2 weeks ago (`726819...`)
* **Mapeia atributos de Produto com ORMLite** — `rafaoliveira-developer` committed 2 weeks ago (`279a4d1`)
* **Adiciona conexão com SQLite usando o ORMLite** — `rafaoliveira-developer` committed 2 weeks ago (`b7cad89`)
* **Adiciona o Maven no projeto** — `rafaoliveira-developer` committed 2 weeks ago (`3252674`)
* **Add files via upload** — `rafaoliveira-developer` authored 2 weeks ago (`71d408f`) [Verified]
* **Delete javafx-crud-restaurante-master directory** — `rafaoliveira-developer` authored 2 weeks ago (`796059...`) [Verified]
* **Add files via upload** — `rafaoliveira-developer` authored 2 weeks ago (`d9d7558`) [Verified]
* **Atualiza interfaces JavaFX com identidade visual** — `Povoakk` authored 2 weeks ago (`55089c3`)
* **Merge pull request #6 from POO-EC-2026-2/interfaces_lucas** — `rafaoliveira-developer` authored 2 weeks ago (`5449272`) [Verified]
* **Delete initial/Atlas directory** — `rafaoliveira-developer` authored 2 weeks ago (`f5cc03c`) [Verified]
* **Create UML-ATIVIDADE-RAFAEL** — `rafaoliveira-developer` authored 2 weeks ago (`7544cde`) [Verified]
* **Add files via upload** — `rafaoliveira-developer` authored 2 weeks ago (`c91d387`)[cite: 6]

### Mais relevantes:

* **`c91d387`** (commit inicial com toda a estrutura que usamos)
* **`c10d9c7`** (cria dois DAOs funcionais que serviram de modelo para os outros membros)
* **`e32cff4`** (organiza na arquitetura MVC e resolve o problema que estávamos tendo ao tentar instanciar no banco de dados uma classe abstrata)[cite: 7]

Acredito que escrevi mais de duas mil linhas de código além de toda a revisão, o que pode ser atestado nos meus commits[cite: 7].

---

## 3. Considerações Finais:

As principais ferramentas usadas por mim foram o ORMLite, o Maven, a linguagem java e o IntelliJ[cite: 7]. Consegui aprender bastante sobre a linguagem e como funciona o desenvolvimento de software moderno[cite: 7]

Aprendi a usar o GitHub e a commitar melhor, como pode ser visto pela quantidade de commits[cite: 7]. Pude acompanhar todo o projeto de ponta a ponta[cite: 7].

Como trabalhos futuros pendentes para a entrega final pretendemos aumentar as categorias de comida, melhorar as interfaces atuais e adicionar mais funcionalidades, como a função de voltar[cite: 7].
