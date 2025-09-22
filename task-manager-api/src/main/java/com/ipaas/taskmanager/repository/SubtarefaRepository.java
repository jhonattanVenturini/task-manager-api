package com.ipaas.taskmanager.repository;

import com.ipaas.taskmanager.model.Subtarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SubtarefaRepository extends JpaRepository<Subtarefa, UUID> {
    
    List<Subtarefa> findByTarefaId(UUID tarefaId);
}

