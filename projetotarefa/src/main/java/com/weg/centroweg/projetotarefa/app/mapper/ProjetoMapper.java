package com.weg.centroweg.projetotarefa.app.mapper;

import com.weg.centroweg.projetotarefa.app.dto.projeto.ProjetoRequestDto;
import com.weg.centroweg.projetotarefa.app.dto.projeto.ProjetoResponseDto;
import com.weg.centroweg.projetotarefa.domain.entity.Projeto;
import org.springframework.stereotype.Component;

@Component
public class ProjetoMapper {

    public Projeto toEntity(ProjetoRequestDto dto) {
        return new Projeto(
                dto.nome(),
                dto.descricao()
        );
    }

    public ProjetoResponseDto toDto(Projeto projeto) {
        return new ProjetoResponseDto(
                projeto.getId(),
                projeto.getNome(),
                projeto.getDescricao()
        );
    }
}
