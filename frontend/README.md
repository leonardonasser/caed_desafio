# 🖥️ Frontend – Boletim do Aluno (Lançamento de Notas)

Este projeto corresponde ao **frontend** da aplicação **Boletim do Aluno**, desenvolvido em **Angular 16+**, responsável pela interface de lançamento de notas e visualização da média ponderada dos alunos.

A aplicação consome uma **API REST desenvolvida em Spring Boot**, realizando a integração completa entre frontend e backend.

---

## 🧱 Tecnologias Utilizadas

- Angular 16+
- TypeScript
- HTML5 / CSS3
- Angular Forms
- Angular HttpClient
- Jasmine / Karma (testes unitários)

---

## 📁 Estrutura do Projeto

```
src/app
├── dashboard
│   ├── dashboard-routing.module.ts
│   ├── dashboard.component.ts
│   ├── dashboard.component.html
│   ├── dashboard.component.css
│   ├── dashboard.component.spec.ts
│   ├── dashboard.module.ts
│   └── dashboard.service.ts
├── app-routing.module.ts
├── app.component.ts
├── app.component.html
├── app.component.scss
├── app.component.spec.ts
└── app.module.ts
```

---

## 🎯 Funcionalidades Implementadas

- Seleção de **Turma** e **Disciplina**
- Listagem de **alunos** e **avaliações**
- Exibição de tabela editável:
  - Linhas: alunos
  - Colunas: avaliações
  - Células: notas (0 a 10)
- Exibição dos **pesos das avaliações**
- Cálculo da **média ponderada em tempo real**
- Validação de notas (mínimo 0, máximo 10)
- Envio de **lançamento de notas em lote** para o backend

---

## 🧪 Testes Unitários

Foram implementados **testes unitários utilizando Jasmine e Karma**, por meio dos arquivos `*.spec.ts`.

### ▶️ Executar testes unitários

```
ng test
```

O comando executa todos os testes e abre o **Karma Test Runner** no navegador.

---

## ⚙️ Configuração de Ambiente

As configurações de ambiente estão centralizadas no arquivo:

```
src/app/environments/environment.ts
```

Exemplo:

```ts
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080/'
};
```

---

## ▶️ Como Executar o Frontend

### Pré-requisitos
- Node.js 18+
- Angular CLI 16+

### Instalar dependências

```
npm install
```

### Subir a aplicação

```
ng serve
```

A aplicação estará disponível em:

```
http://localhost:4200
```

---

## 🔁 Integração com o Backend

Para o funcionamento completo da aplicação, é necessário que o backend esteja em execução em:

```
http://localhost:8080
```

---

👤 **Autor:** Leonardo Nasser  
📅 **Ano:** 2025
