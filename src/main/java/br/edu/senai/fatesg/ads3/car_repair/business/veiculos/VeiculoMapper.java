package br.edu.senai.fatesg.ads3.car_repair.business.veiculos;

import br.edu.senai.fatesg.ads3.car_repair.business.clientes.ClienteModel;
import org.springframework.stereotype.Component;

@Component
public class VeiculoMapper implements IVeiculoMapper {

    @Override
    public VeiculoDTO toDto(VeiculoModel entity) {
        if (entity == null) return null;
        VeiculoDTO dto = new VeiculoDTO();
        dto.setId(entity.getId());
        dto.setActive(entity.isAtivo());
        dto.setPlaca(entity.getPlaca());
        dto.setMarca(entity.getMarca());
        dto.setModelo(entity.getModelo());
        dto.setAno(entity.getAno());
        dto.setQuilometragem(entity.getQuilometragem());
        // Extrai apenas o ID do cliente para não expor o objeto inteiro
        dto.setClienteId(entity.getCliente() != null ? entity.getCliente().getId() : null);
        return dto;
    }

    @Override
    public VeiculoModel toEntity(VeiculoDTO dto) {
        if (dto == null) return null;
        VeiculoModel model = new VeiculoModel();
        model.setId(dto.getId());
        model.setAtivo(dto.isActive());
        model.setPlaca(dto.getPlaca());
        model.setMarca(dto.getMarca());
        model.setModelo(dto.getModelo());
        model.setAno(dto.getAno());
        model.setQuilometragem(dto.getQuilometragem());
        // Cria um ClienteModel com apenas o ID para o JPA resolver o relacionamento
        if (dto.getClienteId() != null) {
            ClienteModel cliente = new ClienteModel();
            cliente.setId(dto.getClienteId());
            model.setCliente(cliente);
        }
        return model;
    }
}
