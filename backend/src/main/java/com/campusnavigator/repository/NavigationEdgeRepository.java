package com.campusnavigator.repository;
import com.campusnavigator.model.NavigationEdge; import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;
public interface NavigationEdgeRepository extends MongoRepository<NavigationEdge, String> {

}
