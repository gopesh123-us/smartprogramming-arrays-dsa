package com.gsdevops.datastructuredemo.datastructures;

import java.util.Scanner;

/**
 *
 * @author gopes
 */
public class Login {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.out.println("Enter email id: ");
        String email = s.next();
        System.out.println("Enter password");
        String pass = s.next();

        if (email.equals("admin@gmail.com") && pass.equals("admin123")) {
            String name = "Deepak"; //name comes from database
            Profile p = new Profile(name);
            p.welcome();
            System.out.println("");
        } else {
            System.out.println("Invalid Login");
        }

    }
}
