package br.com.vg_finance.contatos;

import org.hibernate.validator.constraints.br.CPF;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ContatoRequestDTO (

	@NotBlank
	 String contdesc,
	
	@Email
	 String contemail,
	
	@NotBlank
	 String contende,

	@NotBlank
	 String contnume,
	
	@NotBlank
	 String contbair,
	
	@CPF
	 String contcpf
	
)
{}
