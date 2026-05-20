package br.edu.senai.fatesg.ads3.car_repair.business.usuarios;

import br.edu.senai.fatesg.ads3.car_repair.core.exceptions.FieldValidationException;
import br.edu.senai.fatesg.ads3.car_repair.core.validations.GenericValidation;
import org.springframework.stereotype.Component;

@Component
public class UsuarioValidation extends GenericValidation<UsuarioModel, IUsuarioRepository>
        implements IUsuarioValidation {

    @Override
    public void validateFields(UsuarioModel entity) {
        super.validateFields(entity);

        if (entity.getNome() == null || entity.getNome().isBlank()) {
            throw new FieldValidationException("nome", "O nome é obrigatório.");
        }
        if (entity.getLogin() == null || entity.getLogin().isBlank()) {
            throw new FieldValidationException("login", "O login é obrigatório.");
        }
        if (entity.getEmail() == null || entity.getEmail().isBlank()) {
            throw new FieldValidationException("email", "O email é obrigatório.");
        }
        if (entity.getPerfil() == null) {
            throw new FieldValidationException("perfil", "O perfil é obrigatório.");
        }
    }

    @Override
    public void validateInsert(UsuarioModel entity) {
        repository.findByLoginIgnoreCaseAndAtivoTrue(entity.getLogin()).ifPresent(u -> {
            throw new FieldValidationException("login", "Já existe um usuário cadastrado com este login.");
        });
        repository.findByEmailIgnoreCaseAndAtivoTrue(entity.getEmail()).ifPresent(u -> {
            throw new FieldValidationException("email", "Já existe um usuário cadastrado com este email.");
        });
    }

    @Override
    public void validateUpdate(UsuarioModel entity) {
        repository.findByLoginIgnoreCaseAndAtivoTrueAndIdNot(entity.getLogin(), entity.getId()).ifPresent(u -> {
            throw new FieldValidationException("login", "Já existe um usuário cadastrado com este login.");
        });
        repository.findByEmailIgnoreCaseAndAtivoTrueAndIdNot(entity.getEmail(), entity.getId()).ifPresent(u -> {
            throw new FieldValidationException("email", "Já existe um usuário cadastrado com este email.");
        });
    }
}
