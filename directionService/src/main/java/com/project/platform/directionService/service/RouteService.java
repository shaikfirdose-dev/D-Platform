package com.project.platform.directionService.service;


import com.project.platform.directionService.dto.RouteRequest;
import com.project.platform.directionService.dto.RouteResponse;
import com.project.platform.directionService.dto.RoutesApiResponse;
import com.project.platform.directionService.entity.RouteSearch;
import com.project.platform.directionService.repository.RouteSearchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class RouteService {

    private final RouteSearchRepository repository;
    private final WebClient googleMapsWebClient; // injected from config

    @Value("${google.maps.api.key}")
    private String apiKey;

    public RoutesApiResponse getRoutes(RouteRequest request) {
        Map<String, Object> response = googleMapsWebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("origin", request.getSource())
                        .queryParam("destination", request.getDestination())
                        .queryParam("alternatives", "true")
                        .queryParam("key", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        List<Map<String, Object>> routesJson = (List<Map<String, Object>>) response.get("routes");
        List<RouteResponse> routeResponses = new ArrayList<>();

        for (Map<String, Object> route : routesJson) {
            String summary = (String) route.get("summary");

            Map<String, Object> leg = ((List<Map<String, Object>>) route.get("legs")).get(0);
            String distance = (String) ((Map<String, Object>) leg.get("distance")).get("text");
            String duration = (String) ((Map<String, Object>) leg.get("duration")).get("text");

            routeResponses.add(RouteResponse.builder()
                    .summary(summary)
                    .distance(distance)
                    .duration(duration)
                    .build());
        }

        // Pick best route (first one from Google API)
        RouteResponse bestRoute = routeResponses.get(0);

        repository.save(RouteSearch.builder()
                .source(request.getSource())
                .destination(request.getDestination())
                .bestRoute(bestRoute.getSummary())
                .distance(bestRoute.getDistance())
                .duration(bestRoute.getDuration())
                .searchedAt(LocalDateTime.now())
                .build());

        return RoutesApiResponse.builder()
                .source(request.getSource())
                .destination(request.getDestination())
                .routes(routeResponses)
                .build();
    }
}
