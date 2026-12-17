package com.controller;

import com.dao.AdminDao;
import com.dao.impl.AdminDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.entity.Contact;
import com.entity.Instructor;
import com.entity.User;

import java.util.List;
import java.util.Scanner;

public class AdminController {
    AdminDao adminDao = new AdminDaoImpl();
    Scanner sc = new Scanner(System.in);
    public void displayMenu(){
        IO.println("---------------------------");
        IO.println("----------ADMIN------------");
        IO.println("---------------------------");
        IO.println("1 to onboard instructor");
        IO.println("2 to view course info");
        IO.println("3 to view learner info");
        IO.println("4 to view instructor info");
        IO.println("5 to view course info by specific Department");
        IO.println("6. Categorize the course by custom ");
        IO.println("0 to Exit");

    }
    public void onBoardInstructor()
    {
        IO.println("Name : ");
        String name = sc.next();
        IO.println("UserName :  ");
        String instructorUsername = sc.next();;
        IO.println("Password :");
        String instructorPassword = sc.next();
        IO.println("Salary : ");
        double salary = sc.nextDouble();
        IO.println("Email : ");
        String instructorEmail = sc.next();
        IO.println("Phone Number :");
        String instructorNumber = sc.next();

        Contact contact = new Contact();
        contact.setPrimaryNumber(instructorNumber);
        contact.setPrimaryEmail(instructorEmail);

        User user = new User();
        user.setUsername(instructorUsername);
        user.setPassword(instructorPassword);

        Instructor instructor = new Instructor();
        instructor.setContact(contact);
        instructor.setUser(user);
        instructor.setName(name);
        instructor.setSalary(salary);
        adminDao.onBoardInstructor(instructor);
    }

    public List<CourseDto> getCourseAllInfo()
    {

        return adminDao.getAllCourseInfo();
    }

    public  List<InstructorDto> getAllInstructorInfo(){
        return adminDao.getAllInstructorInfo();
    }

    public  List<LearnerDto> getAllLearnerInfo(){
        return adminDao.getAllLearnerInfo();
    }
    public List<CourseDto> getCourseInfoByDepartment() {
        return adminDao.getCourseInfoByDepartment();


    }

    public List<CourseDto> getCourseInfoWithSorting() {
        return adminDao.getCourseInfoWithSorting();
    }
}
