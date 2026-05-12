package br.edu.senai.fatesg.ads3.car_repair.business.usuarios;

import br.edu.senai.fatesg.ads3.car_repair.core.services.GenericService;
import java.util.Date;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService
        extends GenericService<UsuarioModel, IUsuarioRepository, IUsuarioValidation>
        implements IUsuarioService {

    @Override
    protected void beforeInsert(UsuarioModel entity) {
        entity.setDataHoraCriacao(new Date());
        entity.setAtivo(true);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        UsuarioModel entity = findByIdActive(id);
        entity.setAtivo(false);
        repository.save(entity);
    }
}
