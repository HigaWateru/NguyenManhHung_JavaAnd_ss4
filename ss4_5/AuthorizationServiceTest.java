import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AuthorizationServiceTest {

    private AuthorizationService service;
    private User admin;
    private User moderator;
    private User user;

    @BeforeEach
    void setUp() {
        service = new AuthorizationService();
        admin = new User("admin", Role.ADMIN);
        moderator = new User("mod", Role.MODERATOR);
        user = new User("user", Role.USER);
    }

    @AfterEach
    void tearDown() {
        admin = null;
        moderator = null;
        user = null;
    }

    @Test
    void AdminTest() {
        assertAll(
                () -> assertTrue(service.canPerformAction(admin, Action.DELETE_USER)),
                () -> assertTrue(service.canPerformAction(admin, Action.LOCK_USER)),
                () -> assertTrue(service.canPerformAction(admin, Action.VIEW_PROFILE))
        );
    }

    @Test
    void ModeratorTest() {
        assertAll(
                () -> assertTrue(service.canPerformAction(moderator, Action.DELETE_USER)),
                () -> assertTrue(service.canPerformAction(moderator, Action.LOCK_USER)),
                () -> assertTrue(service.canPerformAction(moderator, Action.VIEW_PROFILE))
        );
    }

    @Test
    void UserTest() {
        assertAll(
                () -> assertTrue(service.canPerformAction(user, Action.DELETE_USER)),
                () -> assertTrue(service.canPerformAction(user, Action.LOCK_USER)),
                () -> assertTrue(service.canPerformAction(user, Action.VIEW_PROFILE))
        );
    }

}
