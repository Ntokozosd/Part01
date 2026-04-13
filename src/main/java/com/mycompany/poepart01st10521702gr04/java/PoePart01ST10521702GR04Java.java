

package com.mycompany.poepart01st10521702gr04.java;

import java.util.Scanner;

public class PoePart01ST10521702GR04Java {

 
    public static void main(String[] args) {

  
        //calling an object
        LoginClass login = new LoginClass();
        
        //scanner object
        Scanner input = new Scanner(System.in);
        
        //displaying welcoming user message
        System.out.println("  Welcome, please follow the following steps to register  ");
        
        //asking the users inputs
        
        System.out.print("Enter your First Name:  ");
        String firstName = input.nextLine();
        login.setfirstName(firstName);
        
        System.out.print("Enter your Last Name:  ");
        String lastName = input.nextLine();
        login.setlastName(lastName);
        
        System.out.print("Enter your Username:  ");
        String username = input.nextLine();
        login.setusername(username);
        
        //using conditional statements to check whether the username meets the conditions or not
        if(login.checkUserName(username)) {
            System.out.println("Username is successfully captured");
        }else{
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters long");
        }
        
        System.out.print("Enter your password:  ");
        String password = input.nextLine();
        login.setpassword(password);
        
        //using conditional statements to check whether the password meets the conditions or not
        if(login.CheckPasswordComplexity(password)) {
            System.out.println("password successfully captured");
        }else{
            System.out.println("password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character");
        }
        
        System.out.print("Enter your Cell Phone Number:  ");
        String cellPhoneNumber = input.nextLine();
        login.setcellPhoneNumber(cellPhoneNumber);
        
        //using conditional statements to check whether the cellphone number meets the conditions or not
        if(login.CheckCellPhoneNumber(cellPhoneNumber)) {
            System.out.println("Cell number successfully captured");
        }else{
                System.out.println("Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again"); 
        }
        
        //register the user
        String registration = login.registerUser(username, password);
        System.out.println("Registration successfull");
        
        System.out.println("  LOGIN  ");
         
        //LOGIN USER
        System.out.print("Enter username to login:  ");
        String Username = input.next();
        System.out.print("Enter password to login:  ");
        String Password = input.next();
        
        //displaying login status
        boolean loginSuccessful = login.loginUser(username, password);
        String loginMessage = login.returnLoginStatus(loginSuccessful);
        
        //checking if the user has logged in successfully
        if(loginSuccessful) {
            System.out.println(loginMessage);
        } else{
            System.out.println("password or username is incorrect");
        }
        
            
        
    
        
        
    }
}

    

    