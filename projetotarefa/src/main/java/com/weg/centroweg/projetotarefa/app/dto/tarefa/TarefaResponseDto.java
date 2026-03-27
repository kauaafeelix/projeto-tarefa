package com.weg.centroweg.projetotarefa.app.dto.tarefa;

public record TarefaResponseDto(
        Long id,
        String nome,
        String descricao,
        String nomeProjeto
) {
}
