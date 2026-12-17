package com.main;

import com.controller.AuthController;
import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.enums.Role;
import com.exception.InvalidCredentialException;

import java.util.Scanner;

public class LMSApp {
    void main()
    {
        Scanner sc = new Scanner(System.in);
        AuthController authController = new AuthController();
        AuthDao authDao = new AuthDaoImpl();
        while(true)
        {
            IO.println("----------------------------------------");
            IO.println("  *****LEARNING MANAGEMENT SYSTEM *****");
            IO.println("------------------------------------------");
            IO.println("1. Log in");
            IO.println("2. Sign up");
            IO.println("0. Exit");
            IO.println("Enter you choice : ");
            int input = sc.nextInt();
            if( input == 0)
            {
                break;
            }
            switch (input){
                case 1 -> {
                    authController.login();
                }
                case 2 ->{
                    authController.signup();
                }
            };
        }
    }
}
