package br.edu.senai.fatesg.ads3.car_repair.business.mecanicos;

import br.edu.senai.fatesg.ads3.car_repair.core.dtos.BaseDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MecanicoDTO extends BaseDTO {
    private String nome;
    private String especialidade;
    private String telefone;
}
