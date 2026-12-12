package com.movieapi.movieapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.movieapi.movieapp.dto.ReviewDTO;
import com.movieapi.movieapp.service.IReviewService;

import java.net.URI;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
@RequestMapping("/reviews")
public class ReviewController {

    private final IReviewService reviewService;

    ReviewController(IReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping("")
    public ResponseEntity<List<ReviewDTO>> getAllReviews() {
        return ResponseEntity.ok(reviewService.getAllReviews());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReviewDTO> getReviewById(@PathVariable ObjectId id) {
        return ResponseEntity.ok(reviewService.getReviewbyId(id));
    }
    
    @PostMapping("")
    public ResponseEntity<ReviewDTO> postReview(@RequestBody ReviewDTO dto) {
        ReviewDTO creado = reviewService.saveReview(dto);
        return ResponseEntity.created(URI.create("/reviews/" + creado.getId())).body(creado);
    }
    
}
