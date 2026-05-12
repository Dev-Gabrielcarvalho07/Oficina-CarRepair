package br.edu.senai.fatesg.ads3.car_repair.business.veiculos;

import br.edu.senai.fatesg.ads3.car_repair.business.clientes.ClienteModel;
import br.edu.senai.fatesg.ads3.car_repair.core.domains.BaseModel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "veiculos")
@Data
public class VeiculoModel extends BaseModel {

    @Column(name = "placa", length = 7)
    private String placa;

    @Column(name = "marca", length = 50)
    private String marca;

    @Column(name = "modelo", length = 80)
    private String modelo;

    @Column(name = "ano")
    private Integer ano;

    @Column(name = "quilometragem")
    private Integer quilometragem;

    // Muitos veículos pertencem a um cliente
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private ClienteModel cliente;
}
