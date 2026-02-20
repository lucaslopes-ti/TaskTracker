-- DDL para criação das tabelas - TaskTracker

CREATE TABLE desenvolvedor (
    id_desenvolvedor SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    nivel VARCHAR(50) -- Junior, Pleno, Senior
);

CREATE TABLE projeto (
    id_projeto SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    data_criacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE tarefa (
    id_tarefa SERIAL PRIMARY KEY,
    id_projeto INT NOT NULL,
    id_desenvolvedor INT, -- Pode ser nulo se a tarefa ainda não foi atribuída (Backlog)
    titulo VARCHAR(150) NOT NULL,
    descricao TEXT,
    status VARCHAR(20) NOT NULL DEFAULT 'TODO', -- TODO, IN_PROGRESS, DONE
    data_criacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_conclusao TIMESTAMP,
    CONSTRAINT fk_tarefa_projeto FOREIGN KEY (id_projeto) REFERENCES projeto(id_projeto) ON DELETE CASCADE,
    CONSTRAINT fk_tarefa_desenvolvedor FOREIGN KEY (id_desenvolvedor) REFERENCES desenvolvedor(id_desenvolvedor) ON DELETE SET NULL
);

-- Índices auxiliares para otimizar consultas frequentes (conforme exigido no edital)
CREATE INDEX idx_tarefa_status ON tarefa(status);
CREATE INDEX idx_tarefa_projeto ON tarefa(id_projeto);
CREATE INDEX idx_desenvolvedor_email ON desenvolvedor(email);
