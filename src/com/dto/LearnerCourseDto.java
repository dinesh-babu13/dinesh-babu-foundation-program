package com.dto;

public record LearnerCourseDto (
    String LearnerName,
    String CourseName,
    double amountPaid,
    double discount,
    String coupon,
    String dateOfEnrollment){
}
