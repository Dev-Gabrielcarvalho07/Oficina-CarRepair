package br.edu.senai.fatesg.ads3.car_repair.business.veiculos;

import br.edu.senai.fatesg.ads3.car_repair.core.exceptions.BusinessException;
import br.edu.senai.fatesg.ads3.car_repair.core.services.GenericService;
import java.util.Date;
import java.util.UUID;
import org.springframework.http.HttpStatus;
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

    @Override
    protected void beforeUpdate(VeiculoModel entity) {
        VeiculoModel existing = findByIdActive(entity.getId());
        entity.setAtivo(existing.isAtivo());
        entity.setDataHoraCriacao(existing.getDataHoraCriacao());
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        VeiculoModel entity = repository.findById(id).orElseThrow(() ->
            new BusinessException("O registro com o ID informado não foi encontrado.", HttpStatus.NOT_FOUND));
        entity.setAtivo(false);
        repository.save(entity);
    }
}
