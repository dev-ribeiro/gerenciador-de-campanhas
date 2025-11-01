package br.devribeiro.gerenciador.campanhas.services;

import org.springframework.stereotype.Service;

import br.devribeiro.gerenciador.campanhas.domain.dto.EventDTO;
import br.devribeiro.gerenciador.campanhas.kafka.producers.EventProducer;

@Service
public class EventService {

	private final EventProducer eventProducer;
	
	public EventService(EventProducer eventProducer) {
		this.eventProducer = eventProducer;
	}
	
	public void send(EventDTO event) {
		eventProducer.send(event);
	}
}
