package com.movieapi.movieapp.service;

import java.util.List;

import org.bson.types.ObjectId;

import com.movieapi.movieapp.dto.ReviewDTO;

public interface IReviewService {

    public List<ReviewDTO> getAllReviews();

    public ReviewDTO getReviewbyId(ObjectId id);

    public ReviewDTO saveReview(ReviewDTO dto);

    public void deleteReviewById(ObjectId id);

    public ReviewDTO editReview(ObjectId id, ReviewDTO dto);
}
