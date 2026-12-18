package com.entity;

public class Review {
    private  int id;
    private String reviewText;
    private Product product;

    public Review(){}

    public Review(int id, String reviewText, Product product) {
        this.id = id;
        this.reviewText = reviewText;
        this.product = product;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    @Override
    public String toString() {
        return "Review{" +
                "id=" + id +
                ", reviewText='" + reviewText + '\'' +
                ", product=" + product +
                '}';
    }
}
