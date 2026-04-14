/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poepart1;

/**
 *
 * @author tshep
 */
import java.util.Scanner;
public class POEPart1 {

   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);//Creating object of type Scanner
        
        System.out.print("Simple Registration & Login");
        System.out.print("Registration phase\n");
        
        //  Registration 
        String names    = getValidFirstAndLastNames(scanner);
        String username = getValidUsername(scanner);
        String password = getValidPassword(scanner);
        String phone    = getValidSouthAfricanPhone(scanner);
       
                
        System.out.println("\nRegistration successful!");
        System.out.println("Details saved\n");
        
        //  Login 
        System.out.println("Now please log in\n");
        
        int attempts = 3;
        boolean loggedIn = false;
        
        while (attempts > 0 && !loggedIn) {
            System.out.print("Username: ");
            String loginUser = scanner.nextLine().trim();
            
            System.out.print("Password: ");
            String loginPass = scanner.nextLine().trim();
            
            System.out.print("Phone number (with +27): ");
            String loginPhone = scanner.nextLine().trim();
            
            if (loginUser.equals(username) && 
                loginPass.equals(password) && 
                loginPhone.equals(phone)) {
                
                loggedIn = true;
                System.out.println("\nLOGIN SUCCESSFUL! Welcome " + names + ", its great to see you again");
            } else {
                attempts--;
                System.out.println("Username or password incorrect, please try again. " + attempts + " attempts remaining.\n");
            }
        }
        
        if (!loggedIn) {
            System.out.println("Too many failed attempts. Account locked.");
        }
        
        scanner.close();
    }
     private static String getValidFirstAndLastNames(Scanner sc) {
        String firstName;
        String lastName;
        
        // Get First Name
        while (true) {
            System.out.print("Enter your first name: ");
            firstName = sc.nextLine().trim();
            
            if (firstName.isEmpty()) {
                System.out.println("→ First name cannot be empty");
                continue;
            }
            if (!firstName.matches("[a-zA-Z\\s'-]+")) {
                System.out.println("→ First name can only contain letters, spaces, hyphens or apostrophes");
                continue;
            }
            break;
        }
        
        // Get Last Name
        while (true) {
            System.out.print("Enter your last name: ");
            lastName = sc.nextLine().trim();
            
            if (lastName.isEmpty()) {
                System.out.println("→ Last name cannot be empty");
                continue;
            }
            if (!lastName.matches("[a-zA-Z\\s'-]+")) {
                System.out.println("→ Last name can only contain letters, spaces, hyphens or apostrophes");
                continue;
            }
            break;
        }
        
        String fullName = firstName + " " + lastName;
        System.out.println("Names captured successfully: " + fullName);
        
        return fullName;   // Return full name for welcome message
    }
    
    private static String getValidUsername(Scanner sc) {
        String input;
        while (true) {
            System.out.print("Enter username (max 5 chars, must contain underscore): ");
            input = sc.nextLine().trim();
            
            if (input.length() > 5) {
                System.out.println("→ Username too long (maximum 5 characters)");
                continue;
            }
            if (!input.contains("_")) {
                System.out.println("→ Username must contain an underscore (_)");
                continue;
            }
            if (input.isEmpty()) {
                System.out.println("→ Username cannot be empty");
                continue;
            }
            else{ 
                System.out.println("Username captured successfully");
            }
            return input;
        }
    }
    
    
    private static String getValidPassword(Scanner sc) {
        String input;
        while (true) {
            System.out.print("Enter password (Must contain 8 chars, at least one uppercase letter, at least one special character: ");
            input = sc.nextLine().trim();
            
            if (input.length() < 8) {
                System.out.println("→ Password must be at least 8 characters long");
                continue;
            }
            if (!input.matches(".*[A-Z].*")) {
                System.out.println("→ Password must contain at least one uppercase letter");
                continue;
            }
            if (!input.matches(".*[0-9].*")) {
                System.out.println("→ Password must contain at least one digit");
                continue;
            }
            if (!input.matches(".*[!@#$%^&*()_+=\\-\\[\\]{};':\"\\\\|,.<>/?].*")) {
                System.out.println("→ Password must contain at least one special character");
                continue;
            }
            else{
                System.out.println("Password captured successfully");
            }
            return input;
        }
    }
    
    
    static String getValidSouthAfricanPhone(Scanner sc) {
        String input;
        while (true) {
            System.out.print("Enter cellphone number (format: +27831234567): ");
            input = sc.nextLine().trim();
            
            if (!input.startsWith("+27")) {
                System.out.println("→ Number must start with South African country code +27");
                continue;
            }
            
            String numberPart = input.substring(3); // after +27
            if (numberPart.length() >= 10) {
                System.out.println("→ Phone number after +27 should be 10 digits or fewer");
                continue;
            }
            if (!numberPart.matches("\\d+")) {
                System.out.println("→ Phone number should contain only digits after +27");
                continue;
            }
            if (numberPart.isEmpty()) {
                System.out.println("→ Phone number cannot be empty after country code");
                continue;
            }
            else{
                System.out.println("Cell phone number successfully added");
            }
            
            return input;
        }
    }

    
       
}