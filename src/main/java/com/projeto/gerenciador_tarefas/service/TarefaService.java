package com.projeto.gerenciador_tarefas.service;

import com.projeto.gerenciador_tarefas.exception.RecursoNaoEncontradoException;
import com.projeto.gerenciador_tarefas.model.Tarefa;
import com.projeto.gerenciador_tarefas.repository.TarefaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository repository;

    public List<Tarefa> listar() {
        return repository.findAll();
    }

    public Tarefa salvar(Tarefa tarefa) {
        return repository.save(tarefa);
    }

    public Tarefa buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException(
                                "Tarefa não encontrada"));
    }

    public Tarefa atualizar(Long id,
                            Tarefa tarefaAtualizada) {

        Tarefa tarefa = buscarPorId(id);

        tarefa.setTitulo(tarefaAtualizada.getTitulo());
        tarefa.setDescricao(tarefaAtualizada.getDescricao());
        tarefa.setStatus(tarefaAtualizada.getStatus());

        return repository.save(tarefa);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}