package com.prova.receita.controller;

import com.prova.receita.model.Receita;
import com.prova.receita.service.ReceitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/receitas")
public class ReceitaController {

    @Autowired
    private ReceitaService service;

    @GetMapping
    public List<Receita> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Receita> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Receita> create(@RequestBody Receita receita) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(receita));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Receita> update(@PathVariable Long id, @RequestBody Receita receita) {
        return ResponseEntity.ok(service.update(id, receita));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{receitaId}/ingredientes/{ingredienteId}")
    public ResponseEntity<Receita> addIngrediente(
            @PathVariable Long receitaId,
            @PathVariable Long ingredienteId) {
        return ResponseEntity.ok(service.addIngrediente(receitaId, ingredienteId));
    }

    @DeleteMapping("/{receitaId}/ingredientes/{ingredienteId}")
    public ResponseEntity<Receita> removeIngrediente(
            @PathVariable Long receitaId,
            @PathVariable Long ingredienteId) {
        return ResponseEntity.ok(service.removeIngrediente(receitaId, ingredienteId));
    }
}

