-- DML: Insert inicial de dados
INSERT INTO desenvolvedor (nome, email, nivel) VALUES 
('Alice Lovelace', 'alice@code.com', 'Senior'),
('Bob Martin', 'bob@code.com', 'Pleno'),
('Carol Turing', 'carol@code.com', 'Junior');

INSERT INTO projeto (nome, descricao) VALUES 
('API de Pagamentos', 'Microsserviço de integração com Stripe e PayPal'),
('Frontend Dashboard', 'Painel administrativo em React para lojistas');

-- Inserir Tarefas no Backlog (Nenhum dev atribuído ainda)
INSERT INTO tarefa (id_projeto, titulo, descricao, status) VALUES 
(1, 'Criar Controller de Webhook', 'Rebater chamadas do Stripe no backend', 'TODO'),
(1, 'Modelar Tabela de Transações', 'Criar migration DDL', 'TODO'),
(2, 'Prototipar Tela de Login', 'Figma e layout inicial', 'TODO');

-- Tarefas já em andamento (DML Básico)
INSERT INTO tarefa (id_projeto, id_desenvolvedor, titulo, descricao, status) VALUES 
(1, 1, 'Configurar Docker Compose', 'Subir banco PostgreSQL local com infra do projeto', 'IN_PROGRESS'),
(2, 2, 'Componente Button', 'React button component base', 'IN_PROGRESS');

-- DML: Update (Exemplo: Arrumando titulo)
UPDATE tarefa SET titulo = 'Modelar Tabela de Transações (PostgreSQL)' WHERE id_tarefa = 2;

-- DML: Delete (Exemplo: removendo uma tarefa duplicada/criada por erro)
INSERT INTO tarefa (id_projeto, titulo, status) VALUES (2, 'Lixo / Duplicada', 'TODO');
DELETE FROM tarefa WHERE titulo = 'Lixo / Duplicada';
