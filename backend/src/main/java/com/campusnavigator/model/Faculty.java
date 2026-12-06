package com.campusnavigator.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Document("faculties") public class Faculty {
 @Id private String id; private String name; private String department; private String designation; private String email; private String availability="UNKNOWN"; private String cabinLocationId; private String cabinNodeId; private String officeHours;
 public Faculty(){} public String getId(){return id;} public void setId(String v){id=v;} public String getName(){return name;} public void setName(String v){name=v;} public String getDepartment(){return department;} public void setDepartment(String v){department=v;} public String getDesignation(){return designation;} public void setDesignation(String v){designation=v;} public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getAvailability(){return availability;} public void setAvailability(String v){availability=v;} public String getCabinLocationId(){return cabinLocationId;} public void setCabinLocationId(String v){cabinLocationId=v;} public String getCabinNodeId(){return cabinNodeId;} public void setCabinNodeId(String v){cabinNodeId=v;} public String getOfficeHours(){return officeHours;} public void setOfficeHours(String v){officeHours=v;}
}
