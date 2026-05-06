package br.com.vg_finance.contasReceber;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


public interface ContasReceberRepository extends JpaRepository<ContasReceber, Long> {

	List<ContasReceber> findByContatoId(Long id);

	
}
