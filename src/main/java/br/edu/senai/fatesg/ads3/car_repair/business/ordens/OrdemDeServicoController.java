package br.edu.senai.fatesg.ads3.car_repair.business.ordens;

import br.edu.senai.fatesg.ads3.car_repair.core.controllers.GenericController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ordens-servico")
public class OrdemDeServicoController
        extends GenericController<OrdemDeServicoModel, OrdemDeServicoDTO, IOrdemDeServicoService, IOrdemDeServicoMapper> {
}
