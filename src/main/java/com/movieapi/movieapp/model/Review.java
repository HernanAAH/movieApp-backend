package com.movieapi.movieapp.model;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder 
@Getter @Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Document (collation = "reviews")
public class Review {

    @Id
    private ObjectId id;
    private String body;
    
}
