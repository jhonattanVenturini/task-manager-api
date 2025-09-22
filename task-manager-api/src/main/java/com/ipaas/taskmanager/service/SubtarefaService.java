package com.ipaas.taskmanager.service;

import com.ipaas.taskmanager.dto.StatusUpdateDTO;
import com.ipaas.taskmanager.dto.SubtarefaRequestDTO;
import com.ipaas.taskmanager.dto.SubtarefaResponseDTO;
import com.ipaas.taskmanager.exception.ResourceNotFoundException;
import com.ipaas.taskmanager.model.Subtarefa;
import com.ipaas.taskmanager.model.Tarefa;
import com.ipaas.taskmanager.repository.SubtarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class SubtarefaService {

    @Autowired
    private SubtarefaRepository subtarefaRepository;

    @Autowired
    private TarefaService tarefaService;

    public SubtarefaResponseDTO criarSubtarefa(UUID tarefaId, SubtarefaRequestDTO requestDTO) {
        Tarefa tarefa = tarefaService.buscarTarefaEntityPorId(tarefaId);

        Subtarefa subtarefa = new Subtarefa(requestDTO.getTitulo(), requestDTO.getDescricao(), tarefa);
        subtarefa = subtarefaRepository.save(subtarefa);

        return new SubtarefaResponseDTO(subtarefa);
    }

    @Transactional(readOnly = true)
    public List<SubtarefaResponseDTO> listarSubtarefasPorTarefa(UUID tarefaId) {
        // Verificar se a tarefa existe
        tarefaService.buscarTarefaEntityPorId(tarefaId);

        List<Subtarefa> subtarefas = subtarefaRepository.findByTarefaId(tarefaId);
        return subtarefas.stream()
                .map(SubtarefaResponseDTO::new)
                .collect(Collectors.toList());
    }

    public SubtarefaResponseDTO atualizarStatusSubtarefa(UUID id, StatusUpdateDTO statusUpdateDTO) {
        Subtarefa subtarefa = subtarefaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subtarefa", "id", id));

        subtarefa.atualizarStatus(statusUpdateDTO.getStatus());
        subtarefa = subtarefaRepository.save(subtarefa);

        return new SubtarefaResponseDTO(subtarefa);
    }
}

