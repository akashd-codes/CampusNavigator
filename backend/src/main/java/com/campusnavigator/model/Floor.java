package com.campusnavigator.model;
import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
@Document("floors") public class Floor {
 @Id private String id; private String buildingId; private String name; private int level; private int width=1000; private int height=650;
 public Floor(){} public Floor(String id,String buildingId,String name,int level){this.id=id;this.buildingId=buildingId;this.name=name;this.level=level;}
 public String getId(){return id;} public void setId(String v){id=v;} public String getBuildingId(){return buildingId;} public void setBuildingId(String v){buildingId=v;}
 public String getName(){return name;} public void setName(String v){name=v;} public int getLevel(){return level;} public void setLevel(int v){level=v;}
 public int getWidth(){return width;} public void setWidth(int v){width=v;} public int getHeight(){return height;} public void setHeight(int v){height=v;}
}