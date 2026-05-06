package br.com.vg_finance.contasPagar;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/contasPagar")
@RequiredArgsConstructor
public class ContasPagarController {

	private final ContasPagarService service;
	
	@PostMapping("/criar")
	public ResponseEntity<ContasPagarResponseDto> criar(@RequestBody @Valid ContasPagarRequestDto dto){
		return ResponseEntity.ok(service.criar(dto));
	}
	
}
