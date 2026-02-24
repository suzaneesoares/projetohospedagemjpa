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

import com.projetoHospedagem.entity.Aposento;
import com.projetoHospedagem.service.AposentoService;

@RestController
@RequestMapping("/aposentos")
public class AposentoController {

	@Autowired
	private AposentoService service;

	@PostMapping
	public ResponseEntity<Aposento> salvar(@RequestBody Aposento aposento) {
		return ResponseEntity.ok(service.salvar(aposento));
	}

	@GetMapping
	public ResponseEntity<List<Aposento>> listar() {
		return ResponseEntity.ok(service.listarTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Aposento> buscar(@PathVariable Long id) {
		Optional<Aposento> aposento = service.buscarPorId(id);

		return aposento.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/{id}")
	public ResponseEntity<Aposento> atualizar(@PathVariable Long id, @RequestBody Aposento aposento) {
		Aposento atualizado = service.atualizar(id, aposento);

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