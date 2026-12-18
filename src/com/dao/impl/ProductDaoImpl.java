package com.dao.impl;

import com.dao.ProductDao;
import com.entity.Review;
import com.repository.ProductRepository;

import java.sql.SQLException;

public class ProductDaoImpl implements ProductDao {
    ProductRepository productRepository = new ProductRepository();
    @Override
    public void fetchReview(int id, Review review) {
        try{
            productRepository.getProductReview(id,review);
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }
    }
}
