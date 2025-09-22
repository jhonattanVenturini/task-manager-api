package com.ipaas.taskmanager.service;

import com.ipaas.taskmanager.dto.UsuarioRequestDTO;
import com.ipaas.taskmanager.dto.UsuarioResponseDTO;
import com.ipaas.taskmanager.exception.BusinessException;
import com.ipaas.taskmanager.exception.ResourceNotFoundException;
import com.ipaas.taskmanager.model.Usuario;
import com.ipaas.taskmanager.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public UsuarioResponseDTO criarUsuario(UsuarioRequestDTO requestDTO) {
        // Verificar se email já existe
        if (usuarioRepository.existsByEmail(requestDTO.getEmail())) {
            throw new BusinessException("Email já está em uso: " + requestDTO.getEmail());
        }

        Usuario usuario = new Usuario(requestDTO.getNome(), requestDTO.getEmail());
        usuario = usuarioRepository.save(usuario);

        return new UsuarioResponseDTO(usuario);
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarUsuarioPorId(UUID id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario", "id", id));

        return new UsuarioResponseDTO(usuario);
    }

    @Transactional(readOnly = true)
    public Usuario buscarUsuarioEntityPorId(UUID id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario", "id", id));
    }
}

