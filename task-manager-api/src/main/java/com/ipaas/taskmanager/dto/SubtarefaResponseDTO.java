package com.ipaas.taskmanager.dto;

import com.ipaas.taskmanager.model.StatusTarefa;
import com.ipaas.taskmanager.model.Subtarefa;

import java.time.LocalDateTime;
import java.util.UUID;

public class SubtarefaResponseDTO {

    private UUID id;
    private String titulo;
    private String descricao;
    private StatusTarefa status;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataConclusao;
    private UUID tarefaId;

    // Construtores
    public SubtarefaResponseDTO() {}

    public SubtarefaResponseDTO(Subtarefa subtarefa) {
        this.id = subtarefa.getId();
        this.titulo = subtarefa.getTitulo();
        this.descricao = subtarefa.getDescricao();
        this.status = subtarefa.getStatus();
        this.dataCriacao = subtarefa.getDataCriacao();
        this.dataConclusao = subtarefa.getDataConclusao();
        this.tarefaId = subtarefa.getTarefa().getId();
    }

    // Getters e Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public StatusTarefa getStatus() {
        return status;
    }

    public void setStatus(StatusTarefa status) {
        this.status = status;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public LocalDateTime getDataConclusao() {
        return dataConclusao;
    }

    public void setDataConclusao(LocalDateTime dataConclusao) {
        this.dataConclusao = dataConclusao;
    }

    public UUID getTarefaId() {
        return tarefaId;
    }

    public void setTarefaId(UUID tarefaId) {
        this.tarefaId = tarefaId;
    }
}

