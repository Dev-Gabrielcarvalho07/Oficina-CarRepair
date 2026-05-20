package br.edu.senai.fatesg.ads3.car_repair.business.ordens;

import br.edu.senai.fatesg.ads3.car_repair.core.exceptions.BusinessException;
import br.edu.senai.fatesg.ads3.car_repair.core.services.GenericService;
import br.edu.senai.fatesg.ads3.car_repair.business.itens_servico_ordem.ItemServicoOrdemModel;
import br.edu.senai.fatesg.ads3.car_repair.business.itens_peca_aplicada.ItemPecaAplicadaModel;
import java.util.Date;
import java.util.UUID;
import org.springframework.http.HttpStatus;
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
        if (entity.getServicosExecutados() != null) {
            entity.getServicosExecutados().forEach(s -> {
                s.setOrdemServico(entity);
                s.setDataHoraCriacao(new Date());
                s.setAtivo(true);
            });
        }
        if (entity.getPecasAplicadas() != null) {
            entity.getPecasAplicadas().forEach(p -> {
                p.setOrdemServico(entity);
                p.setDataHoraCriacao(new Date());
                p.setAtivo(true);
            });
        }
    }

    @Override
    protected void beforeUpdate(OrdemDeServicoModel entity) {
        OrdemDeServicoModel existing = findByIdActive(entity.getId());
        entity.setAtivo(existing.isAtivo());
        entity.setDataHoraCriacao(existing.getDataHoraCriacao());
        if (entity.getStatus() == null) {
            entity.setStatus(existing.getStatus());
        }
        if (entity.getServicosExecutados() != null) {
            for (ItemServicoOrdemModel s : entity.getServicosExecutados()) {
                s.setOrdemServico(entity);
                s.setDataHoraCriacao(new Date());
                s.setAtivo(true);
            }
        }
        if (entity.getPecasAplicadas() != null) {
            for (ItemPecaAplicadaModel p : entity.getPecasAplicadas()) {
                p.setOrdemServico(entity);
                p.setDataHoraCriacao(new Date());
                p.setAtivo(true);
            }
        }
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        OrdemDeServicoModel entity = repository.findById(id).orElseThrow(() ->
            new BusinessException("O registro com o ID informado não foi encontrado.", HttpStatus.NOT_FOUND));
        entity.setAtivo(false);
        repository.save(entity);
    }
}
