package com.campusnavigator.repository;
import com.campusnavigator.model.NavigationNode; import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;
public interface NavigationNodeRepository extends MongoRepository<NavigationNode, String> {

}
