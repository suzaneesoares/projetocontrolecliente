package com.projetoControleClientes.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoControleClientes.entities.Cliente;
import com.projetoControleClientes.repository.ClienteRepository;

@Service
public class ClienteService {

	private final ClienteRepository repository;

	public ClienteService(ClienteRepository repository) {
		this.repository = repository;
	}

	public Cliente salvar(Cliente cliente) {
		return repository.save(cliente);
	}

	public List<Cliente> listarTodos() {
		return repository.findAll();
	}

	public Optional<Cliente> buscarPorId(Long id) {
		return repository.findById(id);
	}

	public Cliente atualizar(Long id, Cliente clienteAtualizado) {
		return repository.findById(id).map(cliente -> {
			cliente.setNome(clienteAtualizado.getNome());
			cliente.setEmail(clienteAtualizado.getEmail());
			cliente.setTelefone(clienteAtualizado.getTelefone());
			cliente.setCidade(clienteAtualizado.getCidade());
			return repository.save(cliente);
		}).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
	}

	public void deletar(Long id) {
		if (!repository.existsById(id)) {
			throw new RuntimeException("Cliente não encontrado");
		}
		repository.deleteById(id);
	}
}
