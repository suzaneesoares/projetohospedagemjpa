package com.projetoHospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetoHospedagem.entity.Hospede;
import com.projetoHospedagem.repository.HospedeRepository;

@Service
public class HospedeService {

	@Autowired
	private HospedeRepository repository;

	public Hospede salvar(Hospede hospede) {
		return repository.save(hospede);
	}

	public List<Hospede> listarTodos() {
		return repository.findAll();
	}

	public Optional<Hospede> buscarPorId(Long id) {
		return repository.findById(id);
	}

	public Hospede atualizar(Long id, Hospede novoHospede) {
		Optional<Hospede> hospede = repository.findById(id);

		if (hospede.isPresent()) {
			novoHospede.setId(id);
			return repository.save(novoHospede);
		}
		return null;
	}

	public void deletar(Long id) {
		repository.deleteById(id);
	}
}