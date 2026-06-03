package com.ultimamilla.repository;

import com.ultimamilla.enums.TipoVehiculo;
import com.ultimamilla.model.Vehiculo;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehiculoRepository extends MongoRepository<Vehiculo, String> {

    Optional<Vehiculo> findByPlaca(String placa);

    List<Vehiculo> findByDisponibleTrue();

    List<Vehiculo> findByTipo(TipoVehiculo tipo);

    boolean existsByPlaca(String placa);

    List<Vehiculo> findByDisponibleTrueAndCapacidadKgGreaterThanEqual(Double capacidadMinima);
}
