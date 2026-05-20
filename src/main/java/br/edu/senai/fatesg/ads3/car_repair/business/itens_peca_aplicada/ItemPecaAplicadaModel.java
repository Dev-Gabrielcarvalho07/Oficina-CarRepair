package br.edu.senai.fatesg.ads3.car_repair.business.itens_peca_aplicada;

import br.edu.senai.fatesg.ads3.car_repair.business.ordens.OrdemDeServicoModel;
import br.edu.senai.fatesg.ads3.car_repair.core.domains.BaseModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.Data;

@Entity
@Table(name = "ordem_servico_pecas_aplicadas")
@Data
public class ItemPecaAplicadaModel extends BaseModel {

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "ordem_servico_id")
    private OrdemDeServicoModel ordemServico;

    @Column(name = "descricao", length = 255)
    private String descricao;

    @Column(name = "quantidade")
    private Integer quantidade;

    @Column(name = "valor_unitario")
    private BigDecimal valorUnitario;
}
