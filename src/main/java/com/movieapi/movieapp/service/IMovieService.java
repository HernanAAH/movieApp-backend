package com.movieapi.movieapp.service;

import java.util.List;

import org.bson.types.ObjectId;

import com.movieapi.movieapp.dto.MovieDTO;

public interface IMovieService {

    public List<MovieDTO> getAllMovies();

    public MovieDTO getMovieById(ObjectId id);

    public MovieDTO saveMovie(MovieDTO dto);

    public void deleteMovieById(ObjectId id);

    public MovieDTO editMovie(ObjectId id, MovieDTO dto);
}
