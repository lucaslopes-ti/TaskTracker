package com.portfolio.tasktracker.controller;

import com.portfolio.tasktracker.model.Desenvolvedor;
import com.portfolio.tasktracker.service.DesenvolvedorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/desenvolvedores")
@CrossOrigin(origins = "*") // Permite acesso do Frontend
public class DesenvolvedorController {

    private final DesenvolvedorService service;

    public DesenvolvedorController(DesenvolvedorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Desenvolvedor> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public ResponseEntity<Desenvolvedor> criar(@Valid @RequestBody Desenvolvedor dev) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(dev));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Desenvolvedor> atualizar(@PathVariable Long id, @Valid @RequestBody Desenvolvedor dev) {
        try {
            return ResponseEntity.ok(service.atualizar(id, dev));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
