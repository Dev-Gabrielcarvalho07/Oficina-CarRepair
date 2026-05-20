package br.edu.senai.fatesg.ads3.car_repair.business.ordens;

import br.edu.senai.fatesg.ads3.car_repair.business.clientes.ClienteModel;
import br.edu.senai.fatesg.ads3.car_repair.business.itens_peca_aplicada.ItemPecaAplicadaModel;
import br.edu.senai.fatesg.ads3.car_repair.business.itens_servico_ordem.ItemServicoOrdemModel;
import br.edu.senai.fatesg.ads3.car_repair.business.mecanicos.MecanicoModel;
import br.edu.senai.fatesg.ads3.car_repair.business.usuarios.UsuarioModel;
import br.edu.senai.fatesg.ads3.car_repair.business.veiculos.VeiculoModel;
import br.edu.senai.fatesg.ads3.car_repair.core.domains.BaseModel;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import lombok.Data;

@Entity
@Table(name = "ordens_servico")
@Data
public class OrdemDeServicoModel extends BaseModel {

    @Column(name = "numero", length = 20)
    private String numero;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private ClienteModel cliente;

    @ManyToOne
    @JoinColumn(name = "veiculo_id")
    private VeiculoModel veiculo;

    @ManyToOne
    @JoinColumn(name = "usuario_responsavel_id")
    private UsuarioModel usuarioResponsavel;

    @ManyToOne
    @JoinColumn(name = "mecanico_responsavel_id")
    private MecanicoModel mecanicoResponsavel;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "data_abertura")
    private Date dataAbertura;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "data_previsao_entrega")
    private Date dataPrevisaoEntrega;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "data_finalizacao")
    private Date dataFinalizacao;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20)
    private StatusOrdem status;

    @Column(name = "descricao_problema")
    private String descricaoProblema;

    @Column(name = "observacoes")
    private String observacoes;

    @OneToMany(mappedBy = "ordemServico", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<ItemServicoOrdemModel> servicosExecutados = new ArrayList<>();

    @OneToMany(mappedBy = "ordemServico", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<ItemPecaAplicadaModel> pecasAplicadas = new ArrayList<>();
}
