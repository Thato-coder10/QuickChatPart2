package quickchat;

import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {

    @Test
    public void testValidUsername() {
        Login login = new Login();
        assertTrue(login.checkUserName("user_1"));
    }

    @Test
    public void testInvalidUsername() {
        Login login = new Login();
        assertFalse(login.checkUserName("user name"));
    }

    @Test
    public void testPasswordComplexityValid() {
        Login login = new Login();
        assertTrue(login.checkPasswordComplexity("Pass@123"));
    }

    @Test
    public void testPasswordComplexityInvalid() {
        Login login = new Login();
        assertFalse(login.checkPasswordComplexity("password"));
    }

    @Test
    public void testValidPhoneNumber() {
        Login login = new Login();
        assertTrue(login.checkCellPhoneNumber("+27835698712"));
    }

    @Test
    public void testInvalidPhoneNumber() {
        Login login = new Login();
        assertFalse(login.checkCellPhoneNumber("08356987"));
    }
}
