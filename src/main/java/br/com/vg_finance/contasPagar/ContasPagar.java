package br.com.vg_finance.contasPagar;


import java.math.BigDecimal;
import java.time.LocalDate;

import br.com.vg_finance.contatos.Contato;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Entity
@EqualsAndHashCode
@Builder
@NoArgsConstructor
@Table (name = "arqctpg")
public class ContasPagar {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String ctpgdesc;

	@Column(nullable = false)
	private BigDecimal ctpgvalo;
	
	@Column(nullable = false)
	private LocalDate ctpgdata;
	
	//se sim -> recorrente, até desativar
	@Column(nullable = false)
	private String ctpgreco;
	
	//se sim -> inativo
	@Column(nullable = false)
	private String ctpginat;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ctpgcont", nullable = false)
	private Contato contato;
	
}
