package onlineshopping;

public class CartItem {
    private Product product;
    private int quantity;
    
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
    
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }
    
    public void displayCartItem(int index) {
        System.out.println(ColorConstants.YELLOW + String.format("%-3d", index) + ColorConstants.RESET + 
                          " │ " + ColorConstants.CYAN + String.format("%-20s", product.getName()) + 
                          ColorConstants.GREEN + String.format(" $%-8.2f", product.getPrice()) + 
                          ColorConstants.WHITE + " x" + String.format("%-3d", quantity) + 
                          ColorConstants.PURPLE + " = $" + String.format("%-8.2f", getSubtotal()) + 
                          ColorConstants.RESET);
    }
}