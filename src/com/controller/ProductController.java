package com.controller;

import com.dao.ProductDao;
import com.dao.impl.ProductDaoImpl;
import com.entity.Review;
import com.repository.ProductRepository;

import java.util.List;
import java.util.Scanner;

public class ProductController {
    Scanner sc = new Scanner(System.in);
    ProductDao productDao = new ProductDaoImpl();
   ProductRepository productRepository = new ProductRepository();
    public void fetchReview()
    {
        IO.println("Enter the product id :");
        int id = sc.nextInt();
        IO.println("Write your review : ");
        Review review = new Review();
        sc.nextLine();
        review.setReviewText(sc.nextLine());
        productDao.fetchReview(id,review);
    }
    public void getReviewByProduct()
    {
        IO.println("enter the product id : ");
        int prodId = sc.nextInt();
        List<Review> list =productRepository.getReview(prodId);
        list.forEach(System.out :: println);
    }
}
