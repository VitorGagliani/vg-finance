package br.com.vg_finance.contatos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ContatoRepository extends JpaRepository<Contato, Long> {

	
	/**
	 * Busca pela descricao
	 * @param contdesc
	 * @return
	 */

	Optional<Contato> findByContdesc(String contdesc);
	
}
