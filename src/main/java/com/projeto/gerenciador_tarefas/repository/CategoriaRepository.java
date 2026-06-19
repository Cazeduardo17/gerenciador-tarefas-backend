package com.projeto.gerenciador_tarefas.repository;

import com.projeto.gerenciador_tarefas.model.Categoria;
import com.projeto.gerenciador_tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository
        extends JpaRepository<Categoria, Long> {
}

