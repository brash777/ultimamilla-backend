package com.ultimamilla.repository;

import com.ultimamilla.model.Repartidor;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RepartidorRepository extends MongoRepository<Repartidor, String> {

    @Query("{ 'email': ?0 }")
    Optional<Repartidor> findByEmail(String email);

    List<Repartidor> findByDisponibleTrue();

    @Query(value = "{ 'licencia': ?0 }", exists = true)
    boolean existsByLicencia(String licencia);

    @Query(value = "{ 'email': ?0 }", exists = true)
    boolean existsByEmail(String email);

    List<Repartidor> findByZonaAsignadaId(String zonaId);
}
