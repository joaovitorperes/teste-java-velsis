# Teste Java Velsis

## Descrição

Aplicação REST desenvolvida com Spring Boot para gerenciamento de usuários.

Funcionalidades implementadas:

- Cadastro de usuário
- Consulta de usuários com paginação
- Filtro opcional por nome
- Consulta de usuário por ID
- Simulação de envio de e-mail após cadastro

---

## Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- H2 Database
- Lombok
- JUnit 5
- Mockito
- Maven

---

## Arquitetura

### UsuarioController

Responsável por disponibilizar os endpoints REST da aplicação.

### UsuarioService

Responsável pelas regras de negócio e coordenação do fluxo de persistência dos usuários.

### UsuarioRepository

Responsável pelo acesso aos dados utilizando Spring Data JPA.

### EmailService

Responsável pela simulação de envio de e-mail. Conforme solicitado no desafio, a implementação realiza apenas a impressão de uma mensagem no console.

---

## Endpoints

### Cadastrar Usuário

**POST** `/api/usuarios`

Exemplo:

```json
{
  "nome": "Joao Silva",
  "email": "joao@email.com",
  "senha": "123456"
}
```

### Listar Usuários

**GET** `/api/usuarios`

### Listar Usuários com Filtro

**GET** `/api/usuarios?nome=joao`

### Buscar Usuário por ID

**GET** `/api/usuarios/{id}`

Exemplo:

```
GET /api/usuarios/1
```

---

## Fluxo de Cadastro

Ao cadastrar um usuário:

1. Os dados recebidos são validados.
2. O usuário é persistido no banco de dados.
3. Após a persistência, o serviço de e-mail é executado.
4. O usuário cadastrado é retornado pela API.

Essa ordem garante que o envio do e-mail ocorra apenas após a persistência bem-sucedida dos dados.

---

## Testes Implementados

### TesteApplicationTests

Valida a inicialização do contexto Spring e o carregamento correto dos componentes da aplicação.

### UsuarioServiceTest

Valida:

- Persistência do usuário.
- Chamada ao repositório.
- Execução do serviço de envio de e-mail após o cadastro.

---

## Validação da Aplicação

A aplicação foi validada através de:

- Testes unitários com JUnit 5 e Mockito.
- Execução da aplicação via Spring Boot.
- Consulta dos endpoints REST.
- Verificação da persistência dos dados utilizando H2 Database e H2 Console.

Exemplo de validação realizada:

```sql
SELECT * FROM usuarios;
```

Resultado esperado:

```text
ID | EMAIL           | NOME       | SENHA
1  | joao@email.com  | Joao Silva | 123456
```

---

## Possibilidades para Frontend

### React

Prós:

- Grande comunidade.
- Excelente integração com APIs REST.
- Alta flexibilidade.

Contras:

- Necessita configuração adicional em projetos maiores.

### Angular

Prós:

- Estrutura robusta.
- Muitas funcionalidades nativas.

Contras:

- Curva de aprendizado maior.

### Vue.js

Prós:

- Fácil aprendizagem.
- Desenvolvimento rápido.

Contras:

- Ecossistema menor quando comparado ao React.

---

## Como Executar

Executar os testes:

```bash
./mvnw.cmd clean test
```

Executar a aplicação:

```bash
./mvnw.cmd spring-boot:run
```

Acessar a API:

```text
http://localhost:8080/api/usuarios
```

---

## Melhorias Futuras

- Criptografia de senhas utilizando BCrypt.
- Utilização de DTOs para desacoplamento da entidade.
- Tratamento global de exceções.
- Inclusão de operações de atualização e remoção de usuários.