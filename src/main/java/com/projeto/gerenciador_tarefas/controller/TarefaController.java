package com.projeto.gerenciador_tarefas.controller;

import com.projeto.gerenciador_tarefas.model.Tarefa;
import com.projeto.gerenciador_tarefas.service.TarefaService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
@CrossOrigin("*")
public class TarefaController {

    @Autowired
    private TarefaService service;

    @GetMapping
    public List<Tarefa> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Tarefa buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Tarefa> salvar(
            @Valid @RequestBody Tarefa tarefa) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.salvar(tarefa));
    }

    @PutMapping("/{id}")
    public Tarefa atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Tarefa tarefa) {

        return service.atualizar(id, tarefa);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id) {

        service.deletar(id);

        return ResponseEntity.noContent().build();
    }
}