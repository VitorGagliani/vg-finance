package br.com.vg_finance.contasPagar;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.vg_finance.contatos.Contato;
import br.com.vg_finance.contatos.ContatoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class ContasPagarService {

	private final ContasPagarRepository repository;
	private final ContatoRepository contato;
	
	public ContasPagarResponseDto criar(ContasPagarRequestDto dto) {
		
		Contato cont = contato.findById(dto.ctpgcont()).orElseThrow(()-> new RuntimeException("Contato não encontrado"));
		
		ContasPagar ctpg = ContasPagar.builder()
				.ctpgdesc(dto.ctpgdesc())
				.ctpgreco(dto.ctpgreco())
				.ctpgvalo(dto.ctpgvalo())
				.ctpgdata(dto.ctpgdata())
				.ctpginat("N")
				.contato(cont)
				.build();
		
		repository.save(ctpg);
		
		return new ContasPagarResponseDto(
				ctpg.getCtpgdesc(),
				ctpg.getId(),
				ctpg.getCtpgvalo(),
				ctpg.getCtpgdata(),
				ctpg.getCtpgreco(),
				ctpg.getCtpginat(),
				ctpg.getContato().getId(),
				ctpg.getContato().getContdesc()
				);
	}
	
	public List<ContasPagarResponseDto> listar(){
		return repository.findAll().stream().map(ctpg -> new ContasPagarResponseDto(
				ctpg.getCtpgdesc(),
				ctpg.getId(),
				ctpg.getCtpgvalo(),
				ctpg.getCtpgdata(),
				ctpg.getCtpgreco(),
				ctpg.getCtpginat(),
				ctpg.getContato().getId(),
				ctpg.getContato().getContdesc()
				)).toList();
	}
	
}
