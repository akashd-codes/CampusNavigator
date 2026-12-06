package com.campusnavigator.config;
import com.campusnavigator.model.*;import com.campusnavigator.repository.*;import org.springframework.boot.CommandLineRunner;import org.springframework.context.annotation.Bean;import org.springframework.context.annotation.Configuration;import java.util.*;
@Configuration public class SeedData {
 @Bean CommandLineRunner seed(BuildingRepository br,FloorRepository fr,LocationRepository lr,NavigationNodeRepository nr,NavigationEdgeRepository er,com.campusnavigator.repository.FacultyRepository facultyRepo){return args->{
  if(br.count()>0)return;
  Building b=br.save(new Building(null,"PJ Block","PJ","Configurable demonstration layout — not surveyed campus geometry"));
  String[] names={"Basement","Ground Floor","First Floor","Second Floor"};List<Floor> fs=new ArrayList<>();
  for(int i=0;i<4;i++)fs.add(fr.save(new Floor(null,b.getId(),names[i],i-1)));
  String[][] labels={{"Parking","Store","Electrical Room"},{"Main Lobby","Admission Block","Auditorium","Classroom G1","Lab G1","Main Gate","Back Gate"},{"Faculty Cabins","Classroom 101","Computer Lab","Library"},{"Classroom 201","Electronics Lab","Seminar Hall"}};
  List<NavigationNode> all=new ArrayList<>();
  for(int f=0;f<4;f++){int idx=0;for(String label:labels[f]){
   NavigationNode n=new NavigationNode();
   n.setBuildingId(b.getId());
   n.setFloorId(fs.get(f).getId());
   n.setName(label);
   n.setType(label.toLowerCase().contains("lift")?"LIFT":label.toLowerCase().contains("stair")?"STAIRS":"ROOM");
   double x;
   double y;
   if(f==0){x=180+idx*300;y=250;}
   else if(f==1){x=160+(idx%3)*260;y=170+(idx/3)*210;}
   else if(f==2){x=100+(idx%2)*650;y=160+(idx/2)*250;}
   else{x=160+(idx%4)*230;y=160+(idx/4)*300;}
   n.setX(x);
   n.setY(y);
   all.add(nr.save(n));
   idx++;
  }}
  // Add explicit vertical connectors at the same illustrative map coordinates.
  List<NavigationNode> connectors=new ArrayList<>();
  for(int f=0;f<4;f++){NavigationNode n=new NavigationNode();n.setBuildingId(b.getId());n.setFloorId(fs.get(f).getId());n.setName("Lift");n.setType("LIFT");n.setX(850);n.setY(320);connectors.add(nr.save(n));}
  for(int f=0;f<4;f++){NavigationNode n=new NavigationNode();n.setBuildingId(b.getId());n.setFloorId(fs.get(f).getId());n.setName("Staircase");n.setType("STAIRS");n.setX(850);n.setY(500);connectors.add(nr.save(n));}
  for(int f=0;f<4;f++){
   String currentFloorId=fs.get(f).getId();
   List<NavigationNode> floorNodes=all.stream().filter(n->n.getFloorId().equals(currentFloorId)).toList();
   for(int i=0;i<floorNodes.size();i++){NavigationNode n=floorNodes.get(i);NavigationNode c=connectors.get(f);edge(er,n,c,Math.max(5,Math.hypot(n.getX()-c.getX(),n.getY()-c.getY())/10),"WALK");if(i+1<floorNodes.size())edge(er,n,floorNodes.get(i+1),8,"WALK");}
  }
  for(int f=0;f<3;f++){edge(er,connectors.get(f),connectors.get(f+1),12,"LIFT");edge(er,connectors.get(f+4),connectors.get(f+5),15,"STAIRS");}
  for(NavigationNode n:all){Location l=new Location();l.setName(n.getName());l.setCategory(n.getType());l.setBuildingId(b.getId());l.setFloorId(n.getFloorId());l.setNodeId(n.getId());l.setDescription("Sample PJ Block destination. Verify its real-world position before deployment.");lr.save(l);}
  NavigationNode cabin=all.stream().filter(n->n.getName().equals("Faculty Cabins")).findFirst().orElse(all.get(0));
  String[][] sample={{"Dr. Ananya Rao","Computer Science and Engineering","Associate Professor","AVAILABLE"},{"Prof. Kiran Kumar","Electronics and Communication Engineering","Assistant Professor","BUSY"},{"Dr. Meera Shah","Information Science and Engineering","Professor","UNKNOWN"}};
  String cabinLocation=lr.findAll().stream().filter(l->l.getNodeId().equals(cabin.getId())).findFirst().map(Location::getId).orElse(null);
  for(String[] row:sample){Faculty f=new Faculty();f.setName(row[0]);f.setDepartment(row[1]);f.setDesignation(row[2]);f.setAvailability(row[3]);f.setCabinNodeId(cabin.getId());f.setCabinLocationId(cabinLocation);f.setOfficeHours("Monday–Friday, 10:00 AM–4:00 PM");facultyRepo.save(f);}
 };}
 private void edge(NavigationEdgeRepository r,NavigationNode a,NavigationNode b,double d,String t){NavigationEdge e=new NavigationEdge();e.setFromNodeId(a.getId());e.setToNodeId(b.getId());e.setDistanceMeters(d);e.setTransitionType(t);r.save(e);}
}
