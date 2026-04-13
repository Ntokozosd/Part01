
import com.mycompany.poepart01st10521702gr04.java.LoginClass;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class LoginUnitTest {
    
     LoginClass login = new LoginClass();
    
     //Testing username
    @Test
    public void testusernameCorrectlyFormatted() {
     assertTrue(login.checkUserName("kyl_1"));   
    }
    
    //Testing Password
    @Test 
    public void testPasswordDoesNotMeetComplexity() {
      assertTrue(login.CheckPasswordComplexity("Ch&8sec@ke99!"));   
    }
    
    //Testing CellPhoneNumber
    @Test
    public void testCellPhoneIncorrectlyFormatted() {
       assertFalse(login.CheckCellPhoneNumber("08966553"));
    }
    
    //Testing RegisterUser
    @Test
    public void testRgisterUserSuccess() {
        String result = login.registerUser("Kyl_1", "Ch&8@ke99!");
        assertEquals("The two above conditions have been met , and the user has been registered successfully", result);
    }
    
     @Test
    public void testRegisterUserUsernameFail() {
        String result = login.registerUser("kyle!!!!!!", "Ch&8sec@ke99!");
        assertEquals("The username is incorrectly formatted", result);
    }
    
     @Test
    public void testRegisterUserPasswordFail() {
        String result = login.registerUser("kyl_1", "password");
          assertEquals("The password does not meet the complexity requirements.", result);
    }
    
    //login test
      @Test
    public void testLoginSuccess() {
        login.setusername("kyl_1");
        login.setpassword("Ch&8sec@ke99!");
        assertTrue(login.loginUser("kyl_1", "Ch&8sec@ke99!"));
    }
    
       @Test
    public void testLoginFail() {
        login.setusername("kyl_1");
        login.setpassword("Ch&8sec@ke99!");
        assertTrue(login.loginUser("kyl_1", "Ch&8sec@ke99!"));
    }
    
    
}
