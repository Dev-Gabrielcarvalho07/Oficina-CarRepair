package br.edu.senai.fatesg.ads3.car_repair.business.servicos;

import br.edu.senai.fatesg.ads3.car_repair.core.exceptions.FieldValidationException;
import br.edu.senai.fatesg.ads3.car_repair.core.validations.GenericValidation;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class ServicoValidation extends GenericValidation<ServicoModel, IServicoRepository>
        implements IServicoValidation {

    @Override
    public void validateFields(ServicoModel entity) {
        super.validateFields(entity);

        if (entity.getNome() == null || entity.getNome().isBlank()) {
            throw new FieldValidationException("nome", "O nome do serviço é obrigatório.");
        }
        if (entity.getValor() == null) {
            throw new FieldValidationException("valor", "O valor do serviço é obrigatório.");
        }
        if (entity.getValor().compareTo(BigDecimal.ZERO) <= 0) {
            throw new FieldValidationException("valor", "O valor do serviço deve ser maior que zero.");
        }
    }
}
