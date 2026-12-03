import java.util.Scanner;
import java.util.InputMismatchException;

public class FarmConnect {

    static Product[] products = new Product[50];
    static Order[] orders = new Order[100];

    
    static int productCount = 0;
    static int orderCount = 0;

    static Scanner sc = new Scanner(System.in);

   

    public static int getIntInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
            }
        }
    }

    public static double getDoubleInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return sc.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid number.");
                sc.nextLine();
            }
        }
    }

    

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("          FARMCONNECT");
            System.out.println("================================");
            System.out.println("1. Farmer");
            System.out.println("2. Buyer");
            System.out.println("3. Exit");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {

                case 1:
                    farmerMenu();
                    break;

                case 2:
                    buyerMenu();
                    break;

                case 3:
                    running = false;
                    System.out.println("Thank you for using FarmConnect!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }

        sc.close();
    }

    // =========================
    // FARMER MENU
    // =========================

    public static void farmerMenu() {

        boolean farmerRunning = true;

        while (farmerRunning) {

            System.out.println("\n---------- FARMER MENU ----------");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. View Orders");
            System.out.println("6. Update Order Status");
            System.out.println("7. Exit");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    viewProducts();
                    break;

                case 3:
                    updateProduct();
                    break;

                case 4:
                    deleteProduct();
                    break;

                case 5:
                    viewOrders();
                    break;

                case 6:
                    updateOrderStatus();
                    break;

                case 7:
                    farmerRunning = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // =========================
    // BUYER MENU
    // =========================

    public static void buyerMenu() {

        boolean buyerRunning = true;

        while (buyerRunning) {

            System.out.println("\n----------- BUYER MENU -----------");
            System.out.println("1. View Products");
            System.out.println("2. Search Product");
            System.out.println("3. Sort Products by Price");
            System.out.println("4. Place Order");
            System.out.println("5. View Order History");
            System.out.println("6. Exit");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {

                case 1:
                    viewProducts();
                    break;

                case 2:
                    searchProduct();
                    break;

                case 3:
                    sortProductsByPrice();
                    break;

                case 4:
                    placeOrder();
                    break;

                case 5:
                    viewBuyerOrders();
                    break;

                case 6:
                    buyerRunning = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // =========================
    // ADD PRODUCT
    // =========================

    public static void addProduct() {

        if (productCount >= products.length) {
            System.out.println("Product storage is full!");
            return;
        }

        System.out.println("\n---------- ADD PRODUCT ----------");

        int id = getIntInput("Enter Product ID: ");
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        double price = getDoubleInput("Enter Price: ");

        int quantity = getIntInput("Enter Quantity: ");

        if (price <= 0 || quantity <= 0) {
            System.out.println("Price and quantity must be greater than 0.");
            return;
        }

        Product product = new Product(
                id,
                name,
                category,
                price,
                quantity
        );

        products[productCount] = product;
        productCount++;

        System.out.println("Product added successfully!");
    }

    // =========================
    // VIEW PRODUCTS
    // =========================

    public static void viewProducts() {

        System.out.println("\n---------- AVAILABLE PRODUCTS ----------");

        if (productCount == 0) {
            System.out.println("No products available.");
            return;
        }

        for (int i = 0; i < productCount; i++) {

            Product product = products[i];

            System.out.println("\nProduct " + (i + 1));
            System.out.println("------------------------");

            product.displayProduct();
        }
    }

    // =========================
    // UPDATE PRODUCT
    // =========================

    public static void updateProduct() {

        System.out.println("\n---------- UPDATE PRODUCT ----------");

        if (productCount == 0) {
            System.out.println("No products available to update.");
            return;
        }

        int id = getIntInput("Enter Product ID to update: ");
        sc.nextLine();

        Product product = null;

        // Search for the product
        for (int i = 0; i < productCount; i++) {

            if (products[i].getProductId() == id) {
                product = products[i];
                break;
            }
        }

        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.println("\nProduct found!");
        product.displayProduct();

        System.out.println("\nEnter new details:");

        System.out.print("Enter new Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter new Category: ");
        String category = sc.nextLine();

        double price = getDoubleInput("Enter new Price: ");

        int quantity = getIntInput("Enter new Quantity: ");

        if (price <= 0 || quantity <= 0) {
            System.out.println("Price and quantity must be greater than 0.");
            return;
        }

        product.setProductName(name);
        product.setCategory(category);
        product.setPrice(price);
        product.setQuantity(quantity);

        System.out.println("Product updated successfully!");
    }

    // =========================
    // DELETE PRODUCT
    // =========================

    public static void deleteProduct() {

        System.out.println("\n---------- DELETE PRODUCT ----------");

        if (productCount == 0) {
            System.out.println("No products available to delete.");
            return;
        }

        int id = getIntInput("Enter Product ID to delete: ");

        int index = -1;

        // Search for the product
        for (int i = 0; i < productCount; i++) {

            if (products[i].getProductId() == id) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Product not found!");
            return;
        }

        // Shift products to the left
        for (int i = index; i < productCount - 1; i++) {
            products[i] = products[i + 1];
        }

        products[productCount - 1] = null;
        productCount--;

        System.out.println("Product deleted successfully!");
    }

    // =========================
    // SEARCH PRODUCT
    // =========================

    public static void searchProduct() {

        System.out.println("\n---------- SEARCH PRODUCT ----------");

        if (productCount == 0) {
            System.out.println("No products available.");
            return;
        }

        sc.nextLine();

        System.out.print("Enter product name to search: ");
        String searchName = sc.nextLine().trim();

        boolean found = false;

        for (int i = 0; i < productCount; i++) {

            Product product = products[i];

            if (product.getProductName()
                    .toLowerCase()
                    .contains(searchName.toLowerCase())) {

                product.displayProduct();

                System.out.println("------------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("Product not found!");
        }
    }

    // =========================
    // SORT PRODUCTS
    // =========================

    public static void sortProductsByPrice() {

        System.out.println("\n---------- PRODUCTS SORTED BY PRICE ----------");

        if (productCount == 0) {
            System.out.println("No products available.");
            return;
        }

        // Bubble Sort - ascending order of price
        for (int i = 0; i < productCount - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < productCount - 1 - i; j++) {

                if (products[j].getPrice()
                        > products[j + 1].getPrice()) {

                    Product temp = products[j];

                    products[j] = products[j + 1];

                    products[j + 1] = temp;

                    swapped = true;
                }
            }

            // Stop if array is already sorted
            if (!swapped) {
                break;
            }
        }

        viewProducts();
    }

    // =========================
    // PLACE ORDER
    // =========================

    public static void placeOrder() {

        System.out.println("\n---------- PLACE ORDER ----------");

        if (productCount == 0) {
            System.out.println("No products available.");
            return;
        }

        if (orderCount >= orders.length) {
            System.out.println("Order storage is full!");
            return;
        }

        int buyerId = getIntInput("Enter Buyer ID: ");
        sc.nextLine();

        System.out.print("Enter Buyer Name: ");
        String buyerName = sc.nextLine();

        Buyer buyer = new Buyer(buyerId, buyerName);

        int productId = getIntInput("Enter Product ID: ");

        Product selectedProduct = null;

        // Search for product
        for (int i = 0; i < productCount; i++) {

            if (products[i].getProductId() == productId) {
                selectedProduct = products[i];
                break;
            }
        }

        if (selectedProduct == null) {
            System.out.println("Product not found!");
            return;
        }

        selectedProduct.displayProduct();

        int quantity = getIntInput("\nEnter Quantity: ");

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than 0.");
            return;
        }

        Order order = new Order(
                orderCount + 5001,
                buyer,
                selectedProduct,
                quantity
        );

        try {

            order.checkStock();

            // Reduce stock after successful validation
            selectedProduct.setQuantity(
                    selectedProduct.getQuantity() - quantity
            );

            orders[orderCount] = order;
            orderCount++;

            System.out.println("\nOrder placed successfully!");

            order.displayOrder();

        } catch (OutOfStockException e) {

            System.out.println("\nOrder failed!");
            System.out.println(e.getMessage());

        } finally {

            System.out.println("Order processing completed.");
        }
    }

    // =========================
    // VIEW ORDERS
    // =========================

    public static void viewOrders() {

        System.out.println("\n---------- ORDERS ----------");

        if (orderCount == 0) {
            System.out.println("No orders available.");
            return;
        }

        for (int i = 0; i < orderCount; i++) {

            System.out.println("\nOrder " + (i + 1));
            System.out.println("------------------------");

            orders[i].displayOrder();
        }
    }

    // =========================
    // VIEW BUYER ORDERS
    // =========================

    public static void viewBuyerOrders() {

        System.out.println("\n---------- MY ORDER HISTORY ----------");

        if (orderCount == 0) {
            System.out.println("You have not placed any orders.");
            return;
        }

        int buyerId = getIntInput("Enter Buyer ID: ");

        boolean found = false;

        for (int i = 0; i < orderCount; i++) {

            Order order = orders[i];

            if (order.getBuyer().getUserId() == buyerId) {

                order.displayOrder();

                System.out.println("------------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No orders found for this buyer.");
        }
    }

    // =========================
    // UPDATE ORDER STATUS
    // =========================

    public static void updateOrderStatus() {

        System.out.println("\n---------- UPDATE ORDER STATUS ----------");

        if (orderCount == 0) {
            System.out.println("No orders available.");
            return;
        }

        int orderId = getIntInput("Enter Order ID: ");
        sc.nextLine();

        Order selectedOrder = null;

        // Search for the order
        for (int i = 0; i < orderCount; i++) {

            if (orders[i].getOrderId() == orderId) {
                selectedOrder = orders[i];
                break;
            }
        }

        if (selectedOrder == null) {
            System.out.println("Order not found!");
            return;
        }

        System.out.println("\nCurrent Order Details:");
        selectedOrder.displayOrder();

        System.out.println("\nSelect New Status:");
        System.out.println("1. Accepted");
        System.out.println("2. Shipped");
        System.out.println("3. Delivered");
        System.out.println("4. Cancelled");

        int choice = getIntInput("Enter choice: ");

        switch (choice) {

            case 1:
                selectedOrder.updateStatus("Accepted");
                break;

            case 2:
                selectedOrder.updateStatus("Shipped");
                break;

            case 3:
                selectedOrder.updateStatus("Delivered");
                break;

            case 4:
                selectedOrder.updateStatus("Cancelled");
                break;

            default:
                System.out.println("Invalid status choice!");
                return;
        }

        System.out.println("Order status updated successfully!");
        System.out.println("New Status: " + selectedOrder.getStatus());
    }
}