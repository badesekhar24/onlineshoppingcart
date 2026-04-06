package onlineshopping;

public class Product {
    private String productId;
    private String name;
    private String category;
    private double price;
    private int stockQuantity;
    private String description;
    private String brand;
    
    public Product(String productId, String name, String category, double price, 
                   int stockQuantity, String description, String brand) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.description = description;
        this.brand = brand;
    }
    
    // Getters and Setters
    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    
    public void reduceStock(int quantity) {
        if (quantity <= stockQuantity) {
            stockQuantity -= quantity;
        }
    }
    
    public boolean isAvailable(int quantity) {
        return stockQuantity >= quantity;
    }
    
    public void displayProduct() {
        System.out.println(ColorConstants.CYAN + "┌────────────────────────────────────────┐");
        System.out.println("│ " + ColorConstants.YELLOW_BOLD + String.format("%-35s", name) + ColorConstants.CYAN + " │");
        System.out.println("├────────────────────────────────────────┤");
        System.out.println("│ ID: " + ColorConstants.WHITE + String.format("%-33s", productId) + ColorConstants.CYAN + " │");
        System.out.println("│ Category: " + ColorConstants.WHITE + String.format("%-29s", category) + ColorConstants.CYAN + " │");
        System.out.println("│ Brand: " + ColorConstants.WHITE + String.format("%-32s", brand) + ColorConstants.CYAN + " │");
        System.out.println("│ Price: " + ColorConstants.GREEN + String.format("$%-32.2f", price) + ColorConstants.CYAN + " │");
        System.out.println("│ Stock: " + (stockQuantity > 0 ? ColorConstants.GREEN : ColorConstants.RED) + 
                          String.format("%-32d", stockQuantity) + ColorConstants.CYAN + " │");
        System.out.println("│ Description: " + ColorConstants.WHITE + String.format("%-26s", 
                          description.length() > 20 ? description.substring(0, 20) + "..." : description) + ColorConstants.CYAN + " │");
        System.out.println("└────────────────────────────────────────┘" + ColorConstants.RESET);
    }
}