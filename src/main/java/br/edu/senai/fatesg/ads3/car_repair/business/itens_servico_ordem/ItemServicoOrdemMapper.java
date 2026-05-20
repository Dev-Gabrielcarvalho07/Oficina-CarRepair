package br.edu.senai.fatesg.ads3.car_repair.business.itens_servico_ordem;

import br.edu.senai.fatesg.ads3.car_repair.business.ordens.OrdemDeServicoModel;
import org.springframework.stereotype.Component;

@Component
public class ItemServicoOrdemMapper implements IItemServicoOrdemMapper {

    @Override
    public ItemServicoOrdemDTO toDto(ItemServicoOrdemModel entity) {
        if (entity == null) return null;
        ItemServicoOrdemDTO dto = new ItemServicoOrdemDTO();
        dto.setId(entity.getId());
        dto.setActive(entity.isAtivo());
        dto.setOrdemServicoId(entity.getOrdemServico() != null ? entity.getOrdemServico().getId() : null);
        dto.setDescricao(entity.getDescricao());
        dto.setValor(entity.getValor());
        dto.setTempoExecucaoHoras(entity.getTempoExecucaoHoras());
        return dto;
    }

    @Override
    public ItemServicoOrdemModel toEntity(ItemServicoOrdemDTO dto) {
        if (dto == null) return null;
        ItemServicoOrdemModel model = new ItemServicoOrdemModel();
        model.setId(dto.getId());
        model.setAtivo(dto.isActive());
        if (dto.getOrdemServicoId() != null) {
            OrdemDeServicoModel ordem = new OrdemDeServicoModel();
            ordem.setId(dto.getOrdemServicoId());
            model.setOrdemServico(ordem);
        }
        model.setDescricao(dto.getDescricao());
        model.setValor(dto.getValor());
        model.setTempoExecucaoHoras(dto.getTempoExecucaoHoras());
        return model;
    }
}
