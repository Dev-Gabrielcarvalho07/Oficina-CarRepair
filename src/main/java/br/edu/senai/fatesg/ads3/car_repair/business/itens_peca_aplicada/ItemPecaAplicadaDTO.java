package br.edu.senai.fatesg.ads3.car_repair.business.itens_peca_aplicada;

import br.edu.senai.fatesg.ads3.car_repair.core.dtos.BaseDTO;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ItemPecaAplicadaDTO extends BaseDTO {
    private UUID ordemServicoId;
    private String descricao;
    private Integer quantidade;
    private BigDecimal valorUnitario;
}
