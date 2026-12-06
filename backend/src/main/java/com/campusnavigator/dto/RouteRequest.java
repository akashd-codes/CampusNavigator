package com.campusnavigator.dto;
import jakarta.validation.constraints.NotBlank;
public record RouteRequest(@NotBlank String startNodeId,@NotBlank String destinationNodeId,boolean avoidStairs) {}
