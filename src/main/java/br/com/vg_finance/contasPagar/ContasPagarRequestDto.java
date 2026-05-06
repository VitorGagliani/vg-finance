package br.com.vg_finance.contasPagar;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ContasPagarRequestDto (
		
		@NotBlank
		String ctpgdesc,
		
		@NotNull
		BigDecimal ctpgvalo,
		
		@NotNull
		LocalDate ctpgdata,
		
		@NotBlank
		String ctpgreco,
		
		@NotNull
		Long ctpgcont
)

{}
