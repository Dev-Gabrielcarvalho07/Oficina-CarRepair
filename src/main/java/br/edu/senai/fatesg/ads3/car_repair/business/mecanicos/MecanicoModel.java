package br.edu.senai.fatesg.ads3.car_repair.business.mecanicos;

import br.edu.senai.fatesg.ads3.car_repair.core.domains.BaseModel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "mecanicos")
@Data
public class MecanicoModel extends BaseModel {

    @Column(name = "nome", length = 120)
    private String nome;

    @Column(name = "especialidade", length = 80)
    private String especialidade;

    @Column(name = "telefone", length = 11)
    private String telefone;
}
