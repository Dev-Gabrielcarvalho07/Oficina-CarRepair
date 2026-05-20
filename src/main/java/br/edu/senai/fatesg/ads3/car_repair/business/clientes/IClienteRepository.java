/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.edu.senai.fatesg.ads3.car_repair.business.clientes;

import br.edu.senai.fatesg.ads3.car_repair.core.repositories.IGenericRepository;
import java.util.Optional;
import java.util.UUID;

/**
 *
 * @author Clayton
 */
public interface IClienteRepository extends IGenericRepository<ClienteModel> {

    Optional<ClienteModel> findByCpfAndAtivoTrue(String cpf);

    Optional<ClienteModel> findByCpfAndAtivoTrueAndIdNot(String cpf, UUID id);

    Optional<ClienteModel> findByEmailIgnoreCaseAndAtivoTrue(String email);

    Optional<ClienteModel> findByEmailIgnoreCaseAndAtivoTrueAndIdNot(String email, UUID id);

    Optional<ClienteModel> findByTelefoneAndAtivoTrue(String telefone);

    Optional<ClienteModel> findByTelefoneAndAtivoTrueAndIdNot(String telefone, UUID id);

    Optional<ClienteModel> findByNomeIgnoreCaseAndAtivoTrue(String nome);

    Optional<ClienteModel> findByNomeIgnoreCaseAndAtivoTrueAndIdNot(String nome, UUID id);
}
