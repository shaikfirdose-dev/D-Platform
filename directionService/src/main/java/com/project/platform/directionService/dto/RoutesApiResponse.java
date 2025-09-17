package com.project.platform.directionService.dto;


import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoutesApiResponse {
    private String source;
    private String destination;
    private List<RouteResponse> routes;
}

