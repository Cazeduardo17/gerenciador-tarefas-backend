package com.projeto.gerenciador_tarefas.service;

import com.projeto.gerenciador_tarefas.exception.ResourceNotFoundException;
import com.projeto.gerenciador_tarefas.model.Usuario;
import com.projeto.gerenciador_tarefas.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> listarTodos() {
        return repository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
    }

    public Usuario salvar(Usuario usuario) {
        return repository.save(usuario);
    }

    public Usuario atualizar(Long id, Usuario novo) {
        Usuario usuario = buscarPorId(id);

        usuario.setNome(novo.getNome());
        usuario.setEmail(novo.getEmail());

        return repository.save(usuario);
    }

    public void deletar(Long id) {
        Usuario usuario = buscarPorId(id);
        repository.delete(usuario);
    }
}