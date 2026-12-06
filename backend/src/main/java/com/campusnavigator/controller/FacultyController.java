package com.campusnavigator.controller;
import com.campusnavigator.model.Faculty; import com.campusnavigator.repository.FacultyRepository; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api") public class FacultyController {
 private final FacultyRepository repo; public FacultyController(FacultyRepository r){repo=r;}
 @GetMapping("/faculties") public List<Faculty> all(){return repo.findAll();}
 @GetMapping("/faculties/{id}") public Faculty one(@PathVariable String id){return repo.findById(id).orElseThrow();}
 @PostMapping("/admin/faculties") public Faculty create(@RequestBody Faculty f){validate(f);f.setId(null);return repo.save(f);}
 @PutMapping("/admin/faculties/{id}") public Faculty update(@PathVariable String id,@RequestBody Faculty f){validate(f);f.setId(id);return repo.save(f);}
 @DeleteMapping("/admin/faculties/{id}") public void delete(@PathVariable String id){repo.deleteById(id);}
 private void validate(Faculty f){if(f.getName()==null||f.getName().isBlank())throw new IllegalArgumentException("Faculty name is required");if(f.getCabinNodeId()==null||f.getCabinNodeId().isBlank())throw new IllegalArgumentException("Cabin navigation node is required");if(f.getAvailability()==null||!Set.of("AVAILABLE","BUSY","OUT_OF_OFFICE","UNKNOWN").contains(f.getAvailability()))throw new IllegalArgumentException("Invalid availability status");}
}
