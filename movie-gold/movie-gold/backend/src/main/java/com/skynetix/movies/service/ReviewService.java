package com.skynetix.movies.service;

import com.mongodb.client.result.UpdateResult;
import com.skynetix.movies.model.Movie;
import com.skynetix.movies.model.Review;
import com.skynetix.movies.repository.ReviewRepository;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final MongoTemplate mongoTemplate;

    public ReviewService(ReviewRepository reviewRepository, MongoTemplate mongoTemplate) {
        this.reviewRepository = reviewRepository;
        this.mongoTemplate = mongoTemplate;
    }

    public Review createReview(String reviewBody, String imdbId) {
        if (!mongoTemplate.exists(
                org.springframework.data.mongodb.core.query.Query.query(
                        Criteria.where("imdbId").is(imdbId)),
                Movie.class)) {
            throw new NoSuchElementException("Movie not found for imdbId: " + imdbId);
        }

        Review review = reviewRepository.insert(new Review(reviewBody));

        UpdateResult result = mongoTemplate.update(Movie.class)
                .matching(Criteria.where("imdbId").is(imdbId))
                .apply(new Update().push("reviewIds").value(review))
                .first();

        if (result == null || result.getMatchedCount() == 0) {
            throw new NoSuchElementException("Movie not found for imdbId: " + imdbId);
        }

        return review;
    }
}