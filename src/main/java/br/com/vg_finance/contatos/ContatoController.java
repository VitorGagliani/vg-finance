package br.com.vg_finance.contatos;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/contatos")
@RequiredArgsConstructor
public class ContatoController {
	
	private final ContatoService service;
	
	@PostMapping("/cadastro")
	public ResponseEntity<ContatoResponse> cadastro(@RequestBody @Valid ContatoRequestDTO dto){
		return ResponseEntity.ok(service.criarContato(dto));
	}
	
	@GetMapping("/listar")
	public ResponseEntity <List<ContatoResponse>> listarTodos(){
		return ResponseEntity.ok(service.listarContatos());
	}

}
