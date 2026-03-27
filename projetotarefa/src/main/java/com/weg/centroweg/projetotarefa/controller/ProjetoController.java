package com.weg.centroweg.projetotarefa.controller;

import com.weg.centroweg.projetotarefa.app.dto.projeto.ProjetoRequestDto;
import com.weg.centroweg.projetotarefa.app.dto.projeto.ProjetoResponseDto;
import com.weg.centroweg.projetotarefa.app.service.ProjetoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/projetos")
public class ProjetoController {

    private final ProjetoService service;

    @PostMapping
    public ResponseEntity<ProjetoResponseDto> save (@Valid @RequestBody ProjetoRequestDto request){

        ProjetoResponseDto response = service.criarProjeto(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ProjetoResponseDto>> findAll (){
        List<ProjetoResponseDto> response = service.listarProjetos();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjetoResponseDto> findById (@PathVariable Long id){
        ProjetoResponseDto response = service.buscarProjetoPorId(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjetoResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody ProjetoRequestDto request
    ) {
        ProjetoResponseDto response = service.atualizarProjeto(id, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete (@PathVariable Long id){
        service.deletarProjeto(id);

        return ResponseEntity.noContent().build();
    }
}
