package com.entity;

public class LearnerCourse {
    private long id;
    private Learner learner;
    private Course course;
    private double discount;
    private double amount_paid;
    private String coupon;
    private String date;

    public LearnerCourse() {
    }

    public LearnerCourse(long id, Learner learner, Course course, double discount, double amount_paid, String coupon, String date) {
        this.id = id;
        this.learner = learner;
        this.course = course;
        this.discount = discount;
        this.amount_paid = amount_paid;
        this.coupon = coupon;
        this.date = date;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Learner getLearner() {
        return learner;
    }

    public void setLearner(Learner learner) {
        this.learner = learner;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getAmount_paid() {
        return amount_paid;
    }

    public void setAmount_paid(double amount_paid) {
        this.amount_paid = amount_paid;
    }

    public String getCoupon() {
        return coupon;
    }

    public void setCoupon(String coupon) {
        this.coupon = coupon;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "LearnerCourse{" +
                "id=" + id +
                ", learner=" + learner +
                ", course=" + course +
                ", discount=" + discount +
                ", amount_paid=" + amount_paid +
                ", coupon='" + coupon + '\'' +
                ", date='" + date + '\'' +
                '}';
    }
}
