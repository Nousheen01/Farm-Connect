public abstract class User {

    private int userId;
    private String name;

    // Constructor
    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    // Getter
    public int getUserId() {
        return userId;
    }

    // Setter
    public void setUserId(int userId) {
        this.userId = userId;
    }

    // Getter
    public String getName() {
        return name;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    // Abstract method
    public abstract void showRole();
}