package br.com.vg_finance.contasPagar;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ContasPagarRepository extends JpaRepository<ContasPagar, Long>{

	List<ContasPagar> findByContatoId(Long id);
	
}
