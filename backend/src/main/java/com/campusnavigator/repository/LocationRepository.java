package com.campusnavigator.repository;
import com.campusnavigator.model.Location; import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;
public interface LocationRepository extends MongoRepository<Location, String> {

}
