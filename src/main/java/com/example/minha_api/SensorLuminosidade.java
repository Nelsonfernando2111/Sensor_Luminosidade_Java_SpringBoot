package com.example.minha_api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Random;

public class SensorLuminosidade {

    public static void main(String[] args) throws Exception {

        HttpClient client = HttpClient.newHttpClient();
        Random random = new Random();

        System.out.println("=== Sensor de Luminosidade Iniciado ===");
        System.out.println("Enviando dados para o servidor...\n");

        for (int i = 1; i <= 5; i++) {
            int luminosidade = random.nextInt(101); // 0 a 100

            String estado;
            if (luminosidade <= 30) {
                estado = "Escuro";
            } else if (luminosidade <= 70) {
                estado = "Moderado";
            } else {
                estado = "Claro";
            }

            String dado = String.format(java.util.Locale.US,
                "{\"leitura\": %d, \"luminosidade\": %d, \"estado\": \"%s\"}",
                i, luminosidade, estado
            );

            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/sensor/dados"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(dado))
                .build();

            HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());

            System.out.println("Leitura " + i + " enviada:");
            System.out.println("  Luminosidade: " + luminosidade + "%");
            System.out.println("  Estado: " + estado);
            System.out.println("  Resposta: " + response.body());
            System.out.println();

            Thread.sleep(2000);
        }

        System.out.println("=== Envio concluido! ===");
    }
}