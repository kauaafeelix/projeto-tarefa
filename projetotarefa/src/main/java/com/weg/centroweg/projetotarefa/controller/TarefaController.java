package com.weg.centroweg.projetotarefa.controller;


import com.weg.centroweg.projetotarefa.app.dto.tarefa.TarefaRequestDto;
import com.weg.centroweg.projetotarefa.app.dto.tarefa.TarefaResponseDto;
import com.weg.centroweg.projetotarefa.app.service.TarefaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaService service;

    @PostMapping
    public ResponseEntity<TarefaResponseDto> save (
            @Valid @RequestBody TarefaRequestDto request
    ){

        TarefaResponseDto response = service.criarTarefa(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TarefaResponseDto>> findAll (){
        List<TarefaResponseDto> response = service.listarTarefas();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TarefaResponseDto> findById (@PathVariable Long id){
        TarefaResponseDto response = service.buscarTarefaPorId(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/projeto/id/{projetoId}")
    public ResponseEntity<List<TarefaResponseDto>> findByProjetoId (@PathVariable Long projetoId) {
        List<TarefaResponseDto> response = service.listarTarefasPorProjetoId(projetoId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/projeto/nome/{projetoNome}")
    public ResponseEntity<List<TarefaResponseDto>> findByProjetoNome (@PathVariable String projetoNome) {
        List<TarefaResponseDto> response = service.listarTarefasPorProjetoNome(projetoNome);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/busca")

    public ResponseEntity<TarefaResponseDto> findByIdAndNome (
            @RequestParam Long id,
            @RequestParam String nome
    ) {
        TarefaResponseDto response = service.buscarTarefaPorIdENome(id, nome);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TarefaResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody TarefaRequestDto request
    ) {
        TarefaResponseDto response = service.atualizarTarefa(id, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete (@PathVariable Long id){
        service.deletarTarefa(id);

        return ResponseEntity.noContent().build();
    }
}
