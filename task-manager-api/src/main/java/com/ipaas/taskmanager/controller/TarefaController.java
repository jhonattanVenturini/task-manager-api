package com.ipaas.taskmanager.controller;

import com.ipaas.taskmanager.dto.StatusUpdateDTO;
import com.ipaas.taskmanager.dto.TarefaRequestDTO;
import com.ipaas.taskmanager.dto.TarefaResponseDTO;
import com.ipaas.taskmanager.model.StatusTarefa;
import com.ipaas.taskmanager.service.TarefaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tarefas")
@Tag(name = "Tarefas", description = "API para gerenciamento de tarefas")
@CrossOrigin(origins = "*")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @PostMapping
    @Operation(summary = "Criar nova tarefa", description = "Cria uma nova tarefa para um usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Tarefa criada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<TarefaResponseDTO> criarTarefa(
            @Valid @RequestBody TarefaRequestDTO requestDTO) {
        TarefaResponseDTO responseDTO = tarefaService.criarTarefa(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @GetMapping
    @Operation(summary = "Listar tarefas com filtros", description = "Lista tarefas com filtros opcionais de status e usuário, com paginação")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de tarefas retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<?> listarTarefas(
            @Parameter(description = "Status da tarefa para filtrar")
            @RequestParam(required = false) StatusTarefa status,
            @Parameter(description = "ID do usuário para filtrar")
            @RequestParam(required = false) UUID usuarioId,
            @Parameter(description = "Número da página (padrão: 0)")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Tamanho da página (padrão: 10)")
            @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Campo para ordenação (padrão: dataCriacao)")
            @RequestParam(defaultValue = "dataCriacao") String sortBy,
            @Parameter(description = "Direção da ordenação (padrão: desc)")
            @RequestParam(defaultValue = "desc") String sortDir) {

        // Se apenas status for fornecido (para compatibilidade com requisito básico)
        if (status != null && usuarioId == null && page == 0 && size == 10) {
            List<TarefaResponseDTO> tarefas = tarefaService.listarTarefasPorStatus(status);
            return ResponseEntity.ok(tarefas);
        }

        // Caso contrário, usar paginação
        Sort.Direction direction = sortDir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        Page<TarefaResponseDTO> tarefas = tarefaService.listarTarefasComFiltros(status, usuarioId, pageable);
        return ResponseEntity.ok(tarefas);
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Atualizar status da tarefa", description = "Atualiza o status de uma tarefa específica")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Status atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos ou regra de negócio violada"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<TarefaResponseDTO> atualizarStatusTarefa(
            @Parameter(description = "ID da tarefa", required = true)
            @PathVariable UUID id,
            @Valid @RequestBody StatusUpdateDTO statusUpdateDTO) {
        TarefaResponseDTO responseDTO = tarefaService.atualizarStatusTarefa(id, statusUpdateDTO);
        return ResponseEntity.ok(responseDTO);
    }
}

