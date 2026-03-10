
package com.currency.service;

import com.currency.model.ExchangeResponse;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CurrencyService {

    private static final String API_KEY = "5f7e6ec8a3041f51c55478d1";
    private static final String URL = "https://v6.exchangerate-api.com/v6/";

    public ExchangeResponse getRates(String baseCurrency) {

        try {

            String endpoint = URL + API_KEY + "/latest/" + baseCurrency;

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endpoint))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            Gson gson = new Gson();

            return gson.fromJson(response.body(), ExchangeResponse.class);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error consultando API", e);
        }
    }

}
