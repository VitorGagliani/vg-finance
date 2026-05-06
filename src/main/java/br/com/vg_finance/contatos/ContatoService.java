package br.com.vg_finance.contatos;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class ContatoService {
	
	
	private final ContatoRepository repository;
	
	public ContatoResponse criarContato(ContatoRequestDTO dto) {
        Contato contato = Contato.builder()
                .contdesc(dto.contdesc())
                .contbair(dto.contbair())
                .contcpf(dto.contcpf())
                .contemail(dto.contemail())
                .contende(dto.contende())
                .contnume(dto.contnume())
                .build();
        
        repository.save(contato);
        
        return new ContatoResponse(
                contato.getContdesc(),
                contato.getContemail(),
                contato.getContcpf(),
                contato.getContbair(),
                contato.getContende(),
                contato.getContnume()
                
        );
				
	}
	
	public List<ContatoResponse> listarContatos() {

	    return repository.findAll()
	            .stream()
	            .map(contato -> new ContatoResponse(
	                    
	            		 contato.getContdesc(),
	                     contato.getContemail(),
	                     contato.getContcpf(),
	                     contato.getContbair(),
	                     contato.getContende(),
	                     contato.getContnume()
	            ))
	            .toList();
	}
	

}
