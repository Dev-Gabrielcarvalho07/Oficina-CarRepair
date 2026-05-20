package br.edu.senai.fatesg.ads3.car_repair.business.itens_peca_aplicada;

import br.edu.senai.fatesg.ads3.car_repair.core.exceptions.FieldValidationException;
import br.edu.senai.fatesg.ads3.car_repair.core.validations.GenericValidation;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class ItemPecaAplicadaValidation extends GenericValidation<ItemPecaAplicadaModel, IItemPecaAplicadaRepository>
        implements IItemPecaAplicadaValidation {

    @Override
    public void validateFields(ItemPecaAplicadaModel entity) {
        super.validateFields(entity);

        if (entity.getDescricao() == null || entity.getDescricao().isBlank()) {
            throw new FieldValidationException("descricao", "A descrição da peça é obrigatória.");
        }
        if (entity.getQuantidade() == null || entity.getQuantidade() <= 0) {
            throw new FieldValidationException("quantidade", "A quantidade deve ser maior que zero.");
        }
        if (entity.getValorUnitario() == null || entity.getValorUnitario().compareTo(BigDecimal.ZERO) < 0) {
            throw new FieldValidationException("valorUnitario", "O valor unitário deve ser maior ou igual a zero.");
        }
    }
}
