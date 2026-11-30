package com.example.insw.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

/**
 * Servicio encargado de obtener el tipo de cambio EUR/USD
 * mediante la API externa Frankfurter. https://frankfurter.dev/
 *
 * Se realiza una peticion HTTP GET y se extrae el campo "rate"
 * de la respuesta JSON utilizando Jackson.
 *
 * La consulta se realiza cada vez que se visualiza un pedido,
 * obteniendo el ultimo tipo de cambio publicado disponible
 * y evitando utilizar un valor constante.
 *
 * Si se produce un error durante la consulta, se lanza una
 * excepcion que sera gestionada por OrderController.
 */

public class ExchangeRate {

    private static final String API_URL = "https://api.frankfurter.dev/v2/rate/EUR/USD";

    public double getExchangeRate() throws Exception {

        // Crear cliente HTTP
        HttpClient client = HttpClient.newHttpClient();

        // Realizar peticion a la API
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new Exception("Error al consultar la API");
        }

        // Leer la respuesta JSON
        ObjectMapper lector = new ObjectMapper();
        JsonNode json = lector.readTree(response.body());

        double rate = json.path("rate").asDouble();

        if (!Double.isFinite(rate) || rate <= 0) {
            throw new Exception("Tipo de cambio no valido");
        }

        return rate;
    }
}