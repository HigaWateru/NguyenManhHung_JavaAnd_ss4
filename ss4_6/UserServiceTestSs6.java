//ss4_6
import org.junit.jupiter.api.*;
import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTestSs6 {
    private UserServiceSs6 service;
    private UserSs6 existingUser;
    private List<UserSs6> allUsers;

    @BeforeEach
    void setUp() {
        service = new UserServiceSs6();
        existingUser = new UserSs6("user@gmail.com", LocalDate.of(2000,1,1), "User A");
        allUsers = new ArrayList<>();
        allUsers.add(existingUser);
        allUsers.add(new UserSs6("other@gmail.com", LocalDate.of(1999,1,1), "User B"));
    }

    @Test
    void shouldUpdateProfileSuccessfully() {
        UserProfile newProfile = new UserProfile("new@gmail.com", LocalDate.of(2001,1,1), "Updated");
        UserSs6 result =service.updateProfile(existingUser,newProfile,allUsers);
        assertNotNull(result);
    }

    @Test
    void shouldRejectFutureBirthDate() {
        UserProfile newProfile = new UserProfile("new@gmail.com", LocalDate.now().plusDays(1), "Updated");
        UserSs6 result = service.updateProfile(existingUser,newProfile,allUsers);
        assertNull(result);
    }

    @Test
    void shouldRejectDuplicateEmail() {
        UserProfile newProfile = new UserProfile("other@gmail.com", LocalDate.of(2001,1,1), "Updated");
        UserSs6 result = service.updateProfile(existingUser,newProfile,allUsers);
        assertNull(result);
    }

    @Test
    void shouldAllowSameEmailUpdate() {
        UserProfile newProfile = new UserProfile("user@gmail.com", LocalDate.of(2002,1,1), "Updated");
        UserSs6 result = service.updateProfile(existingUser,newProfile,allUsers);
        assertNotNull(result);
    }

    @Test
    void shouldUpdateWhenUserListEmpty() {
        List<UserSs6> emptyList = new ArrayList<>();
        UserProfile newProfile = new UserProfile("unique@gmail.com", LocalDate.of(2001,1,1), "Updated");
        UserSs6 result = service.updateProfile(existingUser,newProfile,emptyList);
        assertNotNull(result);
    }

    @Test
    void shouldRejectMultipleViolations() {
        UserProfile newProfile = new UserProfile("other@gmail.com", LocalDate.now().plusDays(1), "Updated");
        UserSs6 result = service.updateProfile(existingUser,newProfile,allUsers);
        assertNull(result);
    }
}