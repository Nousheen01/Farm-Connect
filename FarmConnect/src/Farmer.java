public class Farmer extends User implements Manageable {

    public Farmer(int userId, String name) {
        super(userId, name);
    }

    @Override
    public void showRole() {
        System.out.println("Role: Farmer");
    }

    @Override
    public void displayDetails() {
        System.out.println("Farmer ID: " + getUserId());
        System.out.println("Farmer Name: " + getName());
    }

    public void manageProducts() {
        System.out.println("Farmer can add, update and delete products.");
    }

    public void manageOrders() {
        System.out.println("Farmer can view and update orders.");
    }
}