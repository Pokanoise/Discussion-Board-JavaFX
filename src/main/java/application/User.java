package application;

import java.util.HashSet;
import java.util.Set;

public class User {
    private String userName;
    private String password;
    private String role;
    private Set<String> roles = new HashSet<>();

    public User(String userName) {
        this.userName = userName;
    }

    public User(String string, String string2) {
		// TODO Auto-generated constructor stub
	}

	public User(String userName2, String password, String role) {
		// TODO Auto-generated constructor stub
	}

	public void assignRole(String role) {
        roles.add(role);
    }

    public void removeRole(String role) {
        // Throw if this is the only role and it's admin
    	if ("admin".equals(role) && roles.contains("admin") && roles.size() == 1) {
    	    throw new IllegalStateException("Cannot remove your last admin role!");
    	}
        roles.remove(role);
    }

    public Set<String> getRoles() {
        return roles;
    }

    public String getUserName() { return userName; }
    public String getPassword() { return password; }
    public String getRole() { return role != null ? role : (roles.isEmpty() ? null : roles.iterator().next()); }
    public void setRole(String role) { this.role = role; if (role != null) roles.add(role); }
}
