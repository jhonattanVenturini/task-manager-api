package com.ipaas.taskmanager.controller;

import com.ipaas.taskmanager.dto.StatusUpdateDTO;
import com.ipaas.taskmanager.dto.SubtarefaRequestDTO;
import com.ipaas.taskmanager.dto.SubtarefaResponseDTO;
import com.ipaas.taskmanager.service.SubtarefaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@Tag(name = "Subtarefas", description = "API para gerenciamento de subtarefas")
@CrossOrigin(origins = "*")
public class SubtarefaController {

    @Autowired
    private SubtarefaService subtarefaService;

    @PostMapping("/tarefas/{tarefaId}/subtarefas")
    @Operation(summary = "Criar nova subtarefa", description = "Cria uma nova subtarefa para uma tarefa específica")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Subtarefa criada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<SubtarefaResponseDTO> criarSubtarefa(
            @Parameter(description = "ID da tarefa", required = true)
            @PathVariable UUID tarefaId,
            @Valid @RequestBody SubtarefaRequestDTO requestDTO) {
        SubtarefaResponseDTO responseDTO = subtarefaService.criarSubtarefa(tarefaId, requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @GetMapping("/tarefas/{tarefaId}/subtarefas")
    @Operation(summary = "Listar subtarefas da tarefa", description = "Lista todas as subtarefas de uma tarefa específica")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de subtarefas retornada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<SubtarefaResponseDTO>> listarSubtarefasPorTarefa(
            @Parameter(description = "ID da tarefa", required = true)
            @PathVariable UUID tarefaId) {
        List<SubtarefaResponseDTO> subtarefas = subtarefaService.listarSubtarefasPorTarefa(tarefaId);
        return ResponseEntity.ok(subtarefas);
    }

    @PatchMapping("/subtarefas/{id}/status")
    @Operation(summary = "Atualizar status da subtarefa", description = "Atualiza o status de uma subtarefa específica")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Status atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Subtarefa não encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<SubtarefaResponseDTO> atualizarStatusSubtarefa(
            @Parameter(description = "ID da subtarefa", required = true)
            @PathVariable UUID id,
            @Valid @RequestBody StatusUpdateDTO statusUpdateDTO) {
        SubtarefaResponseDTO responseDTO = subtarefaService.atualizarStatusSubtarefa(id, statusUpdateDTO);
        return ResponseEntity.ok(responseDTO);
    }
}

