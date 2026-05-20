package br.edu.senai.fatesg.ads3.car_repair.business.itens_servico_ordem;

import br.edu.senai.fatesg.ads3.car_repair.core.services.GenericService;
import java.util.Date;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ItemServicoOrdemService
        extends GenericService<ItemServicoOrdemModel, IItemServicoOrdemRepository, IItemServicoOrdemValidation>
        implements IItemServicoOrdemService {

    @Override
    protected void beforeInsert(ItemServicoOrdemModel entity) {
        entity.setDataHoraCriacao(new Date());
        entity.setAtivo(true);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        ItemServicoOrdemModel entity = findByIdActive(id);
        entity.setAtivo(false);
        repository.save(entity);
    }
}
