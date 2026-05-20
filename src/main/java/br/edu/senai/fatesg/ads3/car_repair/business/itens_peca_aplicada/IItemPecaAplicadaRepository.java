package br.edu.senai.fatesg.ads3.car_repair.business.itens_peca_aplicada;

import br.edu.senai.fatesg.ads3.car_repair.core.repositories.IGenericRepository;
import java.util.List;
import java.util.UUID;

public interface IItemPecaAplicadaRepository extends IGenericRepository<ItemPecaAplicadaModel> {

    List<ItemPecaAplicadaModel> findAllByOrdemServicoIdAndAtivoTrue(UUID ordemServicoId);
}
