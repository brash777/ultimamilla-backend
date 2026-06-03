package com.ultimamilla.model;

import com.ultimamilla.enums.EstadoPago;
import com.ultimamilla.enums.MetodoPago;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * Representa el pago asociado a un pedido.
 * Se integra con el Sistema de Pagos externo (valida pago).
 * Colección: pagos
 */
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "pagos")
public class Pago {

    @Id
    private String id;

    @DBRef
    private Pedido pedido;

    @NotNull
    @Positive
    private Double monto;

    @NotNull
    private MetodoPago metodoPago;

    private EstadoPago estadoPago = EstadoPago.PENDIENTE;

    /** Referencia externa del sistema de pagos (token, ID transacción) */
    private String referenciaPago;

    private LocalDateTime fechaPago = LocalDateTime.now();

    private String descripcion;

    public Pago(Pedido pedido, Double monto, MetodoPago metodoPago) {
        this.pedido = pedido;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.estadoPago = EstadoPago.PENDIENTE;
        this.fechaPago = LocalDateTime.now();
    }
}
