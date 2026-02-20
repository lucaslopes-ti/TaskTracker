package com.portfolio.tasktracker.service;

import com.portfolio.tasktracker.model.Tarefa;
import com.portfolio.tasktracker.repository.DesenvolvedorRepository;
import com.portfolio.tasktracker.repository.ProjetoRepository;
import com.portfolio.tasktracker.repository.TarefaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final ProjetoRepository projetoRepository;
    private final DesenvolvedorRepository desenvolvedorRepository;

    public TarefaService(TarefaRepository tarefaRepository, ProjetoRepository projetoRepository, DesenvolvedorRepository desenvolvedorRepository) {
        this.tarefaRepository = tarefaRepository;
        this.projetoRepository = projetoRepository;
        this.desenvolvedorRepository = desenvolvedorRepository;
    }

    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }

    public List<Tarefa> listarPorProjeto(Long idProjeto) {
        return tarefaRepository.findByProjetoIdProjeto(idProjeto);
    }

    public Optional<Tarefa> buscarPorId(Long id) {
        return tarefaRepository.findById(id);
    }

    @Transactional
    public Tarefa salvar(Tarefa tarefa) {
        // Valida se o projeto vinculado existe
        projetoRepository.findById(tarefa.getProjeto().getIdProjeto())
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado"));
        
        // Se a tarefa veio com um DEV, valida se ele existe
        if (tarefa.getDesenvolvedor() != null && tarefa.getDesenvolvedor().getIdDesenvolvedor() != null) {
            desenvolvedorRepository.findById(tarefa.getDesenvolvedor().getIdDesenvolvedor())
                    .orElseThrow(() -> new RuntimeException("Desenvolvedor não encontrado"));
        }

        return tarefaRepository.save(tarefa);
    }

    @Transactional
    public Tarefa atualizarStatus(Long id, String novoStatus) {
        return tarefaRepository.findById(id).map(tarefa -> {
            tarefa.setStatus(novoStatus);
            // A trigger no banco cuidará de atualizar a data_conclusao se for DONE
            // Contudo, numa aplicação real de ponta a ponta sem o banco por trás,
            // poderíamos fazer o update aqui também se fôssemos independentes do DB.
            return tarefaRepository.save(tarefa);
        }).orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
    }

    @Transactional
    public Tarefa atribuirDesenvolvedor(Long idTarefa, Long idDesenvolvedor) {
        Tarefa tarefa = tarefaRepository.findById(idTarefa)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));

        var dev = desenvolvedorRepository.findById(idDesenvolvedor)
                .orElseThrow(() -> new RuntimeException("Desenvolvedor não encontrado"));

        tarefa.setDesenvolvedor(dev);
        if ("TODO".equals(tarefa.getStatus())) {
            tarefa.setStatus("IN_PROGRESS");
        }
        return tarefaRepository.save(tarefa);
    }

    @Transactional
    public void excluir(Long id) {
        tarefaRepository.deleteById(id);
    }
}
