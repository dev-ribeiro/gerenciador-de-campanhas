package br.devribeiro.gerenciador.campanhas.domain.entities;

import java.time.Instant;

import br.devribeiro.gerenciador.campanhas.domain.dto.EventDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(schema = "aplicacao", name = "eventos")
public class Event {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;
	
	@ManyToOne
	@JoinColumn(name = "empresa_id")
	private Business business;

	@Column(name = "categoria", nullable = false)
	private String category;

	@Column(name = "acao", nullable = false)
	private String action;

	@Column(name = "descricao", nullable = false)
	private String description;

	@Column(name = "data_criacao", nullable = false, updatable = false)
	private Instant createdAt;

	public Event(EventDTO dto) {
		this.category = dto.category();
		this.action = dto.action();
		this.description = dto.description();
	}

	@PrePersist
	private void prePersist() {
		this.createdAt = Instant.now();
	}
}
