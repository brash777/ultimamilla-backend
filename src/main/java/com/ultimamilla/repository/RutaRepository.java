package com.ultimamilla.repository;

import com.ultimamilla.enums.EstadoRuta;
import com.ultimamilla.model.Ruta;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RutaRepository extends MongoRepository<Ruta, String> {

    List<Ruta> findByRepartidorId(String repartidorId);

    List<Ruta> findByEstado(EstadoRuta estado);

    List<Ruta> findByFechaAsignada(LocalDate fecha);

    List<Ruta> findByZonaId(String zonaId);

    List<Ruta> findByRepartidorIdAndEstado(String repartidorId, EstadoRuta estado);
}
