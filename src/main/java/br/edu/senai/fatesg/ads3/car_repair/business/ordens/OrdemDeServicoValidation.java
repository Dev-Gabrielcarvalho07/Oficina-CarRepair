package br.edu.senai.fatesg.ads3.car_repair.business.ordens;

import br.edu.senai.fatesg.ads3.car_repair.core.exceptions.FieldValidationException;
import br.edu.senai.fatesg.ads3.car_repair.core.validations.GenericValidation;
import org.springframework.stereotype.Component;

@Component
public class OrdemDeServicoValidation
        extends GenericValidation<OrdemDeServicoModel, IOrdemDeServicoRepository>
        implements IOrdemDeServicoValidation {

    @Override
    public void validateFields(OrdemDeServicoModel entity) {
        super.validateFields(entity);

        if (entity.getCliente() == null || entity.getCliente().getId() == null) {
            throw new FieldValidationException("clienteId", "O cliente é obrigatório.");
        }
        if (entity.getVeiculo() == null || entity.getVeiculo().getId() == null) {
            throw new FieldValidationException("veiculoId", "O veículo é obrigatório.");
        }
        if (entity.getDescricaoProblema() == null || entity.getDescricaoProblema().isBlank()) {
            throw new FieldValidationException("descricaoProblema", "A descrição do problema é obrigatória.");
        }
    }

    @Override
    public void validateFieldsUpdate(OrdemDeServicoModel entity) {
        super.validateFieldsUpdate(entity);

        if (entity.getStatus() == null) {
            throw new FieldValidationException("status", "O status é obrigatório.");
        }
    }
}
