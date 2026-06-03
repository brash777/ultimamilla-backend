package com.ultimamilla.model;

import com.ultimamilla.enums.EstadoPago;
import com.ultimamilla.enums.MetodoPago;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "pagos")
public class Pago {
    @Id private String id;
    @DBRef private Pedido pedido;
    @NotNull @Positive private Double monto;
    @NotNull private MetodoPago metodoPago;
    private EstadoPago estadoPago = EstadoPago.PENDIENTE;
    private String referenciaPago;
    private LocalDateTime fechaPago = LocalDateTime.now();
    private String descripcion;

    public Pago() {}
    public Pago(Pedido pedido, Double monto, MetodoPago metodoPago) {
        this.pedido = pedido; this.monto = monto; this.metodoPago = metodoPago;
        this.estadoPago = EstadoPago.PENDIENTE; this.fechaPago = LocalDateTime.now();
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }
    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }
    public MetodoPago getMetodoPago() { return metodoPago; }
    public void setMetodoPago(MetodoPago metodoPago) { this.metodoPago = metodoPago; }
    public EstadoPago getEstadoPago() { return estadoPago; }
    public void setEstadoPago(EstadoPago estadoPago) { this.estadoPago = estadoPago; }
    public String getReferenciaPago() { return referenciaPago; }
    public void setReferenciaPago(String referenciaPago) { this.referenciaPago = referenciaPago; }
    public LocalDateTime getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDateTime fechaPago) { this.fechaPago = fechaPago; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
