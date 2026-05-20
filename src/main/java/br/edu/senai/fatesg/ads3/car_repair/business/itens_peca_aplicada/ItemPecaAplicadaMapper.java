package br.edu.senai.fatesg.ads3.car_repair.business.itens_peca_aplicada;

import br.edu.senai.fatesg.ads3.car_repair.business.ordens.OrdemDeServicoModel;
import org.springframework.stereotype.Component;

@Component
public class ItemPecaAplicadaMapper implements IItemPecaAplicadaMapper {

    @Override
    public ItemPecaAplicadaDTO toDto(ItemPecaAplicadaModel entity) {
        if (entity == null) return null;
        ItemPecaAplicadaDTO dto = new ItemPecaAplicadaDTO();
        dto.setId(entity.getId());
        dto.setActive(entity.isAtivo());
        dto.setOrdemServicoId(entity.getOrdemServico() != null ? entity.getOrdemServico().getId() : null);
        dto.setDescricao(entity.getDescricao());
        dto.setQuantidade(entity.getQuantidade());
        dto.setValorUnitario(entity.getValorUnitario());
        return dto;
    }

    @Override
    public ItemPecaAplicadaModel toEntity(ItemPecaAplicadaDTO dto) {
        if (dto == null) return null;
        ItemPecaAplicadaModel model = new ItemPecaAplicadaModel();
        model.setId(dto.getId());
        model.setAtivo(dto.isActive());
        if (dto.getOrdemServicoId() != null) {
            OrdemDeServicoModel ordem = new OrdemDeServicoModel();
            ordem.setId(dto.getOrdemServicoId());
            model.setOrdemServico(ordem);
        }
        model.setDescricao(dto.getDescricao());
        model.setQuantidade(dto.getQuantidade());
        model.setValorUnitario(dto.getValorUnitario());
        return model;
    }
}
