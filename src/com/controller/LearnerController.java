package com.controller;

import com.dao.LearnerDao;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.LearnerCourseDto;
import com.entity.LearnerCourse;
import com.repository.AdminRepository;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class LearnerController {
    Scanner sc = new Scanner(System.in);
    LearnerDao learnerDao = new LearnerDaoImpl();
    AdminRepository adminRepository = new AdminRepository();
    public void process(String username) {
        while(true){
            IO.println("------------------------------------------");
            IO.println("--------------Learner Dashboard-----------");
            IO.println("------------------------------------------");
            IO.println("1 to see all enrolled courses");
            IO.println("2 to enroll in a course");
            IO.println("3. View Courses by Instructor");
            IO.println("0. Exit");

            int input = sc.nextInt();
            if(input == 0) break;

            switch(input){
                case 1->{
                    List<LearnerCourseDto> list = learnerDao.getEnrolledCourses(username);
                    list.forEach(System.out :: println);
                }
                case 2->{
                    List<CourseDto> courseList = adminRepository.getAllCourseInfo();
                    for(CourseDto c : courseList)
                    {
                        IO.println();
                        IO.println("Course Id : " + c.courseId());
                        IO.println("Course Name : "+c.courseName());
                        IO.println("Course Fee : "+c.fee());
                        IO.println("Instructor Name : "+c.instructorName());
                        IO.println("Course Department : "+c.departmentName());
                        IO.println();
                    }
                    IO.println("Enter the course id to enroll : ");
                    int courseId = sc.nextInt();
                    IO.println("Enter the amount paid");
                    double amount = sc.nextDouble();
                    IO.println("Enter the Coupon code (If you have(press 1)/Just enter(press 0))");

                    String coupon = null;
                    int in = sc.nextInt();
                    if(in == 1)
                    {
                        coupon = sc.next();
                    }

                    LearnerCourse lc = new LearnerCourse();
                    lc.setCoupon(coupon);
                    lc.setAmount_paid(amount);

                    learnerDao.enrollCourse(username,courseId,lc);
                    IO.println("Course Enrolled Successfully All the best ...");
                }
                case 3->{
                    Map<String, List<CourseDto>> map = learnerDao.viewCoursesByInstructorV1();
                    for(String key :map.keySet()){ // key is instructor_name
                        IO.println("Instructor: " + key.toUpperCase());
                        List<CourseDto> list = map.get(key);
                        IO.println("--courses taught by instructor " + key);
                        list.forEach(System.out :: println);
                    }
                }
                default->{IO.println("Invalid input");}
            }
        }


    }
}
