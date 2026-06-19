package com.projeto.gerenciador_tarefas.controller;

import com.projeto.gerenciador_tarefas.model.Tarefa;
import com.projeto.gerenciador_tarefas.service.TarefaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
@CrossOrigin(origins = "*")
public class TarefaController {

    private final TarefaService service;

    public TarefaController(TarefaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Tarefa> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Tarefa buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Tarefa> criar(@RequestBody Tarefa tarefa,
                                        @RequestParam Long usuarioId,
                                        @RequestParam Long categoriaId) {

        return ResponseEntity.status(201)
                .body(service.salvar(tarefa, usuarioId, categoriaId));
    }

    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id,
                            @RequestBody Tarefa tarefa,
                            @RequestParam Long usuarioId,
                            @RequestParam Long categoriaId) {

        return service.atualizar(id, tarefa, usuarioId, categoriaId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}