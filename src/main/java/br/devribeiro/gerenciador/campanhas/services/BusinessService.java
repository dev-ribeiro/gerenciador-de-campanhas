package br.devribeiro.gerenciador.campanhas.services;

import org.springframework.stereotype.Service;

import br.devribeiro.gerenciador.campanhas.domain.dto.BusinessDTO;
import br.devribeiro.gerenciador.campanhas.domain.entities.Business;
import br.devribeiro.gerenciador.campanhas.repository.BusinessRepository;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BusinessService {

	private final BusinessRepository businessRepository;

	public BusinessService(BusinessRepository businessRepository) {
		this.businessRepository = businessRepository;
	}

	public Business create(BusinessDTO businessDTO) {
		Business business = new Business(businessDTO);
		business = businessRepository.save(business);
		log.info("Business created: {}", business);
		return business;
	}
}
