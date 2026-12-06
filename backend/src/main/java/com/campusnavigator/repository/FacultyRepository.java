package com.campusnavigator.repository;
import com.campusnavigator.model.Faculty; import org.springframework.data.mongodb.repository.MongoRepository;
public interface FacultyRepository extends MongoRepository<Faculty,String> {}
