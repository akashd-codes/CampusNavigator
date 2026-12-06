package com.campusnavigator.controller;
import com.campusnavigator.model.*; import com.campusnavigator.repository.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api") public class CatalogController {
 private final BuildingRepository b;private final FloorRepository f;private final LocationRepository l;private final NavigationNodeRepository n;private final NavigationEdgeRepository e;
 public CatalogController(BuildingRepository b,FloorRepository f,LocationRepository l,NavigationNodeRepository n,NavigationEdgeRepository e){this.b=b;this.f=f;this.l=l;this.n=n;this.e=e;}
 @GetMapping("/buildings") public List<Building> buildings(){return b.findAll();}
 @GetMapping("/floors") public List<Floor> floors(){return f.findAll();}
 @GetMapping("/locations") public List<Location> locations(){return l.findAll();}
 @GetMapping("/locations/{id}") public Location location(@PathVariable String id){return l.findById(id).orElseThrow();}
 @GetMapping("/navigation/nodes") public List<NavigationNode> nodes(){return n.findAll();}
 @GetMapping("/navigation/edges") public List<NavigationEdge> edges(){return e.findAll();}
}
