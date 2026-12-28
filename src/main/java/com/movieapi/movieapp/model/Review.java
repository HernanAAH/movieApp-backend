package com.movieapi.movieapp.model;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder 
@Getter @Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Document (collection = "reviews")
public class Review {

    @Id
    private ObjectId id;
    private String body;
    
}
