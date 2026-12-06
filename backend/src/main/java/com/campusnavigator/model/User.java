package com.campusnavigator.model;
import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.Email; import jakarta.validation.constraints.NotBlank;
@Document("users") public class User {
 @Id private String id; @NotBlank private String name; @Email @NotBlank private String email;
 private String password; private String role="STUDENT";
 public User(){} public String getId(){return id;} public void setId(String v){id=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public String getRole(){return role;} public void setRole(String v){role=v;}
}