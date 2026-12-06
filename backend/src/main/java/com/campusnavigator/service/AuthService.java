package com.campusnavigator.service;
import com.campusnavigator.dto.*; import com.campusnavigator.model.User; import com.campusnavigator.repository.UserRepository; import com.campusnavigator.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service; import java.util.Map;
@Service public class AuthService {
 private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthService(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 public Map<String,Object> register(RegisterRequest r){
  if(users.existsByEmail(r.email().toLowerCase()))throw new IllegalArgumentException("Email is already registered");
  User u=new User();u.setName(r.name());u.setEmail(r.email().toLowerCase());u.setPassword(encoder.encode(r.password()));u.setRole("STUDENT");users.save(u);return response(u);
 }
 public Map<String,Object> login(AuthRequest r){
  User u=users.findByEmail(r.email().toLowerCase()).orElseThrow(()->new IllegalArgumentException("Invalid email or password"));
  if(!encoder.matches(r.password(),u.getPassword()))throw new IllegalArgumentException("Invalid email or password");return response(u);
 }
 public Map<String,Object> response(User u){return Map.of("token",jwt.generate(u.getEmail(),u.getRole()),"user",Map.of("id",u.getId(),"name",u.getName(),"email",u.getEmail(),"role",u.getRole()));}
}
