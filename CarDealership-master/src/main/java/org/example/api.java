package org.example;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.pluralsight.dealership.model.Vehicle;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.util.List;
import java.util.Optional;

public class ApiClient {
    private final HttpClient http;
    private final String baseUrl;
    private final Gson gson;

    public ApiClient(String baseUrl) {
        this.baseUrl = baseUrl;
        this.http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();
        this.gson = new Gson();
    }

    public List<Vehicle> searchVehicles(String queryParams) throws IOException, InterruptedException {
        String url = baseUrl + "/vehicles" + (queryParams==null||queryParams.isBlank() ? "" : "?" + queryParams);
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().header("Accept","application/json").build();
        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) throw new IOException("Failed to load vehicles: " + response.body());
        Type listType = new TypeToken<List<Vehicle>>(){}.getType();
        return gson.fromJson(response.body(), listType);
    }

    public Optional<Vehicle> getVehicleById(int id) throws IOException, InterruptedException {
        String url = String.format("%s/vehicles/%d", baseUrl, id);
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
        HttpResponse<String> resp = http.send(request, HttpResponse.BodyHandlers.ofString());
        if (resp.statusCode() == 200) {
            Vehicle v = gson.fromJson(resp.body(), Vehicle.class);
            return Optional.of(v);
        }
        return Optional.empty();
    }

    public <T> T postJson(String endpoint, Object payload, Class<T> responseType) throws IOException, InterruptedException {
        String url = baseUrl + endpoint;
        String json = gson.toJson(payload);
        HttpRequest req = HttpRequest.newBuilder().uri(URI.create(url)).header("Content-Type","application/json").POST(HttpRequest.BodyPublishers.ofString(json)).build();
        HttpResponse<String> r = http.send(req, HttpResponse.BodyHandlers.ofString());
        if (r.statusCode()==200 || r.statusCode()==201) return gson.fromJson(r.body(), responseType);
        throw new IOException("Failed: " + r.statusCode() + " " + r.body());
    }

    public boolean deleteVehicle(int id) throws IOException, InterruptedException {
        String url = String.format("%s/vehicles/%d", baseUrl, id);
        HttpRequest req = HttpRequest.newBuilder().uri(URI.create(url)).DELETE().build();
        HttpResponse<String> r = http.send(req, HttpResponse.BodyHandlers.ofString());
        return r.statusCode() == 204 || r.statusCode() == 200;
    }
}
