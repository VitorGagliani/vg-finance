package br.com.vg_finance.contasReceber;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ContasReceberResponseDto(
		
		String ctrbdesc,
		Long id,
		BigDecimal ctrbvalo,
		LocalDate ctrbdata,
		String ctrbreco,
		String ctrbinat,
		Long ctrbcontid,
		String ctrbcontdesc
		) {

}
