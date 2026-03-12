import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertTrue;

public class UserValidTest {
    @Test
    void ValidTC01 () {
        UserValidator validator = new UserValidator();
        String name = "user123";
        assertTrue(validator.isValidUsername(name));
    }
    @Test
    void ValidTC02() {
        UserValidator validator = new UserValidator();
        String name = "abc";
        assertTrue(validator.isValidUsername(name));
    }
    @Test
    void ValidTC03() {
        UserValidator validator = new UserValidator();
        String name = "user name";
        assertTrue(validator.isValidUsername(name));
    }
}
