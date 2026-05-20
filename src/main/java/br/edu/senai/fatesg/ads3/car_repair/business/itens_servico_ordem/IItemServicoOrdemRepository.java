package br.edu.senai.fatesg.ads3.car_repair.business.itens_servico_ordem;

import br.edu.senai.fatesg.ads3.car_repair.core.repositories.IGenericRepository;
import java.util.List;
import java.util.UUID;

public interface IItemServicoOrdemRepository extends IGenericRepository<ItemServicoOrdemModel> {

    List<ItemServicoOrdemModel> findAllByOrdemServicoIdAndAtivoTrue(UUID ordemServicoId);
}
