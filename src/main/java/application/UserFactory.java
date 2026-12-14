package application;

public class UserFactory {
    public static User createFirstUser(String name) {
        User user = new User(name);
        user.assignRole("admin");
        return user;
    }
}
