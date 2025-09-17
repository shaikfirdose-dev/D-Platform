package com.project.platform.directionService.controller;


import com.project.platform.directionService.dto.RouteRequest;
import com.project.platform.directionService.dto.RoutesApiResponse;
import com.project.platform.directionService.service.RouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/routes")
@RequiredArgsConstructor
public class RouteController {

    private final RouteService routeService;

    @PostMapping
    public RoutesApiResponse getBestRoutes(@RequestBody RouteRequest request) {
        return routeService.getRoutes(request);
    }
}

