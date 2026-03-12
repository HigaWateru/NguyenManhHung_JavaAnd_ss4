import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class UserServiceTest {

    UserService userService = new UserService();

    @Test
    void testAge18ShouldBeValid() {
        boolean result = userService.checkRegistrationAge(18);
        assertEquals(true, result);
    }

    @Test
    void testAge17ShouldBeInvalid() {
        boolean result = userService.checkRegistrationAge(17);
        assertEquals(false, result);
    }

    @Test
    void testNegativeAgeShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> userService.checkRegistrationAge(-1));
    }
}