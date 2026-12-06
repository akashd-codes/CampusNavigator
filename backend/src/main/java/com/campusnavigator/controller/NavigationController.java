package com.campusnavigator.controller;
import com.campusnavigator.dto.RouteRequest;import com.campusnavigator.service.NavigationService;import jakarta.validation.Valid;import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/api/navigation") public class NavigationController {
 private final NavigationService service;public NavigationController(NavigationService s){service=s;}
 @PostMapping("/route") public Map<String,Object> route(@Valid @RequestBody RouteRequest r){return service.route(r.startNodeId(),r.destinationNodeId(),r.avoidStairs());}
}
