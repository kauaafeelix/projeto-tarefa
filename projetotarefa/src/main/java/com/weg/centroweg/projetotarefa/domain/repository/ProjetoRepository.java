package com.weg.centroweg.projetotarefa.domain.repository;

import com.weg.centroweg.projetotarefa.domain.entity.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
}
