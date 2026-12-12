package com.movieapi.movieapp.repository;

import org.bson.types.ObjectId;
import org.springframework.data.jpa.repository.JpaRepository;

import com.movieapi.movieapp.dto.MovieDTO;
import com.movieapi.movieapp.model.Movie;
import java.util.Optional;


public interface MovieRepository extends JpaRepository<Movie, ObjectId>{

    Optional<MovieDTO> findMovieByImdbId(String imdbId);
}
