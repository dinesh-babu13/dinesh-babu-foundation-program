package com.controller;

import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.entity.*;
import com.enums.Role;
import com.exception.InvalidCredentialException;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class AuthController {
    Scanner sc = new Scanner(System.in);
    AuthDao authDao = new AuthDaoImpl();
    LearnerController learnerController = new LearnerController();
    public void login()
    {
        try {
            IO.println("Username : ");
            String username = sc.next();
            IO.println("Password : ");
            String password = sc.next();
            Role role = authDao.login(username,password);
            switch (role){
                case Role.LEARNER -> {
                    LearnerController learnerController = new LearnerController();
                    learnerController.process(username);
                }
                case Role.INSTRUCTOR -> {
                    InstructorController instructorController = new InstructorController();

                    while(true)
                    {
                        instructorController.process();
                        IO.println("Enter your Choice :  ");
                        int input = sc.nextInt();
                        if(input == 0)
                        {
                            break;
                        }
                        switch (input)
                        {
                            case 1 ->
                            {
                                instructorController.viewCourseByInstructor(username);
                            }
                            case 2 -> {
                                instructorController.updateProfile(username);
                            }
                            default -> {
                                IO.println("Invalid Input try again");
                            }
                        }
                    }
                }
                case Role.ADMIN ->{
                    AdminController adminController = new AdminController();

                    while(true)
                    {
                        adminController.displayMenu();
                        int input = sc.nextInt();
                        if(input == 0)
                        {
                            break;
                        }
                        switch (input){
                            case 1 ->{
                                adminController.onBoardInstructor();
                                IO.println("Instructor OnBoarding Successfully");
                            }
                            case 2->{
                                List<CourseDto> list =adminController.getCourseAllInfo();
                                list.forEach(System.out :: println);

                            }
                            case 3 ->{
                                List<LearnerDto> list = adminController.getAllLearnerInfo();
                                list.forEach(System.out :: println);
                            }
                            case 4 ->{
                                List<InstructorDto> list = adminController.getAllInstructorInfo();
                                list.forEach(System.out :: println);
                            }
                            case 5 ->
                            {
                                List<CourseDto> list = adminController.getCourseInfoByDepartment();
                                list.forEach(System.out :: println);
                            }
                            case 6->{
                                List<CourseDto> list = adminController.getCourseInfoWithSorting();
                                list.forEach(System.out :: println);
                            }
                            default -> {
                                IO.println("Invalid choice try again");
                            }
                        }

                    }
                }
                default -> {
                    IO.println("Invalid choice try again");
                }
            }
        }
        catch (InvalidCredentialException e)
        {
            IO.println(e.getMessage());
        }
    }

    public void signup() {
        try{
            IO.println("Name : ");
            String name = sc.next();
            IO.println("username : ");
            String username = sc.next();
            IO.println("password : ");
            String password = sc.next();
            IO.println("phone number : ");
            String number = sc.next();
            IO.println("Email : ");
            String email = sc.next();

            Contact contact = new Contact();
            contact.setPrimaryEmail(email);
            contact.setPrimaryNumber(number);

            User user = new User();
            user.setUsername(username);
            user.setPassword(password);
            user.setRole(Role.LEARNER);
            user.setIs_active(true);

            Learner learner = new Learner();
            learner.setName(name);
            learner.setUser(user);
            learner.setContact(contact);

            authDao.signup(learner);

            IO.println("Sign in Successfully please Log in");

        } catch (SQLException e ) {
            IO.println(e.getMessage());
        }
    }
}
