package br.com.vg_finance.contasPagar;

import java.math.BigDecimal;
import java.time.LocalDate;


public record ContasPagarResponseDto 
(

		String ctpgdesc,
		Long id,
		BigDecimal ctpgvalo,
		LocalDate ctpgdata,
		String ctpgreco,
		String ctpginat,
		Long ctpgcontid,
		String ctpgcontdesc
		
		
)
{}
