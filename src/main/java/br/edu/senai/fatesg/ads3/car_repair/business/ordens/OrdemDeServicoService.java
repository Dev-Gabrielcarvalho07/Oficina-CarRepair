package br.edu.senai.fatesg.ads3.car_repair.business.ordens;

import br.edu.senai.fatesg.ads3.car_repair.core.services.GenericService;
import java.util.Date;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrdemDeServicoService
        extends GenericService<OrdemDeServicoModel, IOrdemDeServicoRepository, IOrdemDeServicoValidation>
        implements IOrdemDeServicoService {

    @Override
    protected void beforeInsert(OrdemDeServicoModel entity) {
        entity.setDataHoraCriacao(new Date());
        entity.setAtivo(true);
        if (entity.getStatus() == null) {
            entity.setStatus(StatusOrdem.aberta);
        }
        if (entity.getDataAbertura() == null) {
            entity.setDataAbertura(new Date());
        }
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        OrdemDeServicoModel entity = findByIdActive(id);
        entity.setAtivo(false);
        repository.save(entity);
    }
}
