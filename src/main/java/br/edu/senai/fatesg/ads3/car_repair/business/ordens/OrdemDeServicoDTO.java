package br.edu.senai.fatesg.ads3.car_repair.business.ordens;

import br.edu.senai.fatesg.ads3.car_repair.business.itens_peca_aplicada.ItemPecaAplicadaDTO;
import br.edu.senai.fatesg.ads3.car_repair.business.itens_servico_ordem.ItemServicoOrdemDTO;
import br.edu.senai.fatesg.ads3.car_repair.core.dtos.BaseDTO;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrdemDeServicoDTO extends BaseDTO {
    private String numero;
    private UUID clienteId;
    private UUID veiculoId;
    private UUID usuarioResponsavelId;
    private UUID mecanicoResponsavelId;
    private Date dataAbertura;
    private Date dataPrevisaoEntrega;
    private Date dataFinalizacao;
    private StatusOrdem status;
    private String descricaoProblema;
    private String observacoes;
    private List<ItemServicoOrdemDTO> servicosExecutados = new ArrayList<>();
    private List<ItemPecaAplicadaDTO> pecasAplicadas = new ArrayList<>();
}
