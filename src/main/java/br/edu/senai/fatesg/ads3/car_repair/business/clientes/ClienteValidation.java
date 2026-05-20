package br.edu.senai.fatesg.ads3.car_repair.business.clientes;

import br.edu.senai.fatesg.ads3.car_repair.core.exceptions.FieldValidationException;
import br.edu.senai.fatesg.ads3.car_repair.core.validations.GenericValidation;
import org.springframework.stereotype.Component;

@Component
public class ClienteValidation extends GenericValidation<ClienteModel, IClienteRepository>
        implements IClienteValidation {

    @Override
    public void validateFields(ClienteModel entity) {
        super.validateFields(entity);

        if (entity.getNome() == null || entity.getNome().isBlank()) {
            throw new FieldValidationException("nome", "O nome do cliente é obrigatório.");
        }

        validarCpf(entity.getCpf());
        validarTelefone(entity.getTelefone());

        if (entity.getEmail() == null || entity.getEmail().isBlank()) {
            throw new FieldValidationException("email", "O email do cliente é obrigatório.");
        }
    }

    @Override
    public void validateInsert(ClienteModel entity) {
        validarUnicos(entity.getCpf(), entity.getEmail(), entity.getTelefone(), entity.getNome(), null);
    }

    @Override
    public void validateUpdate(ClienteModel entity) {
        validarUnicos(entity.getCpf(), entity.getEmail(), entity.getTelefone(), entity.getNome(), entity.getId());
    }

    private void validarUnicos(String cpfRaw, String email, String telefoneRaw, String nome, java.util.UUID idAtual) {
        if (cpfRaw != null) {
            String cpf = cpfRaw.replaceAll("\\D", "");
            if (idAtual == null) {
                repository.findByCpfAndAtivoTrue(cpf).ifPresent(c -> {
                    throw new FieldValidationException("cpf", "Já existe um cliente cadastrado com este CPF.");
                });
            } else {
                repository.findByCpfAndAtivoTrueAndIdNot(cpf, idAtual).ifPresent(c -> {
                    throw new FieldValidationException("cpf", "Já existe um cliente cadastrado com este CPF.");
                });
            }
        }
        if (email != null && !email.isBlank()) {
            if (idAtual == null) {
                repository.findByEmailIgnoreCaseAndAtivoTrue(email).ifPresent(c -> {
                    throw new FieldValidationException("email", "Já existe um cliente cadastrado com este email.");
                });
            } else {
                repository.findByEmailIgnoreCaseAndAtivoTrueAndIdNot(email, idAtual).ifPresent(c -> {
                    throw new FieldValidationException("email", "Já existe um cliente cadastrado com este email.");
                });
            }
        }
        if (telefoneRaw != null && !telefoneRaw.isBlank()) {
            String tel = telefoneRaw.replaceAll("\\D", "");
            if (idAtual == null) {
                repository.findByTelefoneAndAtivoTrue(tel).ifPresent(c -> {
                    throw new FieldValidationException("telefone", "Já existe um cliente cadastrado com este telefone.");
                });
            } else {
                repository.findByTelefoneAndAtivoTrueAndIdNot(tel, idAtual).ifPresent(c -> {
                    throw new FieldValidationException("telefone", "Já existe um cliente cadastrado com este telefone.");
                });
            }
        }
        if (nome != null && !nome.isBlank()) {
            if (idAtual == null) {
                repository.findByNomeIgnoreCaseAndAtivoTrue(nome).ifPresent(c -> {
                    throw new FieldValidationException("nome", "Já existe um cliente cadastrado com este nome.");
                });
            } else {
                repository.findByNomeIgnoreCaseAndAtivoTrueAndIdNot(nome, idAtual).ifPresent(c -> {
                    throw new FieldValidationException("nome", "Já existe um cliente cadastrado com este nome.");
                });
            }
        }
    }

    private void validarCpf(String cpfRaw) {
        if (cpfRaw == null || cpfRaw.isBlank()) {
            throw new FieldValidationException("cpf", "O CPF do cliente é obrigatório.");
        }
        String cpf = cpfRaw.replaceAll("\\D", "");
        if (cpf.length() != 11) {
            throw new FieldValidationException("cpf", "CPF deve conter 11 dígitos.");
        }
        if (cpf.chars().distinct().count() == 1) {
            throw new FieldValidationException("cpf", "CPF inválido. Verifique os dígitos informados.");
        }
        int soma = 0;
        for (int i = 0; i < 9; i++) soma += Character.getNumericValue(cpf.charAt(i)) * (10 - i);
        int d1 = soma % 11 < 2 ? 0 : 11 - (soma % 11);
        soma = 0;
        for (int i = 0; i < 10; i++) soma += Character.getNumericValue(cpf.charAt(i)) * (11 - i);
        int d2 = soma % 11 < 2 ? 0 : 11 - (soma % 11);
        if (d1 != Character.getNumericValue(cpf.charAt(9)) || d2 != Character.getNumericValue(cpf.charAt(10))) {
            throw new FieldValidationException("cpf", "CPF inválido. Verifique os dígitos informados.");
        }
    }

    private void validarTelefone(String telefoneRaw) {
        if (telefoneRaw == null || telefoneRaw.isBlank()) {
            throw new FieldValidationException("telefone", "O telefone do cliente é obrigatório.");
        }
        String tel = telefoneRaw.replaceAll("\\D", "");
        if (tel.length() < 10 || tel.length() > 11) {
            throw new FieldValidationException("telefone", "Telefone inválido. Use formato (DDD) 99999-9999.");
        }
        int ddd = Integer.parseInt(tel.substring(0, 2));
        if (ddd < 11 || ddd > 99) {
            throw new FieldValidationException("telefone", "Telefone inválido. Use formato (DDD) 99999-9999.");
        }
    }
}
