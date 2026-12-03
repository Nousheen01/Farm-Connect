public class Buyer extends User implements Manageable {

    public Buyer(int userId, String name) {
        super(userId, name);
    }

    @Override
    public void showRole() {
        System.out.println("Role: Buyer");
    }

    @Override
    public void displayDetails() {
        System.out.println("Buyer ID: " + getUserId());
        System.out.println("Buyer Name: " + getName());
    }

    public void searchProducts() {
        System.out.println("Buyer can search products.");
    }

    public void placeOrder() {
        System.out.println("Buyer can place an order.");
    }
}