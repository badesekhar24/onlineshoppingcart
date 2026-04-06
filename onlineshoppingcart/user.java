package onlineshopping;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String userId;
    private String name;
    private String email;
    private String password;
    private String address;
    private String phoneNumber;
    private List<Order> orderHistory;
    
    public User(String userId, String name, String email, String password, 
                String address, String phoneNumber) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.orderHistory = new ArrayList<>();
    }
    
    // Getters and Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public List<Order> getOrderHistory() { return orderHistory; }
    
    public void addOrder(Order order) {
        orderHistory.add(order);
    }
    
    public void displayUserInfo() {
        System.out.println(ColorConstants.CYAN_BOLD + "╔════════════════════════════════════════╗");
        System.out.println("║          USER INFORMATION            ║");
        System.out.println("╚════════════════════════════════════════╝" + ColorConstants.RESET);
        System.out.println(ColorConstants.YELLOW + "User ID: " + ColorConstants.WHITE + userId);
        System.out.println(ColorConstants.YELLOW + "Name: " + ColorConstants.WHITE + name);
        System.out.println(ColorConstants.YELLOW + "Email: " + ColorConstants.WHITE + email);
        System.out.println(ColorConstants.YELLOW + "Address: " + ColorConstants.WHITE + address);
        System.out.println(ColorConstants.YELLOW + "Phone: " + ColorConstants.WHITE + phoneNumber);
    }
}