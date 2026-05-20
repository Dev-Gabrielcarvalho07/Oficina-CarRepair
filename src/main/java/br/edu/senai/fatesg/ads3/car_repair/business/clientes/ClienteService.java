package br.edu.senai.fatesg.ads3.car_repair.business.clientes;

import br.edu.senai.fatesg.ads3.car_repair.core.exceptions.BusinessException;
import br.edu.senai.fatesg.ads3.car_repair.core.exceptions.FieldValidationException;
import br.edu.senai.fatesg.ads3.car_repair.core.services.GenericService;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService extends GenericService<ClienteModel, IClienteRepository, IClienteValidation>
        implements IClienteService {

    private static final List<String> PREPOSICOES = Arrays.asList("de", "da", "do", "dos", "das", "e");

    @Override
    protected void beforeInsert(ClienteModel entity) {
        entity.setDataHoraCriacao(new Date());
        entity.setAtivo(true);
        entity.setNome(padronizarNome(entity.getNome()));
        entity.setCpf(entity.getCpf().replaceAll("\\D", ""));
        entity.setTelefone(entity.getTelefone().replaceAll("\\D", ""));
        validarCpfUnico(entity.getCpf(), null);
    }

    @Override
    protected void beforeUpdate(ClienteModel entity) {
        ClienteModel existing = findByIdActive(entity.getId());
        entity.setAtivo(existing.isAtivo());
        entity.setDataHoraCriacao(existing.getDataHoraCriacao());
        entity.setNome(padronizarNome(entity.getNome()));
        entity.setCpf(entity.getCpf().replaceAll("\\D", ""));
        entity.setTelefone(entity.getTelefone().replaceAll("\\D", ""));
        validarCpfUnico(entity.getCpf(), entity.getId());
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        ClienteModel entity = repository.findById(id).orElseThrow(() ->
            new BusinessException("O registro com o ID informado não foi encontrado.", HttpStatus.NOT_FOUND));
        entity.setAtivo(false);
        repository.save(entity);
    }

    private void validarCpfUnico(String cpf, UUID idAtual) {
        Optional<ClienteModel> existente = repository.findByCpfAndAtivoTrue(cpf);
        if (existente.isPresent() && !existente.get().getId().equals(idAtual)) {
            throw new FieldValidationException("cpf", "CPF já cadastrado para outro cliente.");
        }
    }

    private String padronizarNome(String nome) {
        if (nome == null || nome.isBlank()) return nome;
        String[] palavras = nome.trim().toLowerCase().split("\\s+");
        StringBuilder resultado = new StringBuilder();
        for (String palavra : palavras) {
            if (resultado.length() > 0) resultado.append(" ");
            if (PREPOSICOES.contains(palavra)) {
                resultado.append(palavra);
            } else {
                resultado.append(Character.toUpperCase(palavra.charAt(0))).append(palavra.substring(1));
            }
        }
        return resultado.toString();
    }
}
