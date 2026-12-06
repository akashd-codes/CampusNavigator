package com.campusnavigator.controller;
import com.campusnavigator.dto.*; import com.campusnavigator.repository.UserRepository; import com.campusnavigator.service.AuthService;
import jakarta.validation.Valid; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/api/auth") public class AuthController {
 private final AuthService auth; private final UserRepository users;
 public AuthController(AuthService a,UserRepository u){auth=a;users=u;}
 @PostMapping("/register") public Map<String,Object> register(@Valid @RequestBody RegisterRequest r){return auth.register(r);}
 @PostMapping("/login") public Map<String,Object> login(@Valid @RequestBody AuthRequest r){return auth.login(r);}
 @GetMapping("/me") public Map<String,Object> me(Authentication a){var u=users.findByEmail(a.getName()).orElseThrow();return Map.of("id",u.getId(),"name",u.getName(),"email",u.getEmail(),"role",u.getRole());}
}
