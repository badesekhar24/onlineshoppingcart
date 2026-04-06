package onlineshopping;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

public class Order {
    private String orderId;
    private User user;
    private List<CartItem> items;
    private double totalAmount;
    private String orderStatus;
    private LocalDateTime orderDate;
    private Payment payment;
    private String shippingAddress;
    
    public Order(User user, List<CartItem> items, double totalAmount, String shippingAddress) {
        this.orderId = "ORD" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.user = user;
        this.items = items;
        this.totalAmount = totalAmount;
        this.orderStatus = "PENDING";
        this.orderDate = LocalDateTime.now();
        this.shippingAddress = shippingAddress;
    }
    
    // Getters and Setters
    public String getOrderId() { return orderId; }
    public User getUser() { return user; }
    public List<CartItem> getItems() { return items; }
    public double getTotalAmount() { return totalAmount; }
    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public Payment getPayment() { return payment; }
    public void setPayment(Payment payment) { this.payment = payment; }
    
    public void displayOrderSummary() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        System.out.println(ColorConstants.PURPLE_BOLD + "\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                        ORDER SUMMARY                             ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════╝" + ColorConstants.RESET);
        
        System.out.println(ColorConstants.CYAN + "Order ID: " + ColorConstants.WHITE + orderId);
        System.out.println(ColorConstants.CYAN + "Date: " + ColorConstants.WHITE + orderDate.format(formatter));
        System.out.println(ColorConstants.CYAN + "Status: " + getStatusColor() + orderStatus + ColorConstants.RESET);
        System.out.println(ColorConstants.CYAN + "Customer: " + ColorConstants.WHITE + user.getName());
        System.out.println(ColorConstants.CYAN + "Shipping Address: " + ColorConstants.WHITE + shippingAddress + "\n");
        
        System.out.println(ColorConstants.YELLOW + "Items:" + ColorConstants.RESET);
        for (CartItem item : items) {
            System.out.println(ColorConstants.WHITE + "  • " + item.getProduct().getName() + 
                             " x" + item.getQuantity() + 
                             ColorConstants.GREEN + " $" + String.format("%.2f", item.getSubtotal()) + 
                             ColorConstants.RESET);
        }
        
        System.out.println(ColorConstants.GREEN_BOLD + "\nTotal Amount: $" + String.format("%.2f", totalAmount) + 
                         ColorConstants.RESET);
        
        if (payment != null) {
            payment.displayPaymentInfo();
        }
    }
    
    private String getStatusColor() {
        switch(orderStatus) {
            case "PENDING": return ColorConstants.YELLOW;
            case "CONFIRMED": return ColorConstants.GREEN;
            case "SHIPPED": return ColorConstants.BLUE;
            case "DELIVERED": return ColorConstants.GREEN_BOLD;
            case "CANCELLED": return ColorConstants.RED;
            default: return ColorConstants.WHITE;
        }
    }
}