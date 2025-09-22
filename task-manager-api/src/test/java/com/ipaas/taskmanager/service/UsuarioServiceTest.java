package com.ipaas.taskmanager.service;

import com.ipaas.taskmanager.dto.UsuarioRequestDTO;
import com.ipaas.taskmanager.dto.UsuarioResponseDTO;
import com.ipaas.taskmanager.exception.BusinessException;
import com.ipaas.taskmanager.exception.ResourceNotFoundException;
import com.ipaas.taskmanager.model.Usuario;
import com.ipaas.taskmanager.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private UsuarioRequestDTO usuarioRequestDTO;
    private Usuario usuario;
    private UUID usuarioId;

    @BeforeEach
    void setUp() {
        usuarioId = UUID.randomUUID();
        usuarioRequestDTO = new UsuarioRequestDTO("João Silva", "joao@email.com");
        usuario = new Usuario("João Silva", "joao@email.com");
        usuario.setId(usuarioId);
    }

    @Test
    void criarUsuario_DeveRetornarUsuarioResponseDTO_QuandoDadosValidos() {
        // Given
        when(usuarioRepository.existsByEmail(anyString())).thenReturn(false);
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        // When
        UsuarioResponseDTO resultado = usuarioService.criarUsuario(usuarioRequestDTO);

        // Then
        assertNotNull(resultado);
        assertEquals(usuarioId, resultado.getId());
        assertEquals("João Silva", resultado.getNome());
        assertEquals("joao@email.com", resultado.getEmail());
        verify(usuarioRepository).existsByEmail("joao@email.com");
        verify(usuarioRepository).save(any(Usuario.class));
    }

    @Test
    void criarUsuario_DeveLancarBusinessException_QuandoEmailJaExiste() {
        // Given
        when(usuarioRepository.existsByEmail(anyString())).thenReturn(true);

        // When & Then
        BusinessException exception = assertThrows(BusinessException.class, 
            () -> usuarioService.criarUsuario(usuarioRequestDTO));
        
        assertEquals("Email já está em uso: joao@email.com", exception.getMessage());
        verify(usuarioRepository).existsByEmail("joao@email.com");
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void buscarUsuarioPorId_DeveRetornarUsuarioResponseDTO_QuandoUsuarioExiste() {
        // Given
        when(usuarioRepository.findById(usuarioId)).thenReturn(Optional.of(usuario));

        // When
        UsuarioResponseDTO resultado = usuarioService.buscarUsuarioPorId(usuarioId);

        // Then
        assertNotNull(resultado);
        assertEquals(usuarioId, resultado.getId());
        assertEquals("João Silva", resultado.getNome());
        assertEquals("joao@email.com", resultado.getEmail());
        verify(usuarioRepository).findById(usuarioId);
    }

    @Test
    void buscarUsuarioPorId_DeveLancarResourceNotFoundException_QuandoUsuarioNaoExiste() {
        // Given
        when(usuarioRepository.findById(usuarioId)).thenReturn(Optional.empty());

        // When & Then
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
            () -> usuarioService.buscarUsuarioPorId(usuarioId));
        
        assertTrue(exception.getMessage().contains("Usuario não encontrado"));
        verify(usuarioRepository).findById(usuarioId);
    }
}

