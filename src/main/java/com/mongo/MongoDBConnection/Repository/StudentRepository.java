package com.mongo.MongoDBConnection.Repository;

import com.mongo.MongoDBConnection.Model.Student;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepository extends MongoRepository<Student, ObjectId> {
}
