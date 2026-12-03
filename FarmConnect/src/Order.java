public class Order {

    private int orderId;
    private Buyer buyer;
    private Product product;
    private int quantity;
    private double totalAmount;
    private String status;

    
    public Order(int orderId, Buyer buyer, Product product, int quantity) {
        this.orderId = orderId;
        this.buyer = buyer;
        this.product = product;
        this.quantity = quantity;
        this.totalAmount = product.getPrice() * quantity;
        this.status = "Placed";
    }

    
    public int getOrderId() {
        return orderId;
    }

    
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

  
    public Buyer getBuyer() {
        return buyer;
    }

    
    public void setBuyer(Buyer buyer) {
        this.buyer = buyer;
    }

    
    public Product getProduct() {
        return product;
    }

    
    public void setProduct(Product product) {
        this.product = product;
    }

   
    public int getQuantity() {
        return quantity;
    }

    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    
    public double getTotalAmount() {
        return totalAmount;
    }

    
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }


    public String getStatus() {
        return status;
    }

    
    public void setStatus(String status) {
        this.status = status;
    }

    
    public void updateStatus(String status) {
        this.status = status;
    }

    
    public void checkStock() throws OutOfStockException {

        if (quantity > product.getQuantity()) {
            throw new OutOfStockException(
                    "Insufficient stock! Available quantity: "
                    + product.getQuantity()
            );
        }
    }
    
    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Buyer: " + buyer.getName());
        System.out.println("Product: " + product.getProductName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Amount: " + totalAmount);
        System.out.println("Status: " + status);
    }
    
    
    
    public String getOrderSummary() {

        StringBuilder summary = new StringBuilder();

        summary.append("Order ID: ").append(orderId).append("\n");
        summary.append("Buyer: ").append(buyer.getName()).append("\n");
        summary.append("Product: ").append(product.getProductName()).append("\n");
        summary.append("Quantity: ").append(quantity).append("\n");
        summary.append("Total Amount: ").append(totalAmount).append("\n");
        summary.append("Status: ").append(status);

        return summary.toString();
    }
    
    
    
    public String getOrderStatusSummary() {

        StringBuffer statusSummary = new StringBuffer();

        statusSummary.append("Order ID: ").append(orderId);
        statusSummary.append(" | Status: ").append(status);

        return statusSummary.toString();
    }
    
    
    
}