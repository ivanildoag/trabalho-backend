package com.ivanildo.trabalho.controller;

import com.ivanildo.trabalho.model.Tarefa;
import com.ivanildo.trabalho.repository.TarefaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    private TarefaRepository repository;

    TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Tarefa inserir(@RequestBody Tarefa tarefa) {
        return repository.save(tarefa);
    }

    @GetMapping
    public List<Tarefa> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable("id") Long id) {
        return repository.findById(id)
                .map(record -> ResponseEntity.ok().body(record))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> remover(@PathVariable("id") Long id) {
        return repository.findById(id)
                .map(record -> {
                    repository.deleteById(id);
                    return ResponseEntity.ok().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable("id") Long id, @RequestBody Tarefa tarefa) {
        return repository.findById(id)
                .map(record -> {
                    var nome = tarefa.getNome();
                    var responsavel = tarefa.getReponsavel();
                    var dataEntrega = tarefa.getDataEntrega();
                    if (nome != null) record.setNome(nome);
                    if (responsavel != null) record.setReponsavel(responsavel);
                    if (dataEntrega != null) record.setDataEntrega(dataEntrega);
                    Tarefa tarefaAtualizada = repository.save(record);
                    return ResponseEntity.ok().body(tarefaAtualizada);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
