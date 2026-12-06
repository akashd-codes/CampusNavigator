package com.campusnavigator.repository;
import com.campusnavigator.model.Floor; import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;
public interface FloorRepository extends MongoRepository<Floor, String> {

}
