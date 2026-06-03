package com.ultimamilla.repository;

import com.ultimamilla.enums.EstadoPago;
import com.ultimamilla.model.Pago;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PagoRepository extends MongoRepository<Pago, String> {

    Optional<Pago> findByPedidoId(String pedidoId);

    List<Pago> findByEstadoPago(EstadoPago estadoPago);

    Optional<Pago> findByReferenciaPago(String referenciaPago);
}
