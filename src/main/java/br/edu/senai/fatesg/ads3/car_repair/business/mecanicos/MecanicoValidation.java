package br.edu.senai.fatesg.ads3.car_repair.business.mecanicos;

import br.edu.senai.fatesg.ads3.car_repair.core.exceptions.FieldValidationException;
import br.edu.senai.fatesg.ads3.car_repair.core.validations.GenericValidation;
import org.springframework.stereotype.Component;

@Component
public class MecanicoValidation extends GenericValidation<MecanicoModel, IMecanicoRepository>
        implements IMecanicoValidation {

    @Override
    public void validateFields(MecanicoModel entity) {
        super.validateFields(entity);

        if (entity.getNome() == null || entity.getNome().isBlank()) {
            throw new FieldValidationException("nome", "O nome do mecânico é obrigatório.");
        }
        if (entity.getEspecialidade() == null || entity.getEspecialidade().isBlank()) {
            throw new FieldValidationException("especialidade", "A especialidade é obrigatória.");
        }
        if (entity.getTelefone() == null || entity.getTelefone().isBlank()) {
            throw new FieldValidationException("telefone", "O telefone é obrigatório.");
        }
    }
}
