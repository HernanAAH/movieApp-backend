package com.movieapi.movieapp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import com.movieapi.movieapp.dto.MovieDTO;
import com.movieapi.movieapp.error.NotFoundExceptions;
import com.movieapi.movieapp.mapper.Mapper;
import com.movieapi.movieapp.model.Movie;
import com.movieapi.movieapp.repository.MovieRepository;

@Service 
public class MovieService implements IMovieService{

    private final MovieRepository movieRepo;

    MovieService(MovieRepository movieRepo) {
        this.movieRepo = movieRepo;
    }

    @Override
    public List<MovieDTO> getAllMovies() {
        return movieRepo.findAll().stream().map(Mapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public MovieDTO getMovieById(ObjectId id) {
        return movieRepo.findById(id).map(Mapper::toDTO).orElse(null);
    }

    @Override
    public MovieDTO saveMovie(MovieDTO dto) {
        Movie m = Movie.builder()
                .id(dto.getId())
                .imdbId(dto.getImdbId())
                .title(dto.getTitle())
                .releaseDate(dto.getReleaseDate())
                .build();
        
        return Mapper.toDTO(movieRepo.save(m));
    }

    @Override
    public void deleteMovieById(ObjectId id) {
        if(!movieRepo.existsById(id)){
            throw new NotFoundExceptions("movie not found");
        }

        movieRepo.deleteById(id);
    }

    @Override
    public MovieDTO editMovie(ObjectId id, MovieDTO dto) {
        Movie m = movieRepo.findById(id).orElseThrow(() -> new NotFoundExceptions("movie not found"));

        m.setImdbId(dto.getImdbId());
        m.setTitle(dto.getTitle());
        m.setReleaseDate(dto.getReleaseDate());

        return Mapper.toDTO(movieRepo.save(m));
    }
}
