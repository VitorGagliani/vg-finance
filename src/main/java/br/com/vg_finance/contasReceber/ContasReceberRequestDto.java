package br.com.vg_finance.contasReceber;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ContasReceberRequestDto(
		
		@NotBlank
		String ctrbdesc,
		
		@NotNull
		BigDecimal ctrbvalo,
		
		@NotNull
		LocalDate ctrbdata,
		
		@NotBlank
		String ctrbreco,
		
		@NotNull
		Long ctrbcont
		
		) {

}
