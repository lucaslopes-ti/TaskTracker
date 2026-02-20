-- 1. SELECT simples
SELECT * FROM desenvolvedor;

-- 2. SELECT com JOIN (Histórico de tarefas por desenvolvedor e projeto)
SELECT 
    d.nome AS dev,
    p.nome AS projeto,
    t.titulo AS tarefa,
    t.status,
    t.data_criacao
FROM tarefa t
JOIN desenvolvedor d ON t.id_desenvolvedor = d.id_desenvolvedor
JOIN projeto p ON t.id_projeto = p.id_projeto
WHERE d.nivel = 'Senior';

-- 3. SELECT com Subconsulta (Projetos que possuem mais tarefas que a média do sistema)
SELECT nome 
FROM projeto
WHERE id_projeto IN (
    SELECT id_projeto 
    FROM tarefa 
    GROUP BY id_projeto 
    HAVING COUNT(*) > (
        SELECT COUNT(*) / NULLIF(COUNT(DISTINCT id_projeto), 0) FROM tarefa
    )
);

-- 4. SELECT com Agregação (Quantidade de tarefas por status e por projeto)
SELECT 
    p.nome AS projeto, 
    t.status, 
    COUNT(t.id_tarefa) as total_tarefas
FROM projeto p
LEFT JOIN tarefa t ON p.id_projeto = t.id_projeto
GROUP BY p.nome, t.status
ORDER BY p.nome, total_tarefas DESC;

-- 5. Consulta invocando a View
SELECT * FROM vw_tarefas_pendentes;

-- 6. Testando as restrições com EXPLAIN (Verificando o uso do índice pelo BD no WHERE de status)
EXPLAIN SELECT * FROM tarefa WHERE status = 'IN_PROGRESS';
