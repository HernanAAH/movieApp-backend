package com.movieapi.movieapp.dto;

import org.bson.types.ObjectId;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder 
@Getter @Setter 
@NoArgsConstructor 
@AllArgsConstructor
public class ReviewDTO {
    
    private ObjectId id;
    private String body;
}
