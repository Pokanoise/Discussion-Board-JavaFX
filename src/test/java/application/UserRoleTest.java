package application;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class UserRoleTest {

    // 23. User role assignment works
    @Test
    void testUserRoleAssignment() {
        User user = new User("alice");
        user.assignRole("reviewer");
        assertTrue(user.getRoles().contains("reviewer"));
    }

    // 24. User role removal obeys business rules
    @Test
    void testUserRoleRemovalRules() {
        User user = new User("bob");
        user.assignRole("instructor");
        user.removeRole("instructor");
        assertFalse(user.getRoles().contains("instructor"));
    }

    // 25. User cannot remove their own last admin role
    @Test
    void testCannotRemoveOwnLastAdminRole() {
        User admin = new User("admin1");
        admin.assignRole("admin");

        assertThrows(IllegalStateException.class, () -> {
            admin.removeRole("admin");
        });
    }


    // 26. First user is assigned admin role
    @Test
    void testFirstUserIsAdmin() {
    	User firstUser = UserFactory.createFirstUser("init");
    	assertTrue(firstUser.getRoles().contains("admin"));
    }
}
