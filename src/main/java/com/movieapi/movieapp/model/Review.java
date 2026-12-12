package com.movieapi.movieapp.model;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Builder 
@Getter @Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Document (collation = "reviews")
public class Review {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private ObjectId id;
    private String body;
    
}
