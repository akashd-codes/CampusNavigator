package com.campusnavigator.repository;
import com.campusnavigator.model.Building; import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;
public interface BuildingRepository extends MongoRepository<Building, String> {

}
