package f18_library;

public abstract class User {
    protected final String id;
    protected final String name;

    protected User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
