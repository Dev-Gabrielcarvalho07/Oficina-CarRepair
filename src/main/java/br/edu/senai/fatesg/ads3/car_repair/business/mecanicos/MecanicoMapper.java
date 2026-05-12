package br.edu.senai.fatesg.ads3.car_repair.business.mecanicos;

import org.springframework.stereotype.Component;

@Component
public class MecanicoMapper implements IMecanicoMapper {

    @Override
    public MecanicoDTO toDto(MecanicoModel entity) {
        if (entity == null) return null;
        MecanicoDTO dto = new MecanicoDTO();
        dto.setId(entity.getId());
        dto.setActive(entity.isAtivo());
        dto.setNome(entity.getNome());
        dto.setEspecialidade(entity.getEspecialidade());
        dto.setTelefone(entity.getTelefone());
        return dto;
    }

    @Override
    public MecanicoModel toEntity(MecanicoDTO dto) {
        if (dto == null) return null;
        MecanicoModel model = new MecanicoModel();
        model.setId(dto.getId());
        model.setAtivo(dto.isActive());
        model.setNome(dto.getNome());
        model.setEspecialidade(dto.getEspecialidade());
        model.setTelefone(dto.getTelefone());
        return model;
    }
}
