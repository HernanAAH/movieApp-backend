package com.movieapi.movieapp.mapper;

import com.movieapi.movieapp.dto.MovieDTO;
import com.movieapi.movieapp.model.Movie;

public class Mapper {

    public static MovieDTO toDTO(Movie movie){
        if(movie == null){
            return null;
        }

        return MovieDTO.builder()
                    .id(movie.getId())
                    .imdbId(movie.getImdbId())
                    .title(movie.getTitle())
                    .releaseDate(movie.getReleaseDate())
                    .build();
    }
}
