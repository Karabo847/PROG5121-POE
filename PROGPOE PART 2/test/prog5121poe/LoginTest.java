package prog5121poe;

import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {

    @Test
    public void testCorrectUsername() {
        Login login = new Login();
        login.setUsername("kyl_1");

        assertTrue(login.checkUserName());
    }

    @Test
    public void testIncorrectUsername() {
        Login login = new Login();
        login.setUsername("kyle!!!!!!!");

        assertFalse(login.checkUserName());
    }

    @Test
    public void testCorrectPassword() {
        Login login = new Login();
        login.setPassword("Ch&&sec@ke99!");

        assertTrue(login.checkPasswordComplexity());
    }

    @Test
    public void testIncorrectPassword() {
        Login login = new Login();
        login.setPassword("password");

        assertFalse(login.checkPasswordComplexity());
    }

    @Test
    public void testCorrectCellPhoneNumber() {
        Login login = new Login();
        login.setCellPhoneNumber("+27838968976");

        assertTrue(login.checkCellPhoneNumber());
    }

    @Test
    public void testIncorrectCellPhoneNumber() {
        Login login = new Login();
        login.setCellPhoneNumber("08966553");

        assertFalse(login.checkCellPhoneNumber());
    }

    @Test
    public void testLoginSuccessful() {
        Login login = new Login();
        login.setUsername("kyl_1");
        login.setPassword("Ch&&sec@ke99!");

        assertTrue(login.loginUser("kyl_1", "Ch&&sec@ke99!"));
    }

    @Test
    public void testLoginFailed() {
        Login login = new Login();
        login.setUsername("kyl_1");
        login.setPassword("Ch&&sec@ke99!");

        assertFalse(login.loginUser("wrong", "password"));
    }
}