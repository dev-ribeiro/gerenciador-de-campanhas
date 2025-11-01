package br.devribeiro.gerenciador.campanhas.domain.entities;

import java.time.Instant;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import br.devribeiro.gerenciador.campanhas.domain.dto.BusinessDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(schema = "gestao", name = "empresas")
public class Business {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;

	@Column(name = "cpf_cnpj", nullable = false, length = 14, unique = true)
	private String legalId;

	@Column(name = "email", nullable = false, length = 1000, unique = true)
	private String email;

	@Column(name = "senha", nullable = false, length = 200)
	private String password;
	
	@Column(name = "ativo", nullable = false)
	private Boolean active;

	@Column(name = "data_criacao", nullable = false)
	private Instant createdAt;

	@Column(name = "data_atualizacao", nullable = false)
	private Instant updatedAt;

	public Business(BusinessDTO businessDTO) {
		this.legalId = businessDTO.legalId();
		this.email = businessDTO.email();
		this.password = businessDTO.password();
	}

	@PrePersist
	private void prePersist() {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		this.password = encoder.encode(this.password);
		
		this.legalId = this.legalId.replaceAll("\\D", "");
		
		this.active = true;
		
		this.createdAt = Instant.now();
		this.updatedAt = Instant.now();
	}

	@PreUpdate
	private void preUpdate() {
		this.updatedAt = Instant.now();
	}
}
