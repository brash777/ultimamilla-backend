package com.ultimamilla.repository;

import com.ultimamilla.enums.EstadoPedido;
import com.ultimamilla.model.Pedido;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepository extends MongoRepository<Pedido, String> {

    List<Pedido> findByClienteId(String clienteId);

    List<Pedido> findByEstado(EstadoPedido estado);

    List<Pedido> findByRutaId(String rutaId);

    /** Pedidos confirmados que aún no tienen ruta asignada */
    @Query("{ 'ruta': null, 'estado': ?0 }")
    List<Pedido> findSinRutaPorEstado(EstadoPedido estado);
}
