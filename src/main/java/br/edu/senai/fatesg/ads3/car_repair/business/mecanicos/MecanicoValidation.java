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
        validarTelefone(entity.getTelefone());
    }

    private void validarTelefone(String telefoneRaw) {
        if (telefoneRaw == null || telefoneRaw.isBlank()) {
            throw new FieldValidationException("telefone", "O telefone é obrigatório.");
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
