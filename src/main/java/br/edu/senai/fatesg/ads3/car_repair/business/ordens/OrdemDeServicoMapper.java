package br.edu.senai.fatesg.ads3.car_repair.business.ordens;

import br.edu.senai.fatesg.ads3.car_repair.business.clientes.ClienteModel;
import br.edu.senai.fatesg.ads3.car_repair.business.mecanicos.MecanicoModel;
import br.edu.senai.fatesg.ads3.car_repair.business.usuarios.UsuarioModel;
import br.edu.senai.fatesg.ads3.car_repair.business.veiculos.VeiculoModel;
import org.springframework.stereotype.Component;

@Component
public class OrdemDeServicoMapper implements IOrdemDeServicoMapper {

    @Override
    public OrdemDeServicoDTO toDto(OrdemDeServicoModel entity) {
        if (entity == null) return null;
        OrdemDeServicoDTO dto = new OrdemDeServicoDTO();
        dto.setId(entity.getId());
        dto.setActive(entity.isAtivo());
        dto.setNumero(entity.getNumero());
        dto.setClienteId(entity.getCliente() != null ? entity.getCliente().getId() : null);
        dto.setVeiculoId(entity.getVeiculo() != null ? entity.getVeiculo().getId() : null);
        dto.setUsuarioResponsavelId(entity.getUsuarioResponsavel() != null ? entity.getUsuarioResponsavel().getId() : null);
        dto.setMecanicoResponsavelId(entity.getMecanicoResponsavel() != null ? entity.getMecanicoResponsavel().getId() : null);
        dto.setDataAbertura(entity.getDataAbertura());
        dto.setDataPrevisaoEntrega(entity.getDataPrevisaoEntrega());
        dto.setDataFinalizacao(entity.getDataFinalizacao());
        dto.setStatus(entity.getStatus());
        dto.setDescricaoProblema(entity.getDescricaoProblema());
        dto.setObservacoes(entity.getObservacoes());
        return dto;
    }

    @Override
    public OrdemDeServicoModel toEntity(OrdemDeServicoDTO dto) {
        if (dto == null) return null;
        OrdemDeServicoModel model = new OrdemDeServicoModel();
        model.setId(dto.getId());
        model.setAtivo(dto.isActive());
        model.setNumero(dto.getNumero());
        if (dto.getClienteId() != null) {
            ClienteModel cliente = new ClienteModel();
            cliente.setId(dto.getClienteId());
            model.setCliente(cliente);
        }
        if (dto.getVeiculoId() != null) {
            VeiculoModel veiculo = new VeiculoModel();
            veiculo.setId(dto.getVeiculoId());
            model.setVeiculo(veiculo);
        }
        if (dto.getUsuarioResponsavelId() != null) {
            UsuarioModel usuario = new UsuarioModel();
            usuario.setId(dto.getUsuarioResponsavelId());
            model.setUsuarioResponsavel(usuario);
        }
        if (dto.getMecanicoResponsavelId() != null) {
            MecanicoModel mecanico = new MecanicoModel();
            mecanico.setId(dto.getMecanicoResponsavelId());
            model.setMecanicoResponsavel(mecanico);
        }
        model.setDataAbertura(dto.getDataAbertura());
        model.setDataPrevisaoEntrega(dto.getDataPrevisaoEntrega());
        model.setDataFinalizacao(dto.getDataFinalizacao());
        model.setStatus(dto.getStatus());
        model.setDescricaoProblema(dto.getDescricaoProblema());
        model.setObservacoes(dto.getObservacoes());
        return model;
    }
}
