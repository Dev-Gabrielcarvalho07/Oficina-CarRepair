package br.edu.senai.fatesg.ads3.car_repair.business.clientes;

import org.springframework.stereotype.Component;

@Component
public class ClienteMapper implements IClienteMapper {

    @Override
    public ClienteDTO toDto(ClienteModel entity) {
        if (entity == null) return null;
        ClienteDTO dto = new ClienteDTO();
        dto.setId(entity.getId());
        dto.setActive(entity.isAtivo());
        dto.setNome(entity.getNome());
        dto.setCpf(entity.getCpf());
        dto.setTelefone(entity.getTelefone());
        dto.setEmail(entity.getEmail());
        dto.setEndereco(entity.getEndereco());
        dto.setBairro(entity.getBairro());
        dto.setCidade(entity.getCidade());
        dto.setEstado(entity.getEstado());
        dto.setCep(entity.getCEP());
        return dto;
    }

    @Override
    public ClienteModel toEntity(ClienteDTO dto) {
        if (dto == null) return null;
        ClienteModel model = new ClienteModel();
        model.setId(dto.getId());
        model.setAtivo(dto.isActive());
        model.setNome(dto.getNome());
        model.setCpf(dto.getCpf());
        model.setTelefone(dto.getTelefone());
        model.setEmail(dto.getEmail());
        model.setEndereco(dto.getEndereco());
        model.setBairro(dto.getBairro());
        model.setCidade(dto.getCidade());
        model.setEstado(dto.getEstado());
        model.setCEP(dto.getCep());
        return model;
    }
}
