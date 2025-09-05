package gymcom.example.Models;

import java.util.concurrent.atomic.AtomicInteger;

public class User {

    private static final AtomicInteger ID_GENERATOR = new AtomicInteger();

    public String username;

    public String name;

    public String password;

    public int id;

    public UserType role; // e.g., "admin", "member", "instructor"

    public User(String username, String password, String name, UserType role) {
        this.id = ID_GENERATOR.incrementAndGet();
        this.name = name;
        this.username = username;
        this.password = password;
        this.role = role;
    }
}
