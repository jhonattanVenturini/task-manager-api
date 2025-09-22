package com.ipaas.taskmanager.repository;

import com.ipaas.taskmanager.model.StatusTarefa;
import com.ipaas.taskmanager.model.Tarefa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, UUID> {
    
    List<Tarefa> findByStatus(StatusTarefa status);
    
    List<Tarefa> findByUsuarioId(UUID usuarioId);
    
    List<Tarefa> findByStatusAndUsuarioId(StatusTarefa status, UUID usuarioId);
    
    @Query("SELECT t FROM Tarefa t WHERE " +
           "(:status IS NULL OR t.status = :status) AND " +
           "(:usuarioId IS NULL OR t.usuario.id = :usuarioId)")
    Page<Tarefa> findByFilters(@Param("status") StatusTarefa status, 
                              @Param("usuarioId") UUID usuarioId, 
                              Pageable pageable);
}

