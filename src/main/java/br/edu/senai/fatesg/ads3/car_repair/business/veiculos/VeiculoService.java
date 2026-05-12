package br.edu.senai.fatesg.ads3.car_repair.business.veiculos;

import br.edu.senai.fatesg.ads3.car_repair.core.services.GenericService;
import java.util.Date;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VeiculoService extends GenericService<VeiculoModel, IVeiculoRepository, IVeiculoValidation>
        implements IVeiculoService {

    @Override
    protected void beforeInsert(VeiculoModel entity) {
        entity.setDataHoraCriacao(new Date());
        entity.setAtivo(true);
    }

    // Correção do bug do GenericService: o delete original seta ativo=true por engano
    @Override
    @Transactional
    public void delete(UUID id) {
        VeiculoModel entity = findByIdActive(id);
        entity.setAtivo(false);
        repository.save(entity);
    }
}
