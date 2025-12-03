package com.mongo.MongoDBConnection.Model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Document(collection = "Student")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

        @Id
        private ObjectId id;

        private String name;
        @Field(name = "mail")
        private String email;

        private List<Address> addresses;
    }
