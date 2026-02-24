package com.projetoHospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetoHospedagem.entity.Aposento;
import com.projetoHospedagem.repository.AposentoRepository;

@Service
public class AposentoService {

	@Autowired
	private AposentoRepository repository;

	public Aposento salvar(Aposento aposento) {
		return repository.save(aposento);
	}

	public List<Aposento> listarTodos() {
		return repository.findAll();
	}

	public Optional<Aposento> buscarPorId(Long id) {
		return repository.findById(id);
	}

	public Aposento atualizar(Long id, Aposento novoAposento) {
		Optional<Aposento> aposento = repository.findById(id);

		if (aposento.isPresent()) {
			novoAposento.setId(id);
			return repository.save(novoAposento);
		}
		return null;
	}

	public void deletar(Long id) {
		repository.deleteById(id);
	}
}