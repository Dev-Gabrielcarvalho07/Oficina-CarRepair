package br.edu.senai.fatesg.ads3.car_repair.business.veiculos;

import br.edu.senai.fatesg.ads3.car_repair.core.exceptions.FieldValidationException;
import br.edu.senai.fatesg.ads3.car_repair.core.validations.GenericValidation;
import org.springframework.stereotype.Component;

@Component
public class VeiculoValidation extends GenericValidation<VeiculoModel, IVeiculoRepository>
        implements IVeiculoValidation {

    @Override
    public void validateFields(VeiculoModel entity) {
        super.validateFields(entity);

        if (entity.getPlaca() == null || entity.getPlaca().isBlank()) {
            throw new FieldValidationException("placa", "A placa do veículo é obrigatória.");
        }
        if (entity.getPlaca().length() != 7) {
            throw new FieldValidationException("placa", "A placa deve ter exatamente 7 caracteres.");
        }
        if (entity.getMarca() == null || entity.getMarca().isBlank()) {
            throw new FieldValidationException("marca", "A marca do veículo é obrigatória.");
        }
        if (entity.getModelo() == null || entity.getModelo().isBlank()) {
            throw new FieldValidationException("modelo", "O modelo do veículo é obrigatório.");
        }
        if (entity.getAno() == null) {
            throw new FieldValidationException("ano", "O ano do veículo é obrigatório.");
        }
        if (entity.getAno() <= 1900) {
            throw new FieldValidationException("ano", "O ano do veículo deve ser maior que 1900.");
        }
        if (entity.getCliente() == null || entity.getCliente().getId() == null) {
            throw new FieldValidationException("clienteId", "O cliente do veículo é obrigatório.");
        }
        if (entity.getQuilometragem() == null) {
            throw new FieldValidationException("quilometragem", "A quilometragem é obrigatória.");
        }
        if (entity.getQuilometragem() < 0) {
            throw new FieldValidationException("quilometragem", "A quilometragem não pode ser negativa.");
        }
    }
}
