# The Affable Bean

O famoso tutorial de E-commerce encontrado no site da NetBeans. O tutorial cobre tecnologias e conceitos usados no desenvolvimento Web com Java. Como é um tutorial antigo, adaptei para usar Spring ao invés de JavaBeans (EJB). Fiz outras adaptações práticas considerando que é um ambiente de desenvolvimento, usei o H2 Database, um banco de dados em mémoria que facilita muito durante o desenvolvimento.

**Fonte:** O projeto como um todo e a documentação foi extraída do site da [**NetBeans**](https://netbeans.apache.org/tutorial/main/kb/docs/javaee/ecommerce/intro/#about) 

## 🎯 Objetivo
Apresentar de forma prática as tecnologias e conceitos citados, incluindo documentação simples em Markdown e código organizado.

## 🚀 Tecnologias e Conceitos

#### Conceitos

- **Desenvolvimento front-end**
→ Uso de HTML, CSS e JavaScript para a camada de apresentação.

- **Estrutura do projeto de aplicação Web**
→ Organização em camadas: Controller (Spring MVC) → Service (lógica de negócios) → Repository (persistência com JPA).

- **Modelagem de dados**
→ Definição de entidades JPA para representar as tabelas do banco.

- **Conectividade de banco de dados**
→ O Spring Data JPA gerencia a integração com o H2 Database (ou qualquer outro via JDBC).

- **Mapeamento objeto-relacional**
→ Implementado com JPA + Hibernate (provider padrão no Spring Boot).

- **Gestão de sessão**
→ Mantida pelo Spring MVC + Servlet Container (sessão HTTP).

- **Lógica de negócios transacionais**
→ Fornecida por Spring Services (@Service + @Transactional) substituindo os EJBs.

- **Validação do cliente e do servidor**
→ Cliente: validação via HTML/JS.
→ Servidor: validação com Bean Validation (Hibernate Validator) integrado ao Spring (@Valid).

- **Internacionalização (i18n)**
→ Suporte via Spring MVC MessageSource, equivalente ao resource bundle usado no Java EE.

- **Segurança de aplicações Web**
→ Substitui JAAS/EJB Security por Spring Security.

- **Padrões de design**

    - **MVC** → Implementado pelo Spring MVC.

    - **Fachada de Sessão** → Em vez de EJBs, você terá uma camada de serviço (@Service) que atua como fachada para encapsular regras de negócio.

#### Tecnologias

- **HTML, CSS e JavaScript** → Front-end (mesmo que no original).

- **Servlets e JSP** → Controlados pelo Spring MVC, com JSTL para lógica nas views.

- **EJB ❌ (não usado)** → Substituído por Spring Beans (@Service, @Component, @Transactional).

- **JPA** → Persistência com Hibernate como provider (via Spring Data JPA).

- **JSTL** → Continua sendo usado nas páginas JSP.

- **JDBC** → Base da comunicação, mas abstraído pelo JPA/Spring Data.

- **Banco de Dados H2** → Usado como banco em memória para simplificar testes e desenvolvimento.


## ⚙️ Funcionalidades
- Login de usuário
- Cadastro de usuários
- Criar, editar e excluir tarefas
- Listagem de tarefas por usuário
- Alterar status da tarefa (pendente / concluída)

## 📂 Estrutura
```ruby
taskmanager-struts-spring/
├── backend/ # API Spring + Hibernate
├── frontend/ # JSP + Struts + jQuery
├── docs/ # Documentação em .md
└── README.md
```


## ▶️ Como rodar (em construção)
1. Clone o repositório
2. `cd backend && mvn spring-boot:run`
3. Acesse `http://localhost:8080`



