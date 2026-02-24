package com.projetoHospedagem.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoHospedagem.entity.Hospede;
import com.projetoHospedagem.service.HospedeService;

@RestController
@RequestMapping("/hospedes")
public class HospedeController {

	@Autowired
	private HospedeService service;

	@PostMapping
	public ResponseEntity<Hospede> salvar(@RequestBody Hospede hospede) {
		return ResponseEntity.ok(service.salvar(hospede));
	}

	@GetMapping
	public ResponseEntity<List<Hospede>> listar() {
		return ResponseEntity.ok(service.listarTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Hospede> buscar(@PathVariable Long id) {
		Optional<Hospede> hospede = service.buscarPorId(id);

		return hospede.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/{id}")
	public ResponseEntity<Hospede> atualizar(@PathVariable Long id, @RequestBody Hospede hospede) {
		Hospede atualizado = service.atualizar(id, hospede);

		if (atualizado != null)
			return ResponseEntity.ok(atualizado);

		return ResponseEntity.notFound().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		service.deletar(id);
		return ResponseEntity.noContent().build();
	}
}