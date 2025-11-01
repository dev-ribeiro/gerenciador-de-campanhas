package br.devribeiro.gerenciador.campanhas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.devribeiro.gerenciador.campanhas.domain.entities.Business;

@Repository
public interface BusinessRepository extends JpaRepository<Business, String> {

}
