package br.edu.senai.fatesg.ads3.car_repair.business.usuarios;

import br.edu.senai.fatesg.ads3.car_repair.core.domains.BaseModel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "usuarios")
@Data
public class UsuarioModel extends BaseModel {

    @Column(name = "nome", length = 120)
    private String nome;

    @Column(name = "login", length = 60, unique = true)
    private String login;

    @Column(name = "email", length = 120, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "perfil", length = 20)
    private PerfilUsuario perfil;

    // Senha armazenada como hash — nunca expor no DTO
    @Column(name = "senha_hash")
    private String senhaHash;
}
