package br.edu.senai.fatesg.ads3.car_repair.business.ordens;

import br.edu.senai.fatesg.ads3.car_repair.business.clientes.ClienteModel;
import br.edu.senai.fatesg.ads3.car_repair.business.itens_peca_aplicada.ItemPecaAplicadaDTO;
import br.edu.senai.fatesg.ads3.car_repair.business.itens_peca_aplicada.ItemPecaAplicadaModel;
import br.edu.senai.fatesg.ads3.car_repair.business.itens_servico_ordem.ItemServicoOrdemDTO;
import br.edu.senai.fatesg.ads3.car_repair.business.itens_servico_ordem.ItemServicoOrdemModel;
import br.edu.senai.fatesg.ads3.car_repair.business.mecanicos.MecanicoModel;
import br.edu.senai.fatesg.ads3.car_repair.business.usuarios.UsuarioModel;
import br.edu.senai.fatesg.ads3.car_repair.business.veiculos.VeiculoModel;
import java.util.ArrayList;
import java.util.List;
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

        if (entity.getServicosExecutados() != null) {
            List<ItemServicoOrdemDTO> servicosDto = new ArrayList<>();
            for (ItemServicoOrdemModel s : entity.getServicosExecutados()) {
                ItemServicoOrdemDTO sDto = new ItemServicoOrdemDTO();
                sDto.setId(s.getId());
                sDto.setActive(s.isAtivo());
                sDto.setOrdemServicoId(entity.getId());
                sDto.setDescricao(s.getDescricao());
                sDto.setValor(s.getValor());
                sDto.setTempoExecucaoHoras(s.getTempoExecucaoHoras());
                servicosDto.add(sDto);
            }
            dto.setServicosExecutados(servicosDto);
        }

        if (entity.getPecasAplicadas() != null) {
            List<ItemPecaAplicadaDTO> pecasDto = new ArrayList<>();
            for (ItemPecaAplicadaModel p : entity.getPecasAplicadas()) {
                ItemPecaAplicadaDTO pDto = new ItemPecaAplicadaDTO();
                pDto.setId(p.getId());
                pDto.setActive(p.isAtivo());
                pDto.setOrdemServicoId(entity.getId());
                pDto.setDescricao(p.getDescricao());
                pDto.setQuantidade(p.getQuantidade());
                pDto.setValorUnitario(p.getValorUnitario());
                pecasDto.add(pDto);
            }
            dto.setPecasAplicadas(pecasDto);
        }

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

        if (dto.getServicosExecutados() != null) {
            List<ItemServicoOrdemModel> servicos = new ArrayList<>();
            for (ItemServicoOrdemDTO sDto : dto.getServicosExecutados()) {
                ItemServicoOrdemModel s = new ItemServicoOrdemModel();
                s.setDescricao(sDto.getDescricao());
                s.setValor(sDto.getValor());
                s.setTempoExecucaoHoras(sDto.getTempoExecucaoHoras());
                s.setOrdemServico(model);
                servicos.add(s);
            }
            model.setServicosExecutados(servicos);
        }

        if (dto.getPecasAplicadas() != null) {
            List<ItemPecaAplicadaModel> pecas = new ArrayList<>();
            for (ItemPecaAplicadaDTO pDto : dto.getPecasAplicadas()) {
                ItemPecaAplicadaModel p = new ItemPecaAplicadaModel();
                p.setDescricao(pDto.getDescricao());
                p.setQuantidade(pDto.getQuantidade());
                p.setValorUnitario(pDto.getValorUnitario());
                p.setOrdemServico(model);
                pecas.add(p);
            }
            model.setPecasAplicadas(pecas);
        }

        return model;
    }
}
