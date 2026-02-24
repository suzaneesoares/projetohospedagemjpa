package com.projetoHospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetoHospedagem.entity.Funcionario;
import com.projetoHospedagem.repository.FuncionarioRepository;

@Service
public class FuncionarioService {

	@Autowired
	private FuncionarioRepository repository;

	public Funcionario salvar(Funcionario funcionario) {
		return repository.save(funcionario);
	}

	public List<Funcionario> listarTodos() {
		return repository.findAll();
	}

	public Optional<Funcionario> buscarPorId(Long id) {
		return repository.findById(id);
	}

	public Funcionario atualizar(Long id, Funcionario novoFuncionario) {
		Optional<Funcionario> funcionario = repository.findById(id);

		if (funcionario.isPresent()) {
			novoFuncionario.setId(id);
			return repository.save(novoFuncionario);
		}
		return null;
	}

	public void deletar(Long id) {
		repository.deleteById(id);
	}
}