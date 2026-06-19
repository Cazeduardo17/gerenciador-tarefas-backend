package com.projeto.gerenciador_tarefas.service;

import com.projeto.gerenciador_tarefas.exception.ResourceNotFoundException;
import com.projeto.gerenciador_tarefas.model.Categoria;
import com.projeto.gerenciador_tarefas.model.Tarefa;
import com.projeto.gerenciador_tarefas.model.Usuario;
import com.projeto.gerenciador_tarefas.repository.CategoriaRepository;
import com.projeto.gerenciador_tarefas.repository.TarefaRepository;
import com.projeto.gerenciador_tarefas.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final UsuarioRepository usuarioRepository;
    private final CategoriaRepository categoriaRepository;

    public TarefaService(TarefaRepository tarefaRepository,
                         UsuarioRepository usuarioRepository,
                         CategoriaRepository categoriaRepository) {

        this.tarefaRepository = tarefaRepository;
        this.usuarioRepository = usuarioRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<Tarefa> listarTodos() {
        return tarefaRepository.findAll();
    }

    public Tarefa buscarPorId(Long id) {
        return tarefaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada"));
    }

    public Tarefa salvar(Tarefa tarefa, Long usuarioId, Long categoriaId) {

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));

        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));

        tarefa.setUsuario(usuario);
        tarefa.setCategoria(categoria);
        tarefa.setDataCriacao(LocalDate.now());

        return tarefaRepository.save(tarefa);
    }

    public Tarefa atualizar(Long id, Tarefa nova, Long usuarioId, Long categoriaId) {

        Tarefa tarefa = buscarPorId(id);

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));

        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));

        tarefa.setTitulo(nova.getTitulo());
        tarefa.setDescricao(nova.getDescricao());
        tarefa.setStatus(nova.getStatus());
        tarefa.setUsuario(usuario);
        tarefa.setCategoria(categoria);

        return tarefaRepository.save(tarefa);
    }

    public void deletar(Long id) {
        Tarefa tarefa = buscarPorId(id);
        tarefaRepository.delete(tarefa);
    }
}