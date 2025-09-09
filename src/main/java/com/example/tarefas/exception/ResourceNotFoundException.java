package com.example.tarefas.exception;

public class ResourceNotFoundException extends RuntimeException {
	private static final long serialVersionUID = 1L; // adiciona o serialVersionUID
	
	public ResourceNotFoundException(String message) {
		super(message);
	}
}