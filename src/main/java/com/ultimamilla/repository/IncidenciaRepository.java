package com.ultimamilla.repository;

import com.ultimamilla.enums.TipoIncidencia;
import com.ultimamilla.model.Incidencia;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IncidenciaRepository extends MongoRepository<Incidencia, String> {

    List<Incidencia> findByPedidoId(String pedidoId);

    List<Incidencia> findByRepartidorId(String repartidorId);

    List<Incidencia> findByTipo(TipoIncidencia tipo);
}
