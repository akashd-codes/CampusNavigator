package com.campusnavigator.model;
import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
@Document("locations") public class Location {
 @Id private String id; private String name; private String category; private String buildingId; private String floorId; private String nodeId; private String description;
 public Location(){} public String getId(){return id;} public void setId(String v){id=v;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;} public String getBuildingId(){return buildingId;} public void setBuildingId(String v){buildingId=v;}
 public String getFloorId(){return floorId;} public void setFloorId(String v){floorId=v;} public String getNodeId(){return nodeId;} public void setNodeId(String v){nodeId=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
}