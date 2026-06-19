package com.projeto.gerenciador_tarefas.service;

import com.projeto.gerenciador_tarefas.exception.ResourceNotFoundException;
import com.projeto.gerenciador_tarefas.model.Categoria;
import com.projeto.gerenciador_tarefas.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public List<Categoria> listarTodos() {
        return repository.findAll();
    }

    public Categoria buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));
    }

    public Categoria salvar(Categoria categoria) {
        return repository.save(categoria);
    }

    public Categoria atualizar(Long id, Categoria nova) {
        Categoria categoria = buscarPorId(id);

        categoria.setNome(nova.getNome());
        categoria.setDescricao(nova.getDescricao());

        return repository.save(categoria);
    }

    public void deletar(Long id) {
        Categoria categoria = buscarPorId(id);
        repository.delete(categoria);
    }
}