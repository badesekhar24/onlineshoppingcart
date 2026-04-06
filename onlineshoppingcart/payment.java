package onlineshopping;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Payment {
    private String paymentId;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;
    private LocalDateTime paymentDate;
    private String transactionId;
    
    public Payment(double amount, String paymentMethod) {
        this.paymentId = "PAY" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = "PENDING";
        this.paymentDate = LocalDateTime.now();
        this.transactionId = "TXN" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();
    }
    
    // Getters and Setters
    public String getPaymentId() { return paymentId; }
    public double getAmount() { return amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public LocalDateTime getPaymentDate() { return paymentDate; }
    public String getTransactionId() { return transactionId; }
    
    public boolean processPayment() {
        // Simulate payment processing
        System.out.println(ColorConstants.YELLOW + "\n⏳ Processing payment..." + ColorConstants.RESET);
        
        try {
            Thread.sleep(2000); // Simulate processing time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Simulate successful payment (90% success rate)
        boolean success = Math.random() < 0.9;
        
        if (success) {
            this.paymentStatus = "COMPLETED";
            System.out.println(ColorConstants.GREEN + "✅ Payment successful!" + ColorConstants.RESET);
        } else {
            this.paymentStatus = "FAILED";
            System.out.println(ColorConstants.RED + "❌ Payment failed! Please try again." + ColorConstants.RESET);
        }
        
        return success;
    }
    
    public void displayPaymentInfo() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        System.out.println(ColorConstants.CYAN_BOLD + "\n╔════════════════════════════════════════╗");
        System.out.println("║           PAYMENT DETAILS             ║");
        System.out.println("╚════════════════════════════════════════╝" + ColorConstants.RESET);
        
        System.out.println(ColorConstants.YELLOW + "Payment ID: " + ColorConstants.WHITE + paymentId);
        System.out.println(ColorConstants.YELLOW + "Transaction ID: " + ColorConstants.WHITE + transactionId);
        System.out.println(ColorConstants.YELLOW + "Amount: " + ColorConstants.GREEN + "$" + String.format("%.2f", amount));
        System.out.println(ColorConstants.YELLOW + "Method: " + ColorConstants.WHITE + paymentMethod);
        System.out.println(ColorConstants.YELLOW + "Date: " + ColorConstants.WHITE + paymentDate.format(formatter));
        System.out.println(ColorConstants.YELLOW + "Status: " + 
                         (paymentStatus.equals("COMPLETED") ? ColorConstants.GREEN : ColorConstants.RED) + 
                         paymentStatus + ColorConstants.RESET);
    }
}