package com.projeto.gerenciador_tarefas.service;

import com.projeto.gerenciador_tarefas.exception.RecursoNaoEncontradoException;
import com.projeto.gerenciador_tarefas.model.Categoria;
import com.projeto.gerenciador_tarefas.repository.CategoriaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository;

    public List<Categoria> listar() {
        return repository.findAll();
    }

    public Categoria salvar(Categoria categoria) {
        return repository.save(categoria);
    }

    public Categoria buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException(
                                "Categoria não encontrada"));
    }

    public Categoria atualizar(Long id,
                               Categoria categoriaAtualizada) {

        Categoria categoria = buscarPorId(id);

        categoria.setNome(categoriaAtualizada.getNome());
        categoria.setDescricao(categoriaAtualizada.getDescricao());

        return repository.save(categoria);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}