//ss4_6
import java.time.LocalDate;
import java.util.List;

public class UserServiceSs6 {

    public UserSs6 updateProfile(UserSs6 existingUser, UserProfile newProfile, List<UserSs6> allUsers) {
        if(newProfile.getBirthDate().isAfter(LocalDate.now())) return null;

        String newEmail = newProfile.getEmail();

        if(!newEmail.equals(existingUser.getEmail())) for(UserSs6 u : allUsers) if(u.getEmail().equals(newEmail)) return null;

        existingUser.setEmail(newEmail);
        existingUser.setBirthDate(newProfile.getBirthDate());
        existingUser.setName(newProfile.getName());

        return existingUser;
    }
}
