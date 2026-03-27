package com.weg.centroweg.projetotarefa.app.mapper;

import com.weg.centroweg.projetotarefa.app.dto.tarefa.TarefaRequestDto;
import com.weg.centroweg.projetotarefa.app.dto.tarefa.TarefaResponseDto;
import com.weg.centroweg.projetotarefa.domain.entity.Tarefa;
import org.springframework.stereotype.Component;

@Component
public class TarefaMapper {

    public Tarefa toEntity(TarefaRequestDto request){
        return new Tarefa(
                request.nome(),
                request.descricao()
        );
    }

    public TarefaResponseDto toDto (Tarefa tarefa){
        return new TarefaResponseDto(
                tarefa.getId(),
                tarefa.getNome(),
                tarefa.getDescricao(),
                tarefa.getProjeto().getNome()
        );
    }
}
