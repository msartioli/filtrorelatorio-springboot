# FiltroRelatorio - Spring Boot

![Banner do projeto](https://i.imgur.com/NCcCjNu.png)

Projeto acadêmico desenvolvido em **Java com Spring Boot** para a construção de um CRUD da entidade **FiltroRelatorio**, pertencente ao módulo de **Relatórios** de um sistema fictício de Ambiente Virtual de Aprendizagem — AVA.

O sistema permite cadastrar, listar, editar e excluir filtros de relatório, aplicando conceitos de arquitetura MVC, persistência de dados e desenvolvimento web com Java.

---

## Sobre o projeto

O projeto **FiltroRelatorio** foi desenvolvido como parte da disciplina de **Arquitetura de Software**, utilizando as tecnologias e conceitos trabalhados em aula.

A proposta simula uma demanda real dentro de um sistema acadêmico, onde os filtros são utilizados para organizar e configurar relatórios do sistema.

A entidade desenvolvida foi:

**RF118 — FiltroRelatorio**

---

## Funcionalidades principais

* Cadastro de filtros de relatório
* Listagem dos filtros cadastrados
* Edição de registros
* Exclusão de registros
* Persistência dos dados em banco SQLite
* Interface web com Thymeleaf e Bootstrap
* Estrutura baseada no padrão MVC
* Integração com Spring Data JPA e Hibernate

---

## Entidade desenvolvida

### FiltroRelatorio

| Campo       | Tipo   |
| ----------- | ------ |
| id          | int    |
| relatorioId | String |
| campo       | String |
| operador    | String |
| valor       | String |

---

## Tecnologias utilizadas

* Java 17
* Spring Boot
* Spring MVC
* Spring Data JPA
* Hibernate
* Thymeleaf
* Bootstrap
* SQLite
* Maven
* Eclipse IDE
* Git
* GitHub

---

## Estrutura do projeto

```text
filtrorelatorio
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.ava.filtrorelatorio
│   │   │       ├── controller
│   │   │       │   └── FiltroRelatorioController.java
│   │   │       ├── model
│   │   │       │   └── FiltroRelatorioModel.java
│   │   │       ├── repository
│   │   │       │   └── FiltroRelatorioRepository.java
│   │   │       └── FiltrorelatorioApplication.java
│   │   └── resources
│   │       ├── templates
│   │       │   ├── filtrorelatorio_forms.html
│   │       │   └── filtrorelatorio_listar.html
│   │       └── application.properties
├── pom.xml
└── README.md
```

---

## Rotas principais

| Rota                            | Método | Descrição                                     |
| ------------------------------- | ------ | --------------------------------------------- |
| `/filtrorelatorio/cadastrar`    | GET    | Exibe o formulário de cadastro                |
| `/filtrorelatorio/salvar`       | POST   | Salva um novo filtro ou atualiza um existente |
| `/filtrorelatorio/listar`       | GET    | Lista todos os filtros cadastrados            |
| `/filtrorelatorio/lista/{id}`   | GET    | Lista um filtro específico pelo ID            |
| `/filtrorelatorio/editar/{id}`  | GET    | Abre o formulário para edição                 |
| `/filtrorelatorio/excluir/{id}` | GET    | Exclui um filtro cadastrado                   |

---

## Como executar o projeto

### Pré-requisitos

Antes de executar o projeto, é necessário ter instalado:

* Java 17
* Maven
* Eclipse IDE ou outra IDE compatível com projetos Spring Boot

---

### Clonar o repositório

```bash
git clone https://github.com/msartioli/filtrorelatorio-springboot.git
```

Acesse a pasta do projeto:

```bash
cd filtrorelatorio-springboot
```

---

### Executar pelo terminal

No Windows:

```bash
mvnw.cmd spring-boot:run
```

No Linux/Mac:

```bash
./mvnw spring-boot:run
```

---

### Executar pelo Eclipse

1. Importe o projeto como **Maven Project**
2. Abra o arquivo `FiltrorelatorioApplication.java`
3. Execute como **Java Application** ou **Spring Boot App**
4. Aguarde o Tomcat iniciar na porta `8080`

---

## Acessar o sistema

Após iniciar a aplicação, acesse no navegador:

```text
http://localhost:8080/filtrorelatorio/cadastrar
```

Tela de listagem:

```text
http://localhost:8080/filtrorelatorio/listar
```

---

## Banco de dados

O projeto utiliza **SQLite** como banco de dados local.

A configuração está localizada no arquivo:

```text
src/main/resources/application.properties
```

Configuração principal:

```properties
spring.datasource.url=jdbc:sqlite:filtrorelatorio.db
spring.datasource.driver-class-name=org.sqlite.JDBC
spring.jpa.database-platform=org.hibernate.community.dialect.SQLiteDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## Conceitos aplicados

* Programação orientada a objetos
* Arquitetura MVC
* CRUD completo
* Persistência de dados
* Mapeamento objeto-relacional
* Separação de responsabilidades
* Desenvolvimento web com Java
* Templates dinâmicos com Thymeleaf

---

## Autor

Desenvolvido por **Matheus Souza Artioli**.

GitHub: [msartioli](https://github.com/msartioli)
