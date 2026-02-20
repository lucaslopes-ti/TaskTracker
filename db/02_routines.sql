-- 1. View: Resumo do Backlog (Tarefas não atribuídas agrupadas por projeto)
CREATE OR REPLACE VIEW vw_tarefas_pendentes AS
SELECT 
    p.nome AS projeto,
    t.id_tarefa,
    t.titulo,
    t.data_criacao
FROM tarefa t
JOIN projeto p ON t.id_projeto = p.id_projeto
WHERE t.id_desenvolvedor IS NULL AND t.status = 'TODO';

-- 2. Procedure: Atribuir tarefa a um desenvolvedor (Inicia o trabalho)
CREATE OR REPLACE PROCEDURE sp_atribuir_tarefa(p_id_tarefa INT, p_id_desenvolvedor INT)
LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE tarefa
    SET id_desenvolvedor = p_id_desenvolvedor,
        status = 'IN_PROGRESS'
    WHERE id_tarefa = p_id_tarefa AND status = 'TODO';
    
    IF NOT FOUND THEN
        RAISE EXCEPTION 'Tarefa não encontrada ou não está mais no Backlog (TODO).';
    END IF;
END;
$$;

-- 3. Trigger: Registrar data_conclusao automaticamente quando status mudar para 'DONE'
CREATE OR REPLACE FUNCTION trg_func_concluir_tarefa()
RETURNS TRIGGER AS $$
BEGIN
    IF NEW.status = 'DONE' AND OLD.status != 'DONE' THEN
        NEW.data_conclusao := CURRENT_TIMESTAMP;
    END IF;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_concluir_tarefa
BEFORE UPDATE ON tarefa
FOR EACH ROW
EXECUTE FUNCTION trg_func_concluir_tarefa();
