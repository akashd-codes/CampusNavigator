package com.campusnavigator.model;
import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
@Document("buildings") public class Building {
 @Id private String id; private String name; private String code; private String description;
 public Building(){} public Building(String id,String name,String code,String description){this.id=id;this.name=name;this.code=code;this.description=description;}
 public String getId(){return id;} public void setId(String v){id=v;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getCode(){return code;} public void setCode(String v){code=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;}
}