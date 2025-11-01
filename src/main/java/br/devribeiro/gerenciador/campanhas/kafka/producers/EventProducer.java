package br.devribeiro.gerenciador.campanhas.kafka.producers;

import java.util.UUID;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import br.devribeiro.gerenciador.campanhas.domain.dto.EventDTO;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EventProducer {

	private static final String TOPIC_EVENTOS = "eventos";

	private final KafkaTemplate<String, Object> kafkaTemplate;

	public EventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	public void send(EventDTO event) {
		try {
			String correlationId = UUID.randomUUID().toString();
			kafkaTemplate.send(TOPIC_EVENTOS, correlationId, event);
			log.info("Evento enviado com sucesso");
		} catch (Exception e) {
			log.error("Erro ao enviar evento para Kafka", e);
			throw new RuntimeException("Falha ao enviar evento", e);
		}
	}
}