package com.ultimamilla.dto;

import com.ultimamilla.enums.EstadoPago;
import com.ultimamilla.enums.MetodoPago;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO para validación y consulta de pagos de pedidos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PagoDTO {

    private String id;

    @NotBlank(message = "El ID del pedido es obligatorio")
    private String pedidoId;

    @NotNull(message = "El monto es obligatorio")
    @Positive(message = "El monto debe ser mayor a cero")
    private Double monto;

    @NotNull(message = "El método de pago es obligatorio")
    private MetodoPago metodoPago;

    private EstadoPago estadoPago;

    private String referenciaPago;

    private LocalDateTime fechaPago;

    private String descripcion;
}
