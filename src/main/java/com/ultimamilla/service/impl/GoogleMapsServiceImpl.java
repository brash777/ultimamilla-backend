package com.ultimamilla.service.impl;

import com.ultimamilla.dto.RutaOptimizadaDTO;
import com.ultimamilla.service.GoogleMapsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Map;

/**
 * Integración con Google Maps Directions API y Geocoding API.
 * Consulta rutas y coordenadas para optimizar las entregas.
 */
@Service
public class GoogleMapsServiceImpl implements GoogleMapsService {

    private static final Logger log = LoggerFactory.getLogger(GoogleMapsServiceImpl.class);

    private final RestTemplate restTemplate;

    @org.springframework.beans.factory.annotation.Autowired
    public GoogleMapsServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Value("${google.maps.api.key}")
    private String apiKey;

    @Value("${google.maps.directions.url}")
    private String directionsUrl;

    @Value("${google.maps.geocode.url}")
    private String geocodeUrl;

    @Override
    @SuppressWarnings("unchecked")
    public RutaOptimizadaDTO calcularRuta(String origen, String destino) {
        RutaOptimizadaDTO resultado = new RutaOptimizadaDTO();
        resultado.setOrigen(origen);
        resultado.setDestino(destino);

        try {
            String url = UriComponentsBuilder.fromHttpUrl(directionsUrl)
                    .queryParam("origin", origen)
                    .queryParam("destination", destino)
                    .queryParam("key", apiKey)
                    .queryParam("language", "es")
                    .build()
                    .toUriString();

            Map<String, Object> response = restTemplate.getForObject(url, Map.class);

            if (response != null && "OK".equals(response.get("status"))) {
                List<Map<String, Object>> routes = (List<Map<String, Object>>) response.get("routes");
                if (routes != null && !routes.isEmpty()) {
                    Map<String, Object> legs = ((List<Map<String, Object>>)
                            routes.get(0).get("legs")).get(0);

                    Map<String, Object> distance = (Map<String, Object>) legs.get("distance");
                    Map<String, Object> duration = (Map<String, Object>) legs.get("duration");

                    resultado.setDistanciaTexto((String) distance.get("text"));
                    resultado.setDistanciaMetros(((Number) distance.get("value")).longValue());
                    resultado.setDuracionTexto((String) duration.get("text"));
                    resultado.setDuracionSegundos(((Number) duration.get("value")).longValue());
                    resultado.setEstado("OK");
                }
            } else {
                resultado.setEstado(response != null ? (String) response.get("status") : "ERROR");
            }
        } catch (Exception e) {
            log.error("Error consultando Google Maps Directions API: {}", e.getMessage());
            resultado.setEstado("ERROR");
        }

        return resultado;
    }

    @Override
    @SuppressWarnings("unchecked")
    public double[] geocodificarDireccion(String direccion) {
        try {
            String url = UriComponentsBuilder.fromHttpUrl(geocodeUrl)
                    .queryParam("address", direccion)
                    .queryParam("key", apiKey)
                    .queryParam("language", "es")
                    .build()
                    .toUriString();

            Map<String, Object> response = restTemplate.getForObject(url, Map.class);

            if (response != null && "OK".equals(response.get("status"))) {
                List<Map<String, Object>> results = (List<Map<String, Object>>) response.get("results");
                if (results != null && !results.isEmpty()) {
                    Map<String, Object> geometry = (Map<String, Object>) results.get(0).get("geometry");
                    Map<String, Object> location = (Map<String, Object>) geometry.get("location");
                    double lat = ((Number) location.get("lat")).doubleValue();
                    double lng = ((Number) location.get("lng")).doubleValue();
                    return new double[]{lat, lng};
                }
            }
        } catch (Exception e) {
            log.error("Error geocodificando dirección '{}': {}", direccion, e.getMessage());
        }
        return new double[]{0.0, 0.0};
    }

    @Override
    public List<String> optimizarOrdenParadas(List<String> direcciones) {
        // En una implementación real se usaría el Waypoint Optimization de Google Maps.
        // Aquí se devuelve el mismo orden como base funcional.
        log.info("Optimización de {} paradas solicitada (requiere Google Maps Waypoint Optimization)", direcciones.size());
        return direcciones;
    }
}
