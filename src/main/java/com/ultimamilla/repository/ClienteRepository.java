package com.ultimamilla.repository;

import com.ultimamilla.model.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends MongoRepository<Cliente, String> {

    /** Busca por el campo email heredado de Persona */
    @Query("{ 'email': ?0 }")
    Optional<Cliente> findByEmail(String email);

    @Query(value = "{ 'email': ?0 }", exists = true)
    boolean existsByEmail(String email);
}
