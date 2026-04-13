
package com.mycompany.poepart01st10521702gr04.java;


public class LoginClass {

       
    //Declaring variables
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellPhoneNumber;
   
    //Getters and Setters for variables
    
    //setters for firstName
     public void setfirstName(String firstName) {
        this.firstName = firstName;
     }
    //getter for firstName
      public String getfirstName() {
        return firstName;
    }
      
     //setter for lastName
      public void setlastName(String lastName) {
          this.lastName = lastName;
      }
      //getter for lastName
      public String getlastName() {
          return lastName;
      }
      
      //setter for username
      public void setusername(String username) {
          this.username = username;
      }
      //getter for username
      public String getusername() {
          return username;
      }
      
      //setter for password
      public void setpassword(String password) {
          this.password = password;
      }
      //getter for password
      public String getpassword() {
          return password;
      }
      
      //setter for cellPhoneNumber
      public void setcellPhoneNumber(String cellPhoneNumber) {
          this.cellPhoneNumber = cellPhoneNumber;      
      }
      //getter for cellPhoneNumber
      public String getcellPhoneNumber() {
          return cellPhoneNumber;
      }
      
       //a boolean method that checks the username requirements
    public boolean checkUserName(String username) {
         return username.contains("_") & username.length() <= 5;
    }
    
    //a boolean method that checks password complexity
    public boolean CheckPasswordComplexity(String password) {
            return password.length() >=8 & password.length() <=25 & password.matches(".*[A-Z].*") & password.matches(".*[a-z].*") & password.matches(".*[0-9].*") & password.matches(".*[~!@#$%^&*()_*-<>?:].*");                        
    }
    
     //a boolean method that checks the cellPhoneNumber length and international country code
    public boolean CheckCellPhoneNumber(String Cell_Phone_Number) {
        return Cell_Phone_Number.matches("^\\+27\\d{9}$");
                
              
    }
    
     // a method that checks if the user has been registered successfully
    public String registerUser(String username, String password) {
        
        if (checkUserName(username) & CheckPasswordComplexity(password)) {
            return "The username is incorrectly formatted.";
        } else if (checkUserName(username) & CheckPasswordComplexity(password)) {
            return "The password does not meet the complexity requirements.";
        } else {
            return "the two above conditions have been met, and the user has been registered successfully";
        }

    }
    
       //creating a method that verifies if the login details entered match the
        //login details stored when the user registers.
       public boolean loginUser(String username, String password) {
        return username.equals(this.username) & password.equals(this.password);   
       }
       
         // a method that returns the necessary messaging for a successful login and a failed login
    public String returnLoginStatus(boolean loginSuccessful) {
        if (loginSuccessful) {
            return "Welcome " + getfirstName() + " " + getlastName() + " it is great to see you";
        } else {
            return "Username or password incorrect, please try again";
        }
    }
       
       
       
    

    
    
}


 

