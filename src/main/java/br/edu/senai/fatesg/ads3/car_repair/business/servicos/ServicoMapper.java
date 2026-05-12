package br.edu.senai.fatesg.ads3.car_repair.business.servicos;

import org.springframework.stereotype.Component;

@Component
public class ServicoMapper implements IServicoMapper {

    @Override
    public ServicoDTO toDto(ServicoModel entity) {
        if (entity == null) return null;
        ServicoDTO dto = new ServicoDTO();
        dto.setId(entity.getId());
        dto.setActive(entity.isAtivo());
        dto.setNome(entity.getNome());
        dto.setDescricao(entity.getDescricao());
        dto.setValor(entity.getValor());
        return dto;
    }

    @Override
    public ServicoModel toEntity(ServicoDTO dto) {
        if (dto == null) return null;
        ServicoModel model = new ServicoModel();
        model.setId(dto.getId());
        model.setAtivo(dto.isActive());
        model.setNome(dto.getNome());
        model.setDescricao(dto.getDescricao());
        model.setValor(dto.getValor());
        return model;
    }
}
