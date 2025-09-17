package com.project.platform.directionService.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RouteResponse {
    private String summary;
    private String distance;
    private String duration;
}
