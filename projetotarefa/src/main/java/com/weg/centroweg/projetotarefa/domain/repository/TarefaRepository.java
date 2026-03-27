package com.weg.centroweg.projetotarefa.domain.repository;

import com.weg.centroweg.projetotarefa.domain.entity.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

    List<Tarefa> findByProjetoId(Long projetoId);

    List<Tarefa> findByProjeto_Nome(String projetoNome);

    Optional<Tarefa> findByIdAndNome(Long id, String nome);
}
