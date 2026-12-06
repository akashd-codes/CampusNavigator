package com.campusnavigator.controller;
import com.campusnavigator.model.*; import com.campusnavigator.repository.*; import org.springframework.web.bind.annotation.*; import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.*;
@RestController @RequestMapping("/api/admin") public class AdminController {
 private final BuildingRepository buildings; private final FloorRepository floors; private final LocationRepository locations; private final NavigationNodeRepository nodes; private final NavigationEdgeRepository edges; private final UserRepository users; private final PasswordEncoder encoder;
 public AdminController(BuildingRepository b,FloorRepository f,LocationRepository l,NavigationNodeRepository n,NavigationEdgeRepository e,UserRepository u,PasswordEncoder p){buildings=b;floors=f;locations=l;nodes=n;edges=e;users=u;encoder=p;}
 @GetMapping("/buildings") public List<Building> buildings(){return buildings.findAll();}
 @PostMapping("/buildings") public Building add(@RequestBody Building x){x.setId(null);return buildings.save(x);}
 @PutMapping("/buildings/{id}") public Building update(@PathVariable String id,@RequestBody Building x){x.setId(id);return buildings.save(x);}
 @DeleteMapping("/buildings/{id}") public void delete(@PathVariable String id){buildings.deleteById(id);}
 @GetMapping("/floors") public List<Floor> floors(){return floors.findAll();}
 @PostMapping("/floors") public Floor add(@RequestBody Floor x){x.setId(null);return floors.save(x);}
 @PutMapping("/floors/{id}") public Floor update(@PathVariable String id,@RequestBody Floor x){x.setId(id);return floors.save(x);}
 @DeleteMapping("/floors/{id}") public void deleteFloor(@PathVariable String id){floors.deleteById(id);}
 @GetMapping("/locations") public List<Location> locations(){return locations.findAll();}
 @PostMapping("/locations") public Location add(@RequestBody Location x){x.setId(null);return locations.save(x);}
 @PutMapping("/locations/{id}") public Location updateLocation(@PathVariable String id,@RequestBody Location x){x.setId(id);return locations.save(x);}
 @DeleteMapping("/locations/{id}") public void deleteLocation(@PathVariable String id){locations.deleteById(id);}
 @GetMapping("/nodes") public List<NavigationNode> nodes(){return nodes.findAll();}
 @PostMapping("/nodes") public NavigationNode add(@RequestBody NavigationNode x){x.setId(null);return nodes.save(x);}
 @PutMapping("/nodes/{id}") public NavigationNode updateNode(@PathVariable String id,@RequestBody NavigationNode x){x.setId(id);return nodes.save(x);}
 @DeleteMapping("/nodes/{id}") public void deleteNode(@PathVariable String id){nodes.deleteById(id);}
 @GetMapping("/edges") public List<NavigationEdge> edges(){return edges.findAll();}
 @PostMapping("/edges") public NavigationEdge add(@RequestBody NavigationEdge x){x.setId(null);return edges.save(x);}
 @PutMapping("/edges/{id}") public NavigationEdge updateEdge(@PathVariable String id,@RequestBody NavigationEdge x){x.setId(id);return edges.save(x);}
 @DeleteMapping("/edges/{id}") public void deleteEdge(@PathVariable String id){edges.deleteById(id);}
 @GetMapping("/users") public List<Map<String,Object>> userList(){return users.findAll().stream().map(u->Map.<String,Object>of("id",u.getId(),"name",u.getName(),"email",u.getEmail(),"role",u.getRole())).toList();}
 @PutMapping("/users/{id}/role") public Map<String,Object> role(@PathVariable String id,@RequestBody Map<String,String> body){User u=users.findById(id).orElseThrow();String r=body.get("role");if(!List.of("STUDENT","ADMIN").contains(r))throw new IllegalArgumentException("Unsupported role");u.setRole(r);users.save(u);return Map.of("id",u.getId(),"email",u.getEmail(),"role",u.getRole());}
 @DeleteMapping("/users/{id}") public void deleteUser(@PathVariable String id){users.deleteById(id);}
}
