package com.example.tarefas.controller;

import com.example.tarefas.entity.Tarefa;
import com.example.tarefas.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {

	private final TarefaService service;
	
	public TarefaController(TarefaService service) {
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<Tarefa> criar(@Valid @RequestBody Tarefa tarefa) {
		Tarefa criada = service.criar(tarefa);
		return ResponseEntity.status(HttpStatus.CREATED).body(criada);
	}
	
	@GetMapping
	public ResponseEntity<List<Tarefa>> listar() {
		return ResponseEntity.ok(service.listar());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Tarefa> buscar(@PathVariable Long id) {
		return ResponseEntity.ok(service.buscar(id));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @Valid @RequestBody Tarefa tarefa) {
		return ResponseEntity.ok(service.atualizar(id, tarefa));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> remover(@PathVariable Long id) {
		service.remover(id);
		return ResponseEntity.noContent().build();
	}
}