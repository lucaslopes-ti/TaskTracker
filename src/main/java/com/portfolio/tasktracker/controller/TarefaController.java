package com.portfolio.tasktracker.controller;

import com.portfolio.tasktracker.model.Tarefa;
import com.portfolio.tasktracker.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tarefas")
@CrossOrigin(origins = "*") // Permite acesso do Frontend
public class TarefaController {

    private final TarefaService service;

    public TarefaController(TarefaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Tarefa> listar() {
        return service.listarTodas();
    }

    @GetMapping("/projeto/{idProjeto}")
    public List<Tarefa> listarPorProjeto(@PathVariable Long idProjeto) {
        return service.listarPorProjeto(idProjeto);
    }

    @PostMapping
    public ResponseEntity<Tarefa> criar(@Valid @RequestBody Tarefa tarefa) {
        Tarefa nova = service.salvar(tarefa);
        return ResponseEntity.status(HttpStatus.CREATED).body(nova);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Tarefa> atualizarStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            String novoStatus = body.get("status");
            return ResponseEntity.ok(service.atualizarStatus(id, novoStatus));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{idTarefa}/atribuir/{idDev}")
    public ResponseEntity<Tarefa> atribuirDesenvolvedor(@PathVariable Long idTarefa, @PathVariable Long idDev) {
        try {
            return ResponseEntity.ok(service.atribuirDesenvolvedor(idTarefa, idDev));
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
