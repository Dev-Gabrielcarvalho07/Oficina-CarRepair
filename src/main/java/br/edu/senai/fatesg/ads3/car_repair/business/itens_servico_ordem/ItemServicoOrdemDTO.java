package br.edu.senai.fatesg.ads3.car_repair.business.itens_servico_ordem;

import br.edu.senai.fatesg.ads3.car_repair.core.dtos.BaseDTO;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ItemServicoOrdemDTO extends BaseDTO {
    private UUID ordemServicoId;
    private String descricao;
    private BigDecimal valor;
    private BigDecimal tempoExecucaoHoras;
}
