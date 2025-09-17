package com.project.platform.directionService.repository;

import com.project.platform.directionService.entity.RouteSearch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RouteSearchRepository extends JpaRepository<RouteSearch, Long> {
}
