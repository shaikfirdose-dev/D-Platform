package com.project.platform.directionService.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "route_searches")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RouteSearch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String source;
    @Column(nullable = false)
    private String destination;
    private String bestRoute;
    private String distance;
    private String duration;
    private LocalDateTime searchedAt;
}


