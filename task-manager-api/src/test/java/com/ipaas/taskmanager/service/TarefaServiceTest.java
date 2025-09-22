package com.ipaas.taskmanager.service;

import com.ipaas.taskmanager.dto.StatusUpdateDTO;
import com.ipaas.taskmanager.dto.TarefaRequestDTO;
import com.ipaas.taskmanager.dto.TarefaResponseDTO;
import com.ipaas.taskmanager.exception.BusinessException;
import com.ipaas.taskmanager.exception.ResourceNotFoundException;
import com.ipaas.taskmanager.model.StatusTarefa;
import com.ipaas.taskmanager.model.Subtarefa;
import com.ipaas.taskmanager.model.Tarefa;
import com.ipaas.taskmanager.model.Usuario;
import com.ipaas.taskmanager.repository.TarefaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TarefaServiceTest {

    @Mock
    private TarefaRepository tarefaRepository;

    @Mock
    private UsuarioService usuarioService;

    @InjectMocks
    private TarefaService tarefaService;

    private TarefaRequestDTO tarefaRequestDTO;
    private Tarefa tarefa;
    private Usuario usuario;
    private UUID tarefaId;
    private UUID usuarioId;

    @BeforeEach
    void setUp() {
        tarefaId = UUID.randomUUID();
        usuarioId = UUID.randomUUID();
        
        usuario = new Usuario("João Silva", "joao@email.com");
        usuario.setId(usuarioId);
        
        tarefaRequestDTO = new TarefaRequestDTO("Tarefa teste", "Descrição teste", usuarioId);
        
        tarefa = new Tarefa("Tarefa teste", "Descrição teste", usuario);
        tarefa.setId(tarefaId);
    }

    @Test
    void criarTarefa_DeveRetornarTarefaResponseDTO_QuandoDadosValidos() {
        // Given
        when(usuarioService.buscarUsuarioEntityPorId(usuarioId)).thenReturn(usuario);
        when(tarefaRepository.save(any(Tarefa.class))).thenReturn(tarefa);

        // When
        TarefaResponseDTO resultado = tarefaService.criarTarefa(tarefaRequestDTO);

        // Then
        assertNotNull(resultado);
        assertEquals(tarefaId, resultado.getId());
        assertEquals("Tarefa teste", resultado.getTitulo());
        assertEquals("Descrição teste", resultado.getDescricao());
        assertEquals(StatusTarefa.PENDENTE, resultado.getStatus());
        assertEquals(usuarioId, resultado.getUsuarioId());
        verify(usuarioService).buscarUsuarioEntityPorId(usuarioId);
        verify(tarefaRepository).save(any(Tarefa.class));
    }

    @Test
    void listarTarefasPorStatus_DeveRetornarListaDeTarefas() {
        // Given
        List<Tarefa> tarefas = Arrays.asList(tarefa);
        when(tarefaRepository.findByStatus(StatusTarefa.PENDENTE)).thenReturn(tarefas);

        // When
        List<TarefaResponseDTO> resultado = tarefaService.listarTarefasPorStatus(StatusTarefa.PENDENTE);

        // Then
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals(tarefaId, resultado.get(0).getId());
        verify(tarefaRepository).findByStatus(StatusTarefa.PENDENTE);
    }

    @Test
    void atualizarStatusTarefa_DeveAtualizarStatus_QuandoTarefaExiste() {
        // Given
        StatusUpdateDTO statusUpdateDTO = new StatusUpdateDTO(StatusTarefa.EM_ANDAMENTO);
        when(tarefaRepository.findById(tarefaId)).thenReturn(Optional.of(tarefa));
        when(tarefaRepository.save(any(Tarefa.class))).thenReturn(tarefa);

        // When
        TarefaResponseDTO resultado = tarefaService.atualizarStatusTarefa(tarefaId, statusUpdateDTO);

        // Then
        assertNotNull(resultado);
        assertEquals(StatusTarefa.EM_ANDAMENTO, tarefa.getStatus());
        verify(tarefaRepository).findById(tarefaId);
        verify(tarefaRepository).save(tarefa);
    }

    @Test
    void atualizarStatusTarefa_DeveLancarBusinessException_QuandoTentaConcluirComSubtarefasPendentes() {
        // Given
        Subtarefa subtarefa = new Subtarefa("Subtarefa", "Descrição", tarefa);
        subtarefa.setStatus(StatusTarefa.PENDENTE);
        tarefa.setSubtarefas(Arrays.asList(subtarefa));
        
        StatusUpdateDTO statusUpdateDTO = new StatusUpdateDTO(StatusTarefa.CONCLUIDA);
        when(tarefaRepository.findById(tarefaId)).thenReturn(Optional.of(tarefa));

        // When & Then
        BusinessException exception = assertThrows(BusinessException.class,
            () -> tarefaService.atualizarStatusTarefa(tarefaId, statusUpdateDTO));
        
        assertEquals("Tarefa não pode ser concluída enquanto houver subtarefas pendentes", exception.getMessage());
        verify(tarefaRepository).findById(tarefaId);
        verify(tarefaRepository, never()).save(any(Tarefa.class));
    }

    @Test
    void atualizarStatusTarefa_DeveLancarResourceNotFoundException_QuandoTarefaNaoExiste() {
        // Given
        StatusUpdateDTO statusUpdateDTO = new StatusUpdateDTO(StatusTarefa.EM_ANDAMENTO);
        when(tarefaRepository.findById(tarefaId)).thenReturn(Optional.empty());

        // When & Then
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
            () -> tarefaService.atualizarStatusTarefa(tarefaId, statusUpdateDTO));
        
        assertTrue(exception.getMessage().contains("Tarefa não encontrado"));
        verify(tarefaRepository).findById(tarefaId);
        verify(tarefaRepository, never()).save(any(Tarefa.class));
    }
}

