package br.edu.senai.fatesg.ads3.car_repair.business.usuarios;

import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper implements IUsuarioMapper {

    @Override
    public UsuarioDTO toDto(UsuarioModel entity) {
        if (entity == null) return null;
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(entity.getId());
        dto.setActive(entity.isAtivo());
        dto.setNome(entity.getNome());
        dto.setLogin(entity.getLogin());
        dto.setEmail(entity.getEmail());
        dto.setPerfil(entity.getPerfil());
        // senhaHash não é copiado para o DTO por segurança
        return dto;
    }

    @Override
    public UsuarioModel toEntity(UsuarioDTO dto) {
        if (dto == null) return null;
        UsuarioModel model = new UsuarioModel();
        model.setId(dto.getId());
        model.setAtivo(dto.isActive());
        model.setNome(dto.getNome());
        model.setLogin(dto.getLogin());
        model.setEmail(dto.getEmail());
        model.setPerfil(dto.getPerfil());
        return model;
    }
}
