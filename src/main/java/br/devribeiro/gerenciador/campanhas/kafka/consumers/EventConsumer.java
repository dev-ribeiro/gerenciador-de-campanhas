package br.devribeiro.gerenciador.campanhas.kafka.consumers;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import br.devribeiro.gerenciador.campanhas.domain.dto.EventDTO;
import br.devribeiro.gerenciador.campanhas.domain.entities.Business;
import br.devribeiro.gerenciador.campanhas.domain.entities.Event;
import br.devribeiro.gerenciador.campanhas.repository.BusinessRepository;
import br.devribeiro.gerenciador.campanhas.repository.EventRepository;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class EventConsumer {

	private final EventRepository eventRepository;

	private final BusinessRepository businessRepository;

	public EventConsumer(EventRepository eventRepository, BusinessRepository businessRepository) {
		this.eventRepository = eventRepository;
		this.businessRepository = businessRepository;
	}

	@KafkaListener(topics = "eventos", groupId = "campanhas-service")
	public void processarEventoCampanha(EventDTO eventDTO) {
		try {
			log.info("Evento recebido: {}", eventDTO);

			Business business = businessRepository.findById(eventDTO.businessId())
					.orElseThrow(() -> new IllegalArgumentException("Empresa não encontrada: " + eventDTO.businessId()));

			Event event = new Event(eventDTO);
			event.setBusiness(business);

			event = eventRepository.save(event);

			log.info("Evento processado: {}", event);
		} catch (Exception e) {
			log.error("Erro ao processar evento da campanha", e);
		}
	}
}