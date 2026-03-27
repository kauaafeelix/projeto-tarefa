package com.weg.centroweg.projetotarefa.app.service;

import com.weg.centroweg.projetotarefa.app.dto.projeto.ProjetoRequestDto;
import com.weg.centroweg.projetotarefa.app.dto.projeto.ProjetoResponseDto;
import com.weg.centroweg.projetotarefa.app.mapper.ProjetoMapper;
import com.weg.centroweg.projetotarefa.domain.entity.Projeto;
import com.weg.centroweg.projetotarefa.domain.repository.ProjetoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProjetoService {

    private final ProjetoRepository repository;
    private final ProjetoMapper mapper;

    public ProjetoResponseDto criarProjeto(ProjetoRequestDto request){
        Projeto projeto = mapper.toEntity(request);

        repository.save(projeto);

        return mapper.toDto(projeto);
    }

    public List<ProjetoResponseDto> listarProjetos(){

        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();

    }

    public ProjetoResponseDto buscarProjetoPorId(Long id){
        Projeto projeto = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado"));

        return mapper.toDto(projeto);
    }

        public ProjetoResponseDto atualizarProjeto(Long id, ProjetoRequestDto request){
            Projeto projeto = repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Projeto não encontrado"));

            projeto.setNome(request.nome());
            projeto.setDescricao(request.descricao());

            repository.save(projeto);

            return mapper.toDto(projeto);
        }

        public void deletarProjeto(Long id) {
            Projeto projeto = repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Projeto não encontrado"));

            repository.delete(projeto);
        }

}
