# TaskTracker (Gestão de Projetos e Tarefas) 📝
[![Build Status](https://img.shields.io/badge/build-passing-brightgreen)](https://github.com)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](https://opensource.org/licenses/MIT)

Sistema CRUD Web completo focado em gerenciamento de projetos e tarefas (estilo Trello/Jira), criado como material prático para estudos do concurso de Analista de Sistemas Júnior.

Este é o **Projeto 1** de 5 do roteiro prático.

## 🎯 Requisitos de Edital Atendidos
- **Banco de Dados:** PostgreSQL, DDL (Tabelas, FK, PK, Índices), DML (Insert, Update, Delete) e Consultas complexas (Subconsultas, Joins e Agrupamentos).
- **Routines do BD:** Views, Stored Procedures e Triggers implementados (`db/routines.sql`).
- **Análise OO e Linguagens:** Paradigma Orientado a Objetos (Classes, Herança, Interfaces), Java, Spring Boot (REST API), JPA/Hibernate.
- **Frontend / UX:** HTML/CSS, JavaScript (ES6+), Fetch API e Drag-and-Drop.
- **Microinformática e Servidores:** Empacotamento em containers Linux (Docker / Docker Compose).

---

## 🚀 Como Rodar Localmente

O projeto está totalmente containerizado (Banco + App).

### Pré-requisitos
- Docker & Docker Compose instalados.
- Nenhuma IDE Java ou banco local adicional é estritamente necessário se usar a via Docker.

### Passo 1: Subir Ambiente
Na pasta raiz (`TaskTracker`), execute:
```bash
docker-compose up --build
```
> O Docker irá ler a pasta `/db` e executar automaticamente todos os scripts `schema.sql`, `routines.sql` e `data.sql` populando o banco.

### Passo 2: Acessar a Interface
Abra em seu navegador:
[http://localhost:8080](http://localhost:8080)

---

## 📊 Plano de Execução do Banco de Dados (EXPLAIN)

Em provas, é muito cobrado o conhecimento de planos de execução de SGBDs e otimização por meio de Índices.

Como criamos um índice no campo `status` da tabela `tarefa` (`CREATE INDEX idx_tarefa_status ON tarefa(status);`), no script `db/queries.sql` fazemos a validação dele:

**Consulta:**
```sql
EXPLAIN SELECT * FROM tarefa WHERE status = 'IN_PROGRESS';
```

**Resultado Teórico da Otimização:**
Sem o índice, o PostgreSQL faria um *Seq Scan* (Busca Sequencial), lendo todas as linhas. Com o índice presente, e dependendo da seletividade volumétrica total do banco, ele fará um *Index Scan* ou *Bitmap Heap Scan* no `idx_tarefa_status`, o que reduz drasticamente o custo assintótico (Custo de Disco e CPU).

---

## 🛠 Modelagem
A documentação da primeira etapa (Entidade-Relacionamento, Relacional e Normalização 3NF) pode ser encontrada no plano de tarefas original deste conjunto de repositórios.

---
**Autor:** Lucas (Estudo Dirigido).
