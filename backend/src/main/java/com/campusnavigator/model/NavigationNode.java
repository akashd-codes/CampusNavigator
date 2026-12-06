package com.campusnavigator.model;
import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
@Document("navigation_nodes") public class NavigationNode {
 @Id private String id; private String buildingId; private String floorId; private String name; private double x; private double y; private String type="WAYPOINT";
 public NavigationNode(){} public String getId(){return id;} public void setId(String v){id=v;} public String getBuildingId(){return buildingId;} public void setBuildingId(String v){buildingId=v;}
 public String getFloorId(){return floorId;} public void setFloorId(String v){floorId=v;} public String getName(){return name;} public void setName(String v){name=v;}
 public double getX(){return x;} public void setX(double v){x=v;} public double getY(){return y;} public void setY(double v){y=v;}
 public String getType(){return type;} public void setType(String v){type=v;}
}