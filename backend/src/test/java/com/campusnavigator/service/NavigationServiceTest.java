package com.campusnavigator.service;
import com.campusnavigator.model.*;import com.campusnavigator.repository.*;import org.junit.jupiter.api.Test;import java.util.*;
import static org.junit.jupiter.api.Assertions.*;import static org.mockito.Mockito.*;
class NavigationServiceTest {
 @Test void findsShortestPathAndReturnsDirections(){
  NavigationNodeRepository nr=mock(NavigationNodeRepository.class);NavigationEdgeRepository er=mock(NavigationEdgeRepository.class);FloorRepository fr=mock(FloorRepository.class);
  NavigationNode a=node("a","f1",0),b=node("b","f1",1),c=node("c","f2",2);
  when(nr.findAll()).thenReturn(List.of(a,b,c));when(fr.findAll()).thenReturn(List.of(new Floor("f1","b","Ground",0),new Floor("f2","b","First",1)));
  when(er.findAll()).thenReturn(List.of(edge("a","b",5,"WALK"),edge("b","c",7,"LIFT"),edge("a","c",30,"WALK")));
  var result=new NavigationService(nr,er,fr).route("a","c",false);
  assertEquals(List.of("a","b","c"),result.get("nodeIds"));assertEquals(12.0,result.get("distanceMeters"));assertEquals(2,((List<?>)result.get("directions")).size());
 }
 @Test void avoidStairsExcludesStairEdges(){
  NavigationNodeRepository nr=mock(NavigationNodeRepository.class);NavigationEdgeRepository er=mock(NavigationEdgeRepository.class);FloorRepository fr=mock(FloorRepository.class);
  when(nr.findAll()).thenReturn(List.of(node("a","f",0),node("b","f",1)));when(fr.findAll()).thenReturn(List.of(new Floor("f","b","Ground",0)));
  when(er.findAll()).thenReturn(List.of(edge("a","b",2,"STAIRS")));
  assertThrows(IllegalArgumentException.class,()->new NavigationService(nr,er,fr).route("a","b",true));
 }
 private NavigationNode node(String id,String floor,double x){NavigationNode n=new NavigationNode();n.setId(id);n.setFloorId(floor);n.setName(id);n.setX(x);return n;}
 private NavigationEdge edge(String a,String b,double d,String t){NavigationEdge e=new NavigationEdge();e.setFromNodeId(a);e.setToNodeId(b);e.setDistanceMeters(d);e.setTransitionType(t);return e;}
}
