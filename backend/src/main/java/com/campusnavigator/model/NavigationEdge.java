package com.campusnavigator.model;
import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
@Document("navigation_edges") public class NavigationEdge {
 @Id private String id; private String fromNodeId; private String toNodeId; private double distanceMeters; private String transitionType="WALK"; private boolean accessible=true;
 public NavigationEdge(){} public String getId(){return id;} public void setId(String v){id=v;} public String getFromNodeId(){return fromNodeId;} public void setFromNodeId(String v){fromNodeId=v;}
 public String getToNodeId(){return toNodeId;} public void setToNodeId(String v){toNodeId=v;} public double getDistanceMeters(){return distanceMeters;} public void setDistanceMeters(double v){distanceMeters=v;}
 public String getTransitionType(){return transitionType;} public void setTransitionType(String v){transitionType=v;} public boolean isAccessible(){return accessible;} public void setAccessible(boolean v){accessible=v;}
}