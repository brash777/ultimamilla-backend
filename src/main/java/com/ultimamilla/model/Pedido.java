package com.ultimamilla.model;

import com.ultimamilla.enums.EstadoPedido;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa un pedido en MongoDB.
 * Colección: pedidos
 * Los paquetes se almacenan embebidos. El cliente y la ruta se referencian con @DBRef.
 */
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "pedidos")
public class Pedido {

    @Id
    private String id;

    private LocalDateTime fechaCreacion = LocalDateTime.now();

    private EstadoPedido estado = EstadoPedido.PENDIENTE;

    @DBRef
    private Cliente cliente;

    /** Paquetes embebidos directamente en el documento del pedido */
    private List<Paquete> paquetes = new ArrayList<>();

    @DBRef(lazy = true)
    private Ruta ruta;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.estado = EstadoPedido.PENDIENTE;
        this.fechaCreacion = LocalDateTime.now();
    }
}
