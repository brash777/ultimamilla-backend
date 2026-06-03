package com.ultimamilla.dto;

import com.ultimamilla.enums.EstadoPedido;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class PedidoDTO {

    private String id;
    private LocalDateTime fechaCreacion;
    private EstadoPedido estado;

    @NotBlank(message = "El ID del cliente es obligatorio")
    private String clienteId;

    private String clienteNombre;
    private List<PaqueteDTO> paquetes;
    private String rutaId;

    public PedidoDTO(String id, LocalDateTime fechaCreacion, EstadoPedido estado,
                     String clienteId, String clienteNombre,
                     List<PaqueteDTO> paquetes, String rutaId) {
        this.id = id;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
        this.clienteId = clienteId;
        this.clienteNombre = clienteNombre;
        this.paquetes = paquetes;
        this.rutaId = rutaId;
    }
}
