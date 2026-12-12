package com.movieapi.movieapp.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.movieapi.movieapp.dto.MovieDTO;
import com.movieapi.movieapp.model.Movie;
import java.util.Optional;


public interface MovieRepository extends MongoRepository<Movie, ObjectId>{

    Optional<MovieDTO> findMovieByImdbId(String imdbId);
}
