package br.edu.senai.fatesg.ads3.car_repair.business.usuarios;

import br.edu.senai.fatesg.ads3.car_repair.core.dtos.BaseDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioDTO extends BaseDTO {
    private String nome;
    private String login;
    private String email;
    private PerfilUsuario perfil;
    // senhaHash propositalmente omitido por segurança
}
