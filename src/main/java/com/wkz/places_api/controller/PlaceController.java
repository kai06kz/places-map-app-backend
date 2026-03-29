package com.wkz.places_api.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/places")
public class PlaceController {

    private final WebClient webClient;

    @Value("${google.maps.api-key}")
    private String googleApiKey;

    @Value("${google.maps.place-details-url}")
    private String googlePlaceDetailsUrl;

    public PlaceController(WebClient webClient) {
        this.webClient = webClient;
    }

    @GetMapping("/details/{placeId}")
    public ResponseEntity<Object> getPlaceDetails(@PathVariable(name = "placeId") String placeId) {
        log.info("[Controller] GET /api/places/details/{} - start call Google API", placeId);

        String googleUrl = googlePlaceDetailsUrl
            + "?place_id=" + placeId
            + "&fields=name,formatted_address,geometry,rating,photos"
            + "&key=" + googleApiKey;

        try {
            Object response = webClient.get()
                .uri(googleUrl)
                .retrieve()
                .bodyToMono(Object.class)
                .block();

            log.info("[Controller] getPlaceDetails - Google API done call", placeId);
            return ResponseEntity.ok(response);
        } catch (WebClientResponseException ex) {
            log.error("[Controller] Google API error, status: {}, body: {}", ex.getStatusCode(), ex.getResponseBodyAsString());
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                .body(buildError("Upstream API error", ex.getStatusCode().value()));
        } catch (Exception ex) {
            log.error("[Controller] Google API call failed", ex);
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                .body(buildError("Upstream API timeout or connection error", HttpStatus.GATEWAY_TIMEOUT.value()));
        }
    }

    private Map<String, Object> buildError(String message, int status) {
        Map<String, Object> error = new HashMap<>();
        error.put("message", message);
        error.put("status", status);
        return error;
    }
}
