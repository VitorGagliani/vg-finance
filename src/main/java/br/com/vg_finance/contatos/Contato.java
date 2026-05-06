package br.com.vg_finance.contatos;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table (name = "arqcont")
public class Contato {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String contdesc;
	
	@Column(nullable = false)
	private String contemail;
	
	@Column(nullable = false)
	private String contende;
	
	@Column(nullable = false)
	private String contnume;
	
	@Column(nullable = false)
	private String contbair;
	
	@Column(nullable = false)
	private String contcpf;
	

}
