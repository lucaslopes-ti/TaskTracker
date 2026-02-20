package com.portfolio.tasktracker.service;

import com.portfolio.tasktracker.model.Desenvolvedor;
import com.portfolio.tasktracker.model.Projeto;
import com.portfolio.tasktracker.model.Tarefa;
import com.portfolio.tasktracker.repository.DesenvolvedorRepository;
import com.portfolio.tasktracker.repository.ProjetoRepository;
import com.portfolio.tasktracker.repository.TarefaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class TarefaServiceTest {

    @Mock
    private TarefaRepository tarefaRepository;

    @Mock
    private ProjetoRepository projetoRepository;

    @Mock
    private DesenvolvedorRepository desenvolvedorRepository;

    @InjectMocks
    private TarefaService taskService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testeAtribuirDesenvolvedorMudaStatusParaInProgress() {
        // Arrange
        Tarefa mockTarefa = new Tarefa();
        mockTarefa.setIdTarefa(1L);
        mockTarefa.setStatus("TODO");

        Desenvolvedor mockDev = new Desenvolvedor();
        mockDev.setIdDesenvolvedor(10L);
        mockDev.setNome("Alice");

        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(mockTarefa));
        when(desenvolvedorRepository.findById(10L)).thenReturn(Optional.of(mockDev));
        when(tarefaRepository.save(any(Tarefa.class))).thenAnswer(i -> i.getArguments()[0]);

        // Act
        Tarefa resultado = taskService.atribuirDesenvolvedor(1L, 10L);

        // Assert
        assertEquals("IN_PROGRESS", resultado.getStatus());
        assertEquals("Alice", resultado.getDesenvolvedor().getNome());
        verify(tarefaRepository, times(1)).save(resultado);
    }

    @Test
    void testeAtualizarStatusTarefa() {
        // Arrange
        Tarefa mockTarefa = new Tarefa();
        mockTarefa.setIdTarefa(1L);
        mockTarefa.setStatus("IN_PROGRESS");

        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(mockTarefa));
        when(tarefaRepository.save(any(Tarefa.class))).thenAnswer(i -> i.getArguments()[0]);

        // Act
        Tarefa resultado = taskService.atualizarStatus(1L, "DONE");

        // Assert
        assertEquals("DONE", resultado.getStatus());
        verify(tarefaRepository, times(1)).save(resultado);
    }
}
