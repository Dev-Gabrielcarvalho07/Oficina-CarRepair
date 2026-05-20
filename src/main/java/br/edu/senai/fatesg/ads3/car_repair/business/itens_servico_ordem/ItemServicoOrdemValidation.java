package br.edu.senai.fatesg.ads3.car_repair.business.itens_servico_ordem;

import br.edu.senai.fatesg.ads3.car_repair.core.exceptions.FieldValidationException;
import br.edu.senai.fatesg.ads3.car_repair.core.validations.GenericValidation;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class ItemServicoOrdemValidation extends GenericValidation<ItemServicoOrdemModel, IItemServicoOrdemRepository>
        implements IItemServicoOrdemValidation {

    @Override
    public void validateFields(ItemServicoOrdemModel entity) {
        super.validateFields(entity);

        if (entity.getDescricao() == null || entity.getDescricao().isBlank()) {
            throw new FieldValidationException("descricao", "A descrição do serviço é obrigatória.");
        }
        if (entity.getValor() == null || entity.getValor().compareTo(BigDecimal.ZERO) < 0) {
            throw new FieldValidationException("valor", "O valor do serviço deve ser maior ou igual a zero.");
        }
        if (entity.getTempoExecucaoHoras() == null || entity.getTempoExecucaoHoras().compareTo(BigDecimal.ZERO) <= 0) {
            throw new FieldValidationException("tempoExecucaoHoras", "O tempo de execução deve ser maior que zero.");
        }
    }
}
