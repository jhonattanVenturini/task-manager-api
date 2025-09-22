package com.ipaas.taskmanager.service;

import com.ipaas.taskmanager.dto.StatusUpdateDTO;
import com.ipaas.taskmanager.dto.TarefaRequestDTO;
import com.ipaas.taskmanager.dto.TarefaResponseDTO;
import com.ipaas.taskmanager.exception.BusinessException;
import com.ipaas.taskmanager.exception.ResourceNotFoundException;
import com.ipaas.taskmanager.model.StatusTarefa;
import com.ipaas.taskmanager.model.Tarefa;
import com.ipaas.taskmanager.model.Usuario;
import com.ipaas.taskmanager.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    @Autowired
    private UsuarioService usuarioService;

    public TarefaResponseDTO criarTarefa(TarefaRequestDTO requestDTO) {
        Usuario usuario = usuarioService.buscarUsuarioEntityPorId(requestDTO.getUsuarioId());

        Tarefa tarefa = new Tarefa(requestDTO.getTitulo(), requestDTO.getDescricao(), usuario);
        tarefa = tarefaRepository.save(tarefa);

        return new TarefaResponseDTO(tarefa);
    }

    @Transactional(readOnly = true)
    public List<TarefaResponseDTO> listarTarefasPorStatus(StatusTarefa status) {
        List<Tarefa> tarefas = tarefaRepository.findByStatus(status);
        return tarefas.stream()
                .map(TarefaResponseDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<TarefaResponseDTO> listarTarefasComFiltros(StatusTarefa status, UUID usuarioId, Pageable pageable) {
        Page<Tarefa> tarefas = tarefaRepository.findByFilters(status, usuarioId, pageable);
        return tarefas.map(TarefaResponseDTO::new);
    }

    public TarefaResponseDTO atualizarStatusTarefa(UUID id, StatusUpdateDTO statusUpdateDTO) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa", "id", id));

        // Verificar se pode ser concluída (regra de negócio das subtarefas)
        if (statusUpdateDTO.getStatus() == StatusTarefa.CONCLUIDA && !tarefa.podeSerConcluida()) {
            throw new BusinessException("Tarefa não pode ser concluída enquanto houver subtarefas pendentes");
        }

        tarefa.atualizarStatus(statusUpdateDTO.getStatus());
        tarefa = tarefaRepository.save(tarefa);

        return new TarefaResponseDTO(tarefa);
    }

    @Transactional(readOnly = true)
    public Tarefa buscarTarefaEntityPorId(UUID id) {
        return tarefaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa", "id", id));
    }
}

