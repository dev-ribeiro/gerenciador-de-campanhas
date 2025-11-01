package br.devribeiro.gerenciador.campanhas.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.devribeiro.gerenciador.campanhas.domain.dto.BusinessDTO;
import br.devribeiro.gerenciador.campanhas.services.BusinessService;

@RestController
@RequestMapping("/v1/empresas")
public class BusinessController {

	private final BusinessService businessService;

	public BusinessController(BusinessService businessService) {
		this.businessService = businessService;
	}

	@PostMapping
	public ResponseEntity<Void> create(@RequestBody BusinessDTO businessDTO) {
		businessService.create(businessDTO);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
}
