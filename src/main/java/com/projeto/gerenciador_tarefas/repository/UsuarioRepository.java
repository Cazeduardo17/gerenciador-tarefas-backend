package com.projeto.gerenciador_tarefas.repository;

import com.projeto.gerenciador_tarefas.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository
        extends JpaRepository<Usuario, Long> {
}
