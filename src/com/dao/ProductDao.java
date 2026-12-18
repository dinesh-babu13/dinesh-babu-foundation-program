package com.dao;

import com.entity.Review;

public interface ProductDao {
    void fetchReview(int id, Review review);
}
