package com.movieapi.movieapp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import com.movieapi.movieapp.dto.ReviewDTO;
import com.movieapi.movieapp.error.NotFoundExceptions;
import com.movieapi.movieapp.mapper.Mapper;
import com.movieapi.movieapp.model.Review;
import com.movieapi.movieapp.repository.ReviewRepository;

@Service 
public class ReviewService implements IReviewService{

    private final ReviewRepository reviewRepo;

    ReviewService(ReviewRepository reviewRepo) {
        this.reviewRepo = reviewRepo;
    }

    @Override
    public List<ReviewDTO> getAllReviews() {
        return reviewRepo.findAll().stream().map(Mapper::toDto).collect(Collectors.toList());
    }

    @Override
    public ReviewDTO getReviewbyId(ObjectId id) {
        return reviewRepo.findById(id).map(Mapper::toDto).orElseThrow(() -> new NotFoundExceptions("review not found"));
    }

    @Override
    public ReviewDTO saveReview(ReviewDTO dto) {
        Review r = Review.builder()
                    .body(dto.getBody())
                    .build();

        return Mapper.toDto(reviewRepo.save(r));
    }

    @Override
    public void deleteReviewById(ObjectId id) {
        if(!reviewRepo.existsById(id)){
            throw new NotFoundExceptions("review not found");
        }
        reviewRepo.deleteById(id);
    }

    @Override
    public ReviewDTO editReview(ObjectId id, ReviewDTO dto) {
        Review r = reviewRepo.findById(id).orElseThrow(() -> new NotFoundExceptions("review not found"));
        r.setBody(dto.getBody());
        return Mapper.toDto(r);
    }

}
