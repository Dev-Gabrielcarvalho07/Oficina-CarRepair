package br.edu.senai.fatesg.ads3.car_repair.business.itens_servico_ordem;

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
@Table(name = "ordem_servico_servicos")
@Data
public class ItemServicoOrdemModel extends BaseModel {

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "ordem_servico_id")
    private OrdemDeServicoModel ordemServico;

    @Column(name = "descricao", length = 255)
    private String descricao;

    @Column(name = "valor")
    private BigDecimal valor;

    @Column(name = "tempo_execucao_horas")
    private BigDecimal tempoExecucaoHoras;
}
