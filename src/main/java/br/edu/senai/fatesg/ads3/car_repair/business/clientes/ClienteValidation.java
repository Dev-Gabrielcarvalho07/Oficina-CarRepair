package br.edu.senai.fatesg.ads3.car_repair.business.clientes;

import br.edu.senai.fatesg.ads3.car_repair.core.exceptions.FieldValidationException;
import br.edu.senai.fatesg.ads3.car_repair.core.validations.GenericValidation;
import org.springframework.stereotype.Component;

@Component
public class ClienteValidation extends GenericValidation<ClienteModel, IClienteRepository>
        implements IClienteValidation {

    @Override
    public void validateFields(ClienteModel entity) {
        // Validações básicas do pai (entidade nula, etc.)
        super.validateFields(entity);

        if (entity.getNome() == null || entity.getNome().isBlank()) {
            throw new FieldValidationException("nome", "O nome do cliente é obrigatório.");
        }
        if (entity.getCpf() == null || entity.getCpf().isBlank()) {
            throw new FieldValidationException("cpf", "O CPF do cliente é obrigatório.");
        }
        if (entity.getCpf().length() != 11) {
            throw new FieldValidationException("cpf", "O CPF deve ter exatamente 11 caracteres.");
        }
        if (entity.getTelefone() == null || entity.getTelefone().isBlank()) {
            throw new FieldValidationException("telefone", "O telefone do cliente é obrigatório.");
        }
        if (entity.getEmail() == null || entity.getEmail().isBlank()) {
            throw new FieldValidationException("email", "O email do cliente é obrigatório.");
        }
    }
}
