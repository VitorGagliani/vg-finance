package br.com.vg_finance.contasReceber;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/contasReceber")
@RequiredArgsConstructor
public class ContasReceberController {
	
	private final ContasReceberService service;
	
	@PostMapping("/criar")
	public ResponseEntity<ContasReceberResponseDto> criar(@RequestBody @Valid ContasReceberRequestDto dto){
		return ResponseEntity.ok(service.criar(dto));
	}

}
