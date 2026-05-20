package br.edu.senai.fatesg.ads3.car_repair.business.usuarios;

import br.edu.senai.fatesg.ads3.car_repair.core.repositories.IGenericRepository;
import java.util.Optional;
import java.util.UUID;

public interface IUsuarioRepository extends IGenericRepository<UsuarioModel> {

    Optional<UsuarioModel> findByLoginIgnoreCaseAndAtivoTrue(String login);

    Optional<UsuarioModel> findByEmailIgnoreCaseAndAtivoTrue(String email);

    Optional<UsuarioModel> findByLoginIgnoreCaseAndAtivoTrueAndIdNot(String login, UUID id);

    Optional<UsuarioModel> findByEmailIgnoreCaseAndAtivoTrueAndIdNot(String email, UUID id);
}
