package com.weg.centroweg.projetotarefa.domain.repository;

import com.weg.centroweg.projetotarefa.domain.entity.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
