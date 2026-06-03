package com.ultimamilla.service.impl;

import com.ultimamilla.model.Pedido;
import com.ultimamilla.service.NotificacionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

/**
 * Implementación del servicio de notificaciones por email (SMTP).
 * Integración con Sistema de Notificaciones según diagrama de despliegue.
 */
@Service
public class NotificacionServiceImpl implements NotificacionService {

    private static final Logger log = LoggerFactory.getLogger(NotificacionServiceImpl.class);

    private final JavaMailSender mailSender;

    @org.springframework.beans.factory.annotation.Autowired
    public NotificacionServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void notificarPedidoCreado(Pedido pedido) {
        String destinatario = pedido.getCliente().getEmail();
        String asunto = "Pedido #" + pedido.getId() + " creado exitosamente";
        String cuerpo = "Estimado/a " + pedido.getCliente().getNombre() + ",\n\n"
                + "Su pedido ha sido registrado con éxito.\n"
                + "ID de pedido: " + pedido.getId() + "\n"
                + "Estado: " + pedido.getEstado() + "\n\n"
                + "Gracias por usar Última Milla.";
        enviarEmail(destinatario, asunto, cuerpo);
    }

    @Override
    public void notificarCambioEstadoPedido(Pedido pedido) {
        String destinatario = pedido.getCliente().getEmail();
        String asunto = "Actualización de su pedido #" + pedido.getId();
        String cuerpo = "Estimado/a " + pedido.getCliente().getNombre() + ",\n\n"
                + "El estado de su pedido ha cambiado.\n"
                + "ID de pedido: " + pedido.getId() + "\n"
                + "Nuevo estado: " + pedido.getEstado() + "\n\n"
                + "Gracias por usar Última Milla.";
        enviarEmail(destinatario, asunto, cuerpo);
    }

    @Override
    public void notificarEntregaCompletada(Pedido pedido) {
        String destinatario = pedido.getCliente().getEmail();
        String asunto = "Su pedido #" + pedido.getId() + " ha sido entregado";
        String cuerpo = "Estimado/a " + pedido.getCliente().getNombre() + ",\n\n"
                + "Su pedido ha sido entregado exitosamente.\n"
                + "ID de pedido: " + pedido.getId() + "\n\n"
                + "Gracias por usar Última Milla.";
        enviarEmail(destinatario, asunto, cuerpo);
    }

    @Override
    public void enviarEmail(String destinatario, String asunto, String cuerpo) {
        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setTo(destinatario);
            mensaje.setSubject(asunto);
            mensaje.setText(cuerpo);
            mailSender.send(mensaje);
            log.info("Email enviado a: {}", destinatario);
        } catch (Exception e) {
            log.error("Error al enviar email a {}: {}", destinatario, e.getMessage());
        }
    }
}
