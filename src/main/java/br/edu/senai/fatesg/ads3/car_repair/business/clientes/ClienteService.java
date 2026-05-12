package br.edu.senai.fatesg.ads3.car_repair.business.clientes;

import br.edu.senai.fatesg.ads3.car_repair.core.services.GenericService;
import java.util.Date;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService extends GenericService<ClienteModel, IClienteRepository, IClienteValidation>
        implements IClienteService {

    @Override
    protected void beforeInsert(ClienteModel entity) {
        entity.setDataHoraCriacao(new Date());
        entity.setAtivo(true);
    }

    // Correção do bug do GenericService: o delete original seta ativo=true por engano
    @Override
    @Transactional
    public void delete(UUID id) {
        ClienteModel entity = findByIdActive(id);
        entity.setAtivo(false);
        repository.save(entity);
    }
}
