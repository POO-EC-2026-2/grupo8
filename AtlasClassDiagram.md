# Atlas — Documentação Arquitetural e Diagramas UML

Documentação técnica da arquitetura em camadas do **Atlas** (`com.ufg.atlas`), um sistema integrado para gestão de restaurantes que contempla **atendimento de salão (Desktop)**, **aplicação móvel para garçons (Mobile)** e **painel de pedidos para a cozinha**.

---

## Visão Geral da Arquitetura

O projeto adota uma arquitetura modular em camadas com separação clara de responsabilidades entre interface gráfica (**JavaFX**), regras de negócio, acesso a dados (**DAO / ORMLite**) e banco relacional embarcado (**SQLite**):

| Camada | Pacote | Responsabilidade Principal |
| :--- | :--- | :--- |
| **Modelos** | `com.ufg.atlas.modelos` | Entidades de domínio, agregados, heranças e enumerações de estado e acesso. |
| **Banco de Dados** | `com.ufg.atlas.database` | Gerenciamento centralizado da conexão SQLite (`ConnectionSource`) e migração de tabelas. |
| **Persistência (DAO)** | `com.ufg.atlas.dao` | Operações CRUD e consultas específicas encapsulando repositórios ORMLite. |
| **Serviços** | `com.ufg.atlas.services` | Regras de negócio, validação por `NivelAcesso`, gestão de comandas, pedidos da cozinha e hash de senhas. |
| **Controladores** | `com.ufg.atlas.controller` | Controle das telas JavaFX e navegação entre Login, Salão Desktop, Cozinha e Atendimento Mobile. |

---

## 1. Camada de Modelos (`com.ufg.atlas.modelos`)

**Arquivo fonte:** [Models_UML.puml](./Diagramas-UML/Models_UML.puml)

![Camada de Modelos](./Diagramas-UML/Models_UML.png)

---

## 2. Camada de Banco de Dados (`com.ufg.atlas.database`)

**Arquivo fonte:** [DataBase_UML.puml](./Diagramas-UML/DataBase_UML.puml)

![Camada de Banco de Dados](./Diagramas-UML/DataBase_UML.png)

---

## 3. Camada de Persistência — DAOs (`com.ufg.atlas.dao`)

**Arquivo fonte:** [DAO_UML.puml](./Diagramas-UML/DAO_UML.puml)

![Camada de Persistência - DAOs](./Diagramas-UML/DAO_UML.png)

---

## 4. Camada de Serviços (`com.ufg.atlas.services`)

**Arquivo fonte:** [Service_UML.puml](./Diagramas-UML/Service_UML.puml)

![Camada de Serviços](./Diagramas-UML/Service_UML.png)

---

## 5. Camada de Controladores (`com.ufg.atlas.controller`)

**Arquivo fonte:** [Controller_UML.puml](./Diagramas-UML/Controller_UML.puml)

![Camada de Controladores](./Diagramas-UML/Controller_UML.png)
