package br.devribeiro.gerenciador.campanhas.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.devribeiro.gerenciador.campanhas.domain.dto.EventDTO;
import br.devribeiro.gerenciador.campanhas.services.EventService;

@RestController
@RequestMapping("/v1/eventos")
public class EventController {

	private final EventService eventService;

	public EventController(EventService eventService) {
		this.eventService = eventService;
	}

	@GetMapping
	public ResponseEntity<Void> sendEvent(@RequestParam String category, @RequestParam String action,
			@RequestParam String description, @RequestParam String businessId) {
		EventDTO event = new EventDTO(category, action, description, businessId);
		eventService.send(event);
		return ResponseEntity.ok().build();
	}
}
