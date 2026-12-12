package com.movieapi.movieapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.movieapi.movieapp.dto.MovieDTO;
import com.movieapi.movieapp.service.IMovieService;

import java.net.URI;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
@RequestMapping("api/v1/movies")
public class MovieController {

    private final IMovieService movieService;

    MovieController(IMovieService movieService) {
        this.movieService = movieService;
    }
    
    @GetMapping("")
    public ResponseEntity<List<MovieDTO>> getAllMovies() {
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieDTO> getMovieById(@RequestParam ObjectId id) {
        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    @PostMapping("")
    public ResponseEntity<MovieDTO> postMovie(@RequestBody MovieDTO dto) {
        MovieDTO creado = movieService.saveMovie(dto);
        return ResponseEntity.created(URI.create("/movies/" + creado.getImdbId())).body(creado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovieById(ObjectId id){
        movieService.deleteMovieById(id);
        return ResponseEntity.noContent().build();
    }
}
