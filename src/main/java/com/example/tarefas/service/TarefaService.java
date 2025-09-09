package com.example.tarefas.service;

import com.example.tarefas.entity.Tarefa;
import com.example.tarefas.exception.ResourceNotFoundException;
import com.example.tarefas.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

	private final TarefaRepository repository;
	
	public TarefaService(TarefaRepository repository) {
		this.repository = repository;
	}
	
	public Tarefa criar(Tarefa t) {
		return repository.save(t);
	}
	
	public List<Tarefa> listar() {
		return repository.findAll();
	}
	
	public Tarefa buscar(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada: id=" + id));
	}	
	
	public Tarefa atualizar(Long id, Tarefa dados) {
		Tarefa existente = buscar(id);
		existente.setNome(dados.getNome());
		existente.setDataEntrega(dados.getDataEntrega());
		existente.setResponsavel(dados.getResponsavel());
		return repository.save(existente);
	}
	
	public void remover(Long id) {
		Tarefa existente = buscar(id);
		repository.delete(existente);
	}
}