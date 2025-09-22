package com.ipaas.taskmanager.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ipaas.taskmanager.dto.UsuarioRequestDTO;
import com.ipaas.taskmanager.dto.UsuarioResponseDTO;
import com.ipaas.taskmanager.exception.BusinessException;
import com.ipaas.taskmanager.exception.ResourceNotFoundException;
import com.ipaas.taskmanager.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UsuarioController.class)
class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UsuarioService usuarioService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void criarUsuario_DeveRetornar201_QuandoDadosValidos() throws Exception {
        // Given
        UsuarioRequestDTO requestDTO = new UsuarioRequestDTO("João Silva", "joao@email.com");
        UsuarioResponseDTO responseDTO = new UsuarioResponseDTO(UUID.randomUUID(), "João Silva", "joao@email.com");
        
        when(usuarioService.criarUsuario(any(UsuarioRequestDTO.class))).thenReturn(responseDTO);

        // When & Then
        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("João Silva"))
                .andExpect(jsonPath("$.email").value("joao@email.com"));
    }

    @Test
    void criarUsuario_DeveRetornar400_QuandoNomeVazio() throws Exception {
        // Given
        UsuarioRequestDTO requestDTO = new UsuarioRequestDTO("", "joao@email.com");

        // When & Then
        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.nome").exists());
    }

    @Test
    void criarUsuario_DeveRetornar400_QuandoEmailInvalido() throws Exception {
        // Given
        UsuarioRequestDTO requestDTO = new UsuarioRequestDTO("João Silva", "email-invalido");

        // When & Then
        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.email").exists());
    }

    @Test
    void criarUsuario_DeveRetornar400_QuandoEmailJaExiste() throws Exception {
        // Given
        UsuarioRequestDTO requestDTO = new UsuarioRequestDTO("João Silva", "joao@email.com");
        
        when(usuarioService.criarUsuario(any(UsuarioRequestDTO.class)))
                .thenThrow(new BusinessException("Email já está em uso: joao@email.com"));

        // When & Then
        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Email já está em uso: joao@email.com"));
    }

    @Test
    void buscarUsuarioPorId_DeveRetornar200_QuandoUsuarioExiste() throws Exception {
        // Given
        UUID usuarioId = UUID.randomUUID();
        UsuarioResponseDTO responseDTO = new UsuarioResponseDTO(usuarioId, "João Silva", "joao@email.com");
        
        when(usuarioService.buscarUsuarioPorId(usuarioId)).thenReturn(responseDTO);

        // When & Then
        mockMvc.perform(get("/usuarios/{id}", usuarioId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(usuarioId.toString()))
                .andExpect(jsonPath("$.nome").value("João Silva"))
                .andExpect(jsonPath("$.email").value("joao@email.com"));
    }

    @Test
    void buscarUsuarioPorId_DeveRetornar404_QuandoUsuarioNaoExiste() throws Exception {
        // Given
        UUID usuarioId = UUID.randomUUID();
        
        when(usuarioService.buscarUsuarioPorId(usuarioId))
                .thenThrow(new ResourceNotFoundException("Usuario", "id", usuarioId));

        // When & Then
        mockMvc.perform(get("/usuarios/{id}", usuarioId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").exists());
    }
}

