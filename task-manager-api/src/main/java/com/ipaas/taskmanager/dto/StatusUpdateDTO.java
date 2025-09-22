package com.ipaas.taskmanager.dto;

import com.ipaas.taskmanager.model.StatusTarefa;
import javax.validation.constraints.NotNull;

public class StatusUpdateDTO {

    @NotNull(message = "Status é obrigatório")
    private StatusTarefa status;

    // Construtores
    public StatusUpdateDTO() {}

    public StatusUpdateDTO(StatusTarefa status) {
        this.status = status;
    }

    // Getters e Setters
    public StatusTarefa getStatus() {
        return status;
    }

    public void setStatus(StatusTarefa status) {
        this.status = status;
    }
}

