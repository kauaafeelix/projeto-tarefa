package com.weg.centroweg.projetotarefa.app.service;

import com.weg.centroweg.projetotarefa.app.dto.projeto.ProjetoRequestDto;
import com.weg.centroweg.projetotarefa.app.dto.projeto.ProjetoResponseDto;
import com.weg.centroweg.projetotarefa.app.dto.tarefa.TarefaRequestDto;
import com.weg.centroweg.projetotarefa.app.dto.tarefa.TarefaResponseDto;
import com.weg.centroweg.projetotarefa.app.mapper.TarefaMapper;
import com.weg.centroweg.projetotarefa.domain.entity.Projeto;
import com.weg.centroweg.projetotarefa.domain.entity.Tarefa;
import com.weg.centroweg.projetotarefa.domain.repository.ProjetoRepository;
import com.weg.centroweg.projetotarefa.domain.repository.TarefaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class TarefaService {

    private final ProjetoRepository projetoRepository;
    private final TarefaMapper tarefaMapper;
    private final TarefaRepository tarefaRepository;



    public TarefaResponseDto criarTarefa(TarefaRequestDto request){

        Projeto projeto = projetoRepository.findById(request.projetoId())
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado"));

        Tarefa tarefa = tarefaMapper.toEntity(request);

        tarefa.setProjeto(projeto);

        tarefaRepository.save(tarefa);

        return tarefaMapper.toDto(tarefa);
    }

    public List<TarefaResponseDto> listarTarefas(){

        return tarefaRepository.findAll()
                .stream()
                .map(tarefaMapper::toDto)
                .toList();

    }

    public List<TarefaResponseDto> listarTarefasPorProjetoId(Long projetoId){

        return tarefaRepository.findByProjetoId(projetoId)
                .stream()
                .map(tarefaMapper::toDto)
                .toList();

    }

    public List<TarefaResponseDto> listarTarefasPorProjetoNome(String projetoNome){

        return tarefaRepository.findByProjeto_Nome(projetoNome)
                .stream()
                .map(tarefaMapper::toDto)
                .toList();

    }

    public TarefaResponseDto buscarTarefaPorIdENome(Long id, String nome){

        Tarefa tarefa = tarefaRepository.findByIdAndNome(id, nome)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrado"));

        return tarefaMapper.toDto(tarefa);

    }

    public TarefaResponseDto buscarTarefaPorId(Long id){
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrado"));

        return tarefaMapper.toDto(tarefa);
    }

    public TarefaResponseDto atualizarTarefa(Long id, TarefaRequestDto request){
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrado"));

        Projeto projeto = projetoRepository.findById(request.projetoId())
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado"));

        tarefa.setNome(request.nome());
        tarefa.setDescricao(request.descricao());
        tarefa.setProjeto(projeto);

        tarefaRepository.save(tarefa);

        return tarefaMapper.toDto(tarefa);
    }

    public void deletarTarefa(Long id) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrado"));

        tarefaRepository.delete(tarefa);
    }
}
