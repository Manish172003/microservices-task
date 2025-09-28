package com.example.serviceB.services;

import java.util.List;

import com.example.serviceB.entities.Review;

public interface ReviewService {
	public List<Review> getReviewsByProductId(Long productId);
	public Review addReview(Review review);
	
}
