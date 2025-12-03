package com.mongo.MongoDBConnection.Model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class Product {

    private int id;
    private String name;
    private String subject;
    private int age;
    private long phno;
}
