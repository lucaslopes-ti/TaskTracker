package com.portfolio.tasktracker.service;

import com.portfolio.tasktracker.model.Desenvolvedor;
import com.portfolio.tasktracker.repository.DesenvolvedorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DesenvolvedorService {

    private final DesenvolvedorRepository repository;

    public DesenvolvedorService(DesenvolvedorRepository repository) {
        this.repository = repository;
    }

    public List<Desenvolvedor> listarTodos() {
        return repository.findAll();
    }

    public Optional<Desenvolvedor> buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Desenvolvedor salvar(Desenvolvedor desenvolvedor) {
        return repository.save(desenvolvedor);
    }

    @Transactional
    public Desenvolvedor atualizar(Long id, Desenvolvedor atualizado) {
        return repository.findById(id).map(dev -> {
            dev.setNome(atualizado.getNome());
            dev.setEmail(atualizado.getEmail());
            dev.setNivel(atualizado.getNivel());
            return repository.save(dev);
        }).orElseThrow(() -> new RuntimeException("Desenvolvedor não encontrado"));
    }

    @Transactional
    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
