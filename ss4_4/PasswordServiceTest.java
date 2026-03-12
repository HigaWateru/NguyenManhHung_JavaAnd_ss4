import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PasswordServiceTest {

    private PasswordService service;

    @BeforeEach
    void setUp() {
        service = new PasswordService();
    }

    @Test
    void TestCaseStrong() {
        assertAll(
                () -> assertEquals("Mạnh", service.evaluatePasswordStrength("Abc123!@"))
        );
    }

    @Test
    void TestCaseMedium() {
        assertAll(
                () -> assertEquals("Trung bình", service.evaluatePasswordStrength("abc123!@")),
                () -> assertEquals("Trung bình", service.evaluatePasswordStrength("ABC123!@")),
                () -> assertEquals("Trung bình", service.evaluatePasswordStrength("Abcdef!@"))
        );
    }

    @Test
    void TestCaseLow() {
        assertAll(
                () -> assertEquals("Yếu", service.evaluatePasswordStrength("Ab1!")),
                () -> assertEquals("Yếu", service.evaluatePasswordStrength("password")),
                () -> assertEquals("Yếu", service.evaluatePasswordStrength("ABC12345"))
        );
    }
}
