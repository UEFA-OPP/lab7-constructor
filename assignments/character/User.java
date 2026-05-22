import java.util.UUID;

public class User {
    private final String username;
    private final String id;

    public User(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Hereglegchiin ner zailshgui");
        }
        this.username = username;
        this.id = UUID.randomUUID().toString();
    }

    public String getUsername() {
        return username;
    }

    public String getId() {
        return id;
    }
}