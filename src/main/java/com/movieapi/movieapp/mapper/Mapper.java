package com.movieapi.movieapp.mapper;

import com.movieapi.movieapp.dto.MovieDTO;
import com.movieapi.movieapp.dto.ReviewDTO;
import com.movieapi.movieapp.model.Movie;
import com.movieapi.movieapp.model.Review;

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

    public static ReviewDTO toDto(Review review){
        if(review ==  null){
            return null;
        }

        return ReviewDTO.builder()
                .body(review.getBody())
                .build();
    }
}
