package com.movieapi.movieapp.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.movieapi.movieapp.model.Review;

public interface ReviewRepository extends MongoRepository<Review, ObjectId>{

}
