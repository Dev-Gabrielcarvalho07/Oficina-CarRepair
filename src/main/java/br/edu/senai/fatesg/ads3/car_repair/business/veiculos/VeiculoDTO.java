package br.edu.senai.fatesg.ads3.car_repair.business.veiculos;

import br.edu.senai.fatesg.ads3.car_repair.core.dtos.BaseDTO;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VeiculoDTO extends BaseDTO {
    private String placa;
    private String marca;
    private String modelo;
    private Integer ano;
    private Integer quilometragem;
    // Apenas o ID do cliente é exposto no DTO (não o objeto inteiro)
    private UUID clienteId;
}
