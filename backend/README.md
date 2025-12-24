# 📘 Backend – Boletim do Aluno (Lançamento de Notas)

Este projeto é uma **API REST desenvolvida em Spring Boot 3 (Java 17)** para gerenciamento de lançamentos de notas de alunos, com **cálculo de média ponderada por avaliação**.

O backend foi pensado para ser **simples, organizado e funcional**, servindo como base para integração com um frontend Angular.

---

## 🧱 Tecnologias Utilizadas

- Java 17  
- Spring Boot 3  
- Spring Web  
- Spring Data JPA  
- H2 Database (em memória)  
- Hibernate  
- Maven  

---

## 📁 Estrutura de Pacotes

```text
src\main\java\com\caed\student_grades_app
├── config            # Configurações (seed, etc.)
├── controller        # Controllers REST
├── service           # Regras de negócio
├── repository        # Repositórios JPA
├── entity            # Entidades JPA
├── dto
│   ├── request       # DTOs de entrada
│   └── response      # DTOs de saída
```

---

## 🗄️ Modelo de Dados (Entidades)

O backend trabalha com as seguintes entidades principais:

- **Turma**
- **Disciplina**
- **Aluno**
- **Avaliação** (possui peso de 1 a 5)
- **Nota** (valor de 0 a 10, vinculada a um aluno e uma avaliação)

📌 **Regras importantes:**
- Cada aluno pode ter **apenas uma nota por avaliação**
- Se a nota já existir, ela será **atualizada**

---

## ⚙️ Configuração do Banco H2

O banco de dados utilizado é o **H2 em memória**, ideal para testes e MVPs.

### 📄 application.properties

```properties
spring.datasource.url=jdbc:h2:mem:boletimdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

server.port=8080
```

---

## 🔎 Console H2

- **URL:** http://localhost:8080/h2-console  
- **JDBC URL:** jdbc:h2:mem:boletimdb  
- **Usuário:** sa  
- **Senha:** *(vazio)*  

---

## 🌱 Dados Iniciais (Seed)

Ao subir a aplicação, dados iniciais são inseridos automaticamente:

- Turmas  
- Disciplinas  
- Alunos  
- Avaliações com pesos  

Isso é feito através de um **CommandLineRunner**.

📦 **Pacote recomendado:**

```text
config
└── DataSeedConfig.java
```

---

## 🔁 Fluxo Principal da Aplicação

1. Frontend seleciona **Turma** e **Disciplina**
2. Backend retorna:
   - Alunos da turma
   - Avaliações da disciplina
3. Frontend lança as notas
4. Backend:
   - Cria novas notas **ou**
   - Atualiza notas existentes
5. Backend retorna as notas salvas
6. Frontend calcula e exibe a **média ponderada**

---

## 📡 Principais Endpoints

### 📌 Listar turmas
```
GET /turmas
```

### 📌 Listar disciplinas
```
GET /disciplinas
```

### 📌 Listar alunos por turma
```
GET /alunos/turma/{idTurma}
```

### 📌 Listar avaliações por disciplina
```
GET /avaliacoes/disciplina/{idDisciplina}
```

### 📌 Buscar notas (em lote)
```
GET /notas/lote/buscar?alunosIds=1,2,3&avaliacoesIds=1,2
```

### 📌 Salvar notas (em lote)
```
POST /notas/lote/salvar
```

---

## ▶️ Como Executar o Backend

### Pré-requisitos
- Java 17
- Maven

### Passo a passo
```bash
mvn clean install
mvn spring-boot:run
```

---

👤 **Autor:** Leonardo Nasser  
📅 **Ano:** 2025
