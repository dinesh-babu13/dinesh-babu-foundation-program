package com.controller;

import com.dao.InstructorDao;
import com.dao.impl.InstructorDaoImpl;
import com.dto.CourseDto;
import com.entity.Address;
import com.entity.Contact;
import com.entity.Course;

import java.util.List;
import java.util.Scanner;

public class InstructorController {
    Scanner sc = new Scanner(System.in);
    InstructorDao instructorDao = new InstructorDaoImpl();
    public void process()
    {
        IO.println("-------------------------------");
        IO.println("     Instructor Dashboard      ");
        IO.println("--------------------------------");
        IO.println();
        IO.println("1. To view courses Handled");
        IO.println("2. update the instructor profile");
        IO.println("3. View profile");
        IO.println("0. Exit");
    }
    public void viewCourseByInstructor(String username)
    {
        List<CourseDto> list = instructorDao.getCourseByInstructor(username);
        list.forEach(System.out :: println);
    }

    public void updateProfile(String username)
    {
        while (true)
        {
            IO.println("---------------------------");
            IO.println("     Update User Profile      ");
            IO.println("---------------------------");
            IO.println("1. update email and phone");
            IO.println("2. update Address");
            IO.println("0.  exit");
            IO.println("Enter you choice : ");
            int input = sc.nextInt();
            if(input ==0)
            {
                break;
            }
            switch(input)
            {
                case 1 ->
                {

                    IO.println("enter the secondary email ID");
                    String secondaryEmail = sc.next();

                    IO.println("enter the secondary phone number :");
                    String secondaryNumber = sc.next();

                    Contact contact = new Contact();

                    contact.setSecondaryEmail(secondaryEmail);
                    contact.setSecondaryNumber(secondaryNumber);
                    instructorDao.updateContact(contact,username);
                    IO.println("Contact Updated Successfully");
                }
                case 2->{
                    IO.println("enter city : ");
                    String city = sc.next();
                    IO.println("enter state :");
                    String state = sc.next();
                    IO.println("enter pincode : ");
                    int pincode = sc.nextInt();

                    Address address = new Address();
                    address.setCity(city);
                    address.setState(state);
                    address.setPincode(pincode);

                    instructorDao.updateAddress(username,address);

                    IO.println("Address updated SuccessFully ");
                }
                default->{
                    IO.println("Invalid choice try again");
                }
            }
        }
    }
}
