import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserProcessorTest {
    private UserProcessor processor;
    @BeforeEach
    void setUp() {
        processor = new UserProcessor();
    }

    @Test
    void TestCase01() {
        String result = processor.processEmail("user@gmail.com");
        assertEquals("user@gmail.com", result);
    }

    @Test
    void TestCase02() {
        assertThrows(IllegalArgumentException.class, () -> processor.processEmail("usergmail.com"));
    }

    @Test
    void TestCase03() {
        assertThrows(IllegalArgumentException.class, () -> processor.processEmail("user@"));
    }

    @Test
    void TestCase04() {
        String result = processor.processEmail("Example@Gmail.com");
        assertEquals("example@gmail.com", result);
    }
}