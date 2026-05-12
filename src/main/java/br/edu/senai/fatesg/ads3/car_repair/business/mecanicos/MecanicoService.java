package br.edu.senai.fatesg.ads3.car_repair.business.mecanicos;

import br.edu.senai.fatesg.ads3.car_repair.core.services.GenericService;
import java.util.Date;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MecanicoService
        extends GenericService<MecanicoModel, IMecanicoRepository, IMecanicoValidation>
        implements IMecanicoService {

    @Override
    protected void beforeInsert(MecanicoModel entity) {
        entity.setDataHoraCriacao(new Date());
        entity.setAtivo(true);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        MecanicoModel entity = findByIdActive(id);
        entity.setAtivo(false);
        repository.save(entity);
    }
}
