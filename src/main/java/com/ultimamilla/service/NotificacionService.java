package com.ultimamilla.service;

import com.ultimamilla.model.Pedido;

public interface NotificacionService {

    void notificarPedidoCreado(Pedido pedido);

    void notificarCambioEstadoPedido(Pedido pedido);

    void notificarEntregaCompletada(Pedido pedido);

    void enviarEmail(String destinatario, String asunto, String cuerpo);
}
