package br.com.vg_finance.contasReceber;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.vg_finance.contasPagar.ContasPagarRepository;
import br.com.vg_finance.contatos.Contato;
import br.com.vg_finance.contatos.ContatoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ContasReceberService {
	
	private final ContasReceberRepository repository;
	private final ContatoRepository contato;
	
public ContasReceberResponseDto criar(ContasReceberRequestDto dto) {
		
		Contato cont = contato.findById(dto.ctrbcont()).orElseThrow(()-> new RuntimeException("Contato não encontrado"));
		
		ContasReceber ctrb = ContasReceber.builder()
				.ctrbdesc(dto.ctrbdesc())
				.ctrbreco(dto.ctrbreco())
				.ctrbvalo(dto.ctrbvalo())
				.ctrbdata(dto.ctrbdata())
				.ctrbinat("N")
				.contato(cont)
				.build();
		
		repository.save(ctrb);
		
		return new ContasReceberResponseDto(
				ctrb.getCtrbdesc(),
				ctrb.getId(),
				ctrb.getCtrbvalo(),
				ctrb.getCtrbdata(),
				ctrb.getCtrbreco(),
				ctrb.getCtrbinat(),
				ctrb.getContato().getId(),
				ctrb.getContato().getContdesc()
				);
	}

	public List<ContasReceberResponseDto> listar(){
		return repository.findAll().stream().map(ctrb -> new ContasReceberResponseDto(
				ctrb.getCtrbdesc(),
				ctrb.getId(),
				ctrb.getCtrbvalo(),
				ctrb.getCtrbdata(),
				ctrb.getCtrbreco(),
				ctrb.getCtrbinat(),
				ctrb.getContato().getId(),
				ctrb.getContato().getContdesc()
				)).toList();
	}

}
