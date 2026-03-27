package com.weg.centroweg.projetotarefa.app.dto.tarefa;

public record TarefaRequestDto(
        String nome,
        String descricao,
        Long projetoId
) {
}
