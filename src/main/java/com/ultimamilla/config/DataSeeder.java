package com.ultimamilla.config;

import com.ultimamilla.enums.*;
import com.ultimamilla.model.*;
import com.ultimamilla.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ZonaRepository zonaRepo;
    private final VehiculoRepository vehiculoRepo;
    private final RepartidorRepository repartidorRepo;
    private final ClienteRepository clienteRepo;
    private final PedidoRepository pedidoRepo;
    private final RutaRepository rutaRepo;
    private final PagoRepository pagoRepo;
    private final IncidenciaRepository incidenciaRepo;

    public DataSeeder(ZonaRepository zonaRepo, VehiculoRepository vehiculoRepo,
                      RepartidorRepository repartidorRepo, ClienteRepository clienteRepo,
                      PedidoRepository pedidoRepo, RutaRepository rutaRepo,
                      PagoRepository pagoRepo, IncidenciaRepository incidenciaRepo) {
        this.zonaRepo = zonaRepo;
        this.vehiculoRepo = vehiculoRepo;
        this.repartidorRepo = repartidorRepo;
        this.clienteRepo = clienteRepo;
        this.pedidoRepo = pedidoRepo;
        this.rutaRepo = rutaRepo;
        this.pagoRepo = pagoRepo;
        this.incidenciaRepo = incidenciaRepo;
    }

    @Override
    public void run(String... args) {

        // Solo corre si la base de datos está vacía
        if (zonaRepo.count() > 0) {
            System.out.println("✅ Base de datos ya tiene datos, seed omitido.");
            return;
        }

        System.out.println("🌱 Iniciando seed de datos...");

        // ── ZONAS ────────────────────────────────────────────────────────────
        Zona zonaNorte    = zonaRepo.save(new Zona("Zona Norte",    "110111", "Bogotá"));
        Zona zonaSur      = zonaRepo.save(new Zona("Zona Sur",      "110221", "Bogotá"));
        Zona zonaCentro   = zonaRepo.save(new Zona("Zona Centro",   "110311", "Bogotá"));
        Zona zonaOriente  = zonaRepo.save(new Zona("Zona Oriente",  "110411", "Bogotá"));
        Zona zonaOccidente= zonaRepo.save(new Zona("Zona Occidente","110511", "Bogotá"));
        System.out.println("📍 Zonas insertadas: 5");

        // ── VEHÍCULOS ────────────────────────────────────────────────────────
        Vehiculo moto1  = vehiculoRepo.save(new Vehiculo("ABC123", TipoVehiculo.MOTO,      30.0));
        Vehiculo moto2  = vehiculoRepo.save(new Vehiculo("XYZ789", TipoVehiculo.MOTO,      25.0));
        Vehiculo furgo1 = vehiculoRepo.save(new Vehiculo("DEF456", TipoVehiculo.FURGONETA, 500.0));
        Vehiculo furgo2 = vehiculoRepo.save(new Vehiculo("GHI321", TipoVehiculo.FURGONETA, 450.0));
        Vehiculo bici   = vehiculoRepo.save(new Vehiculo("JKL654", TipoVehiculo.BICICLETA, 15.0));
        System.out.println("🚗 Vehículos insertados: 5");

        // ── REPARTIDORES ─────────────────────────────────────────────────────
        Repartidor r1 = new Repartidor("Carlos Martínez", "carlos.martinez@ultimamilla.com", "3001234567", "LIC-001");
        r1.setZonaAsignada(zonaNorte);
        repartidorRepo.save(r1);

        Repartidor r2 = new Repartidor("Ana García", "ana.garcia@ultimamilla.com", "3009876543", "LIC-002");
        r2.setZonaAsignada(zonaSur);
        repartidorRepo.save(r2);

        Repartidor r3 = new Repartidor("Luis Rodríguez", "luis.rodriguez@ultimamilla.com", "3005551234", "LIC-003");
        r3.setDisponible(false);
        r3.setZonaAsignada(zonaCentro);
        repartidorRepo.save(r3);

        Repartidor r4 = new Repartidor("María López", "maria.lopez@ultimamilla.com", "3007778899", "LIC-004");
        r4.setZonaAsignada(zonaOriente);
        repartidorRepo.save(r4);

        Repartidor r5 = new Repartidor("Pedro Sánchez", "pedro.sanchez@ultimamilla.com", "3004445566", "LIC-005");
        r5.setZonaAsignada(zonaOccidente);
        repartidorRepo.save(r5);
        System.out.println("🛵 Repartidores insertados: 5");

        // ── CLIENTES ─────────────────────────────────────────────────────────
        Cliente c1 = clienteRepo.save(new Cliente("Sofía Torres",   "sofia.torres@gmail.com",    "3101112233", "Calle 100 #15-20, Bogotá"));
        Cliente c2 = clienteRepo.save(new Cliente("Miguel Vargas",  "miguel.vargas@hotmail.com",  "3202223344", "Carrera 7 #45-10, Bogotá"));
        Cliente c3 = clienteRepo.save(new Cliente("Laura Jiménez",  "laura.jimenez@yahoo.com",   "3153334455", "Avenida 68 #23-50, Bogotá"));
        Cliente c4 = clienteRepo.save(new Cliente("Andrés Morales", "andres.morales@gmail.com",  "3004445566", "Calle 72 #9-15, Bogotá"));
        Cliente c5 = clienteRepo.save(new Cliente("Carmen Ruiz",    "carmen.ruiz@outlook.com",   "3175556677", "Carrera 30 #56-80, Bogotá"));
        System.out.println("👤 Clientes insertados: 5");

        // ── PEDIDOS ──────────────────────────────────────────────────────────
        Pedido p1 = new Pedido(c1);
        p1.setPaquetes(List.of(
                new Paquete(2.5, "30x20x15cm", "Ropa"),
                new Paquete(1.2, "20x15x10cm", "Libro")
        ));
        p1.setEstado(EstadoPedido.EN_RUTA);
        pedidoRepo.save(p1);

        Pedido p2 = new Pedido(c2);
        p2.setPaquetes(List.of(new Paquete(5.0, "40x30x20cm", "Electrónico")));
        p2.setEstado(EstadoPedido.PENDIENTE);
        pedidoRepo.save(p2);

        Pedido p3 = new Pedido(c3);
        p3.setPaquetes(List.of(new Paquete(8.0, "50x40x30cm", "Herramientas")));
        p3.setEstado(EstadoPedido.ENTREGADO);
        pedidoRepo.save(p3);

        Pedido p4 = new Pedido(c4);
        p4.setPaquetes(List.of(new Paquete(0.5, "10x10x5cm", "Joyería")));
        p4.setEstado(EstadoPedido.CONFIRMADO);
        pedidoRepo.save(p4);

        Pedido p5 = new Pedido(c5);
        p5.setPaquetes(List.of(
                new Paquete(3.0, "35x25x10cm", "Ropa deportiva"),
                new Paquete(2.0, "25x20x10cm", "Accesorios")
        ));
        p5.setEstado(EstadoPedido.CANCELADO);
        pedidoRepo.save(p5);
        System.out.println("📦 Pedidos insertados: 5");

        // ── RUTAS ────────────────────────────────────────────────────────────
        Ruta ruta1 = new Ruta(zonaNorte, r1, moto1);
        ruta1.setEstado(EstadoRuta.EN_PROGRESO);
        ruta1.setFechaAsignada(LocalDate.now());
        Parada parada1 = new Parada("Calle 100 #15-20, Bogotá", 4.6751, -74.0466, 1, p1.getId());
        Parada parada2 = new Parada("Carrera 7 #45-10, Bogotá", 4.6530, -74.0580, 2, p2.getId());
        ruta1.setParadas(List.of(parada1, parada2));
        rutaRepo.save(ruta1);

        Ruta ruta2 = new Ruta(zonaSur, r2, furgo1);
        ruta2.setEstado(EstadoRuta.PLANIFICADA);
        ruta2.setFechaAsignada(LocalDate.now().plusDays(1));
        Parada parada3 = new Parada("Avenida 68 #23-50, Bogotá", 4.6320, -74.1120, 1, p3.getId());
        ruta2.setParadas(List.of(parada3));
        rutaRepo.save(ruta2);

        Ruta ruta3 = new Ruta(zonaOriente, r4, moto2);
        ruta3.setEstado(EstadoRuta.COMPLETADA);
        ruta3.setFechaAsignada(LocalDate.now().minusDays(1));
        Parada parada4 = new Parada("Calle 72 #9-15, Bogotá", 4.6720, -74.0500, 1, p4.getId());
        ruta3.setParadas(List.of(parada4));
        rutaRepo.save(ruta3);
        System.out.println("🗺  Rutas insertadas: 3");

        // ── PAGOS ────────────────────────────────────────────────────────────
        Pago pago1 = new Pago(p1, 25000.0, MetodoPago.NEQUI);
        pago1.setEstadoPago(EstadoPago.APROBADO);
        pago1.setReferenciaPago("REF-100001");
        pago1.setDescripcion("Pago de envío");
        pagoRepo.save(pago1);

        Pago pago2 = new Pago(p2, 18500.0, MetodoPago.TARJETA_DEBITO);
        pago2.setEstadoPago(EstadoPago.PENDIENTE);
        pago2.setReferenciaPago("REF-100002");
        pago2.setDescripcion("Pago de envío");
        pagoRepo.save(pago2);

        Pago pago3 = new Pago(p3, 42000.0, MetodoPago.EFECTIVO);
        pago3.setEstadoPago(EstadoPago.APROBADO);
        pago3.setReferenciaPago("REF-100003");
        pago3.setDescripcion("Pago de envío");
        pagoRepo.save(pago3);

        Pago pago4 = new Pago(p4, 9800.0, MetodoPago.PSE);
        pago4.setEstadoPago(EstadoPago.RECHAZADO);
        pago4.setReferenciaPago("REF-100004");
        pago4.setDescripcion("Pago de envío");
        pagoRepo.save(pago4);
        System.out.println("💳 Pagos insertados: 4");

        // ── INCIDENCIAS ──────────────────────────────────────────────────────
        Incidencia i1 = new Incidencia("El cliente no estaba en la dirección indicada.", p1, r1, TipoIncidencia.CLIENTE_AUSENTE);
        i1.setFecha(LocalDateTime.now().minusHours(3));
        incidenciaRepo.save(i1);

        Incidencia i2 = new Incidencia("El paquete llegó con daños visibles en el embalaje.", p3, r2, TipoIncidencia.PAQUETE_DANADO);
        i2.setFecha(LocalDateTime.now().minusDays(1));
        incidenciaRepo.save(i2);

        Incidencia i3 = new Incidencia("Tráfico excesivo en la Autopista Norte.", p2, r1, TipoIncidencia.TRAFICO);
        i3.setFecha(LocalDateTime.now().minusHours(1));
        incidenciaRepo.save(i3);
        System.out.println("⚠️  Incidencias insertadas: 3");

        System.out.println("\n✅ Seed completado exitosamente!");
    }
}