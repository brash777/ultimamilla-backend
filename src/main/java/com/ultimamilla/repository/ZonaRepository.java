package com.ultimamilla.repository;

import com.ultimamilla.model.Zona;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ZonaRepository extends MongoRepository<Zona, String> {

    Optional<Zona> findByNombre(String nombre);

    boolean existsByNombre(String nombre);
}
