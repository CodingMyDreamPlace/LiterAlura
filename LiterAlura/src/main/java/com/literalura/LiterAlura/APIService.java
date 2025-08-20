// src/main/java/com/literalura/service/APIService.java
package com.literalura.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.literalura.model.Libro;
import org.springframework.stereotype.Service;

@Service
public class APIService {
    private static final String API_URL = "https://gutendex.com/books/";
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public Libro buscarLibroPorTitulo(String titulo) throws Exception {
        String url = API_URL + "?search=" + titulo.replace(" ", "%20");
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(
            request, HttpResponse.BodyHandlers.ofString()
        );

        // Procesar respuesta y extraer el primer libro
        String json = response.body();
        // Implementar lógica de mapeo con Jackson
        return mapper.readValue(json, Libro.class);
    }
}
