package br.edu.senai.fatesg.ads3.car_repair.business.itens_peca_aplicada;

import br.edu.senai.fatesg.ads3.car_repair.core.services.GenericService;
import java.util.Date;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ItemPecaAplicadaService
        extends GenericService<ItemPecaAplicadaModel, IItemPecaAplicadaRepository, IItemPecaAplicadaValidation>
        implements IItemPecaAplicadaService {

    @Override
    protected void beforeInsert(ItemPecaAplicadaModel entity) {
        entity.setDataHoraCriacao(new Date());
        entity.setAtivo(true);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        ItemPecaAplicadaModel entity = findByIdActive(id);
        entity.setAtivo(false);
        repository.save(entity);
    }
}
