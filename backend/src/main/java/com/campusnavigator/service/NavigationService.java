package com.campusnavigator.service;
import com.campusnavigator.model.*; import com.campusnavigator.repository.*; import org.springframework.stereotype.Service; import java.util.*;
@Service public class NavigationService {
 private final NavigationNodeRepository nodes; private final NavigationEdgeRepository edges; private final FloorRepository floors;
 public NavigationService(NavigationNodeRepository n,NavigationEdgeRepository e,FloorRepository f){nodes=n;edges=e;floors=f;}
 public Map<String,Object> route(String start,String end,boolean avoidStairs){
  Map<String,NavigationNode> byId=new HashMap<>();nodes.findAll().forEach(n->byId.put(n.getId(),n));
  if(!byId.containsKey(start)||!byId.containsKey(end))throw new IllegalArgumentException("Start or destination node does not exist");
  Map<String,List<Step>> graph=new HashMap<>();
  for(NavigationEdge e:edges.findAll()){
   if(avoidStairs&&"STAIRS".equalsIgnoreCase(e.getTransitionType()))continue;
   graph.computeIfAbsent(e.getFromNodeId(),k->new ArrayList<>()).add(new Step(e.getToNodeId(),e.getDistanceMeters(),e.getTransitionType()));
   graph.computeIfAbsent(e.getToNodeId(),k->new ArrayList<>()).add(new Step(e.getFromNodeId(),e.getDistanceMeters(),e.getTransitionType()));
  }
  Map<String,Double> dist=new HashMap<>();Map<String,String> prev=new HashMap<>();Map<String,String> via=new HashMap<>();
  PriorityQueue<Entry> q=new PriorityQueue<>(Comparator.comparingDouble(Entry::distance));dist.put(start,0d);q.add(new Entry(start,0));
  while(!q.isEmpty()){Entry cur=q.poll();if(cur.distance()>dist.getOrDefault(cur.id(),Double.POSITIVE_INFINITY))continue;if(cur.id().equals(end))break;
   for(Step s:graph.getOrDefault(cur.id(),List.of())){double nd=cur.distance()+s.distance();if(nd<dist.getOrDefault(s.to(),Double.POSITIVE_INFINITY)){dist.put(s.to(),nd);prev.put(s.to(),cur.id());via.put(s.to(),s.type());q.add(new Entry(s.to(),nd));}}
  }
  if(!dist.containsKey(end))throw new IllegalArgumentException("No accessible route found between these locations");
  List<String> ids=new ArrayList<>();for(String at=end;at!=null;at=prev.get(at))ids.add(at);Collections.reverse(ids);
  List<NavigationNode> path=ids.stream().map(byId::get).toList();List<Floor> allFloors=floors.findAll();
  Map<String,String> floorNames=new HashMap<>();allFloors.forEach(f->floorNames.put(f.getId(),f.getName()));
  List<Map<String,Object>> directions=new ArrayList<>();
  for(int i=1;i<path.size();i++){NavigationNode a=path.get(i-1),b=path.get(i);String type=via.get(b.getId());
   String instruction= !a.getFloorId().equals(b.getFloorId()) ? ("Take the "+("LIFT".equalsIgnoreCase(type)?"lift":"stairs")+" from "+floorNames.getOrDefault(a.getFloorId(),"current floor")+" to "+floorNames.getOrDefault(b.getFloorId(),"next floor")) : "Continue along the corridor";
   directions.add(Map.of("from",a.getName(),"to",b.getName(),"instruction",instruction,"transitionType",type,"distanceMeters",distance(a,b)));
  }
  return Map.of("nodes",path,"nodeIds",ids,"distanceMeters",Math.round(dist.get(end)*10.0)/10.0,"estimatedMinutes",Math.max(1,Math.ceil(dist.get(end)/75.0)),"directions",directions,"floorNames",floorNames);
 }
 private double distance(NavigationNode a,NavigationNode b){return Math.hypot(a.getX()-b.getX(),a.getY()-b.getY());}
 private record Step(String to,double distance,String type){} private record Entry(String id,double distance){}
}
