package com.projeto.gerenciador_tarefas.controller;

import com.projeto.gerenciador_tarefas.model.Categoria;
import com.projeto.gerenciador_tarefas.service.CategoriaService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
@CrossOrigin("*")
public class CategoriaController {

    @Autowired
    private CategoriaService service;

    @GetMapping
    public List<Categoria> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Categoria buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Categoria> salvar(
            @Valid @RequestBody Categoria categoria) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.salvar(categoria));
    }

    @PutMapping("/{id}")
    public Categoria atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Categoria categoria) {

        return service.atualizar(id, categoria);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id) {

        service.deletar(id);

        return ResponseEntity.noContent().build();
    }
}