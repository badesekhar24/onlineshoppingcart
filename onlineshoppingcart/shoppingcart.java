package onlineshopping;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<CartItem> items;
    
    public ShoppingCart() {
        this.items = new ArrayList<>();
    }
    
    public List<CartItem> getItems() { return items; }
    
    public void addItem(Product product, int quantity) {
        if (!product.isAvailable(quantity)) {
            System.out.println(ColorConstants.RED + "Insufficient stock! Available: " + 
                             product.getStockQuantity() + ColorConstants.RESET);
            return;
        }
        
        // Check if product already in cart
        for (CartItem item : items) {
            if (item.getProduct().getProductId().equals(product.getProductId())) {
                int newQuantity = item.getQuantity() + quantity;
                if (product.isAvailable(newQuantity)) {
                    item.setQuantity(newQuantity);
                    System.out.println(ColorConstants.GREEN + "Updated quantity for " + 
                                     product.getName() + ColorConstants.RESET);
                } else {
                    System.out.println(ColorConstants.RED + "Cannot add more. Stock limit reached!" + 
                                     ColorConstants.RESET);
                }
                return;
            }
        }
        
        // Add new item
        items.add(new CartItem(product, quantity));
        System.out.println(ColorConstants.GREEN + "Added " + product.getName() + " to cart!" + 
                         ColorConstants.RESET);
    }
    
    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            CartItem removed = items.remove(index);
            System.out.println(ColorConstants.YELLOW + "Removed " + removed.getProduct().getName() + 
                             " from cart!" + ColorConstants.RESET);
        } else {
            System.out.println(ColorConstants.RED + "Invalid item index!" + ColorConstants.RESET);
        }
    }
    
    public void updateQuantity(int index, int newQuantity) {
        if (index >= 0 && index < items.size()) {
            CartItem item = items.get(index);
            Product product = item.getProduct();
            
            if (newQuantity <= 0) {
                removeItem(index);
            } else if (product.isAvailable(newQuantity)) {
                item.setQuantity(newQuantity);
                System.out.println(ColorConstants.GREEN + "Quantity updated!" + ColorConstants.RESET);
            } else {
                System.out.println(ColorConstants.RED + "Insufficient stock! Available: " + 
                                 product.getStockQuantity() + ColorConstants.RESET);
            }
        } else {
            System.out.println(ColorConstants.RED + "Invalid item index!" + ColorConstants.RESET);
        }
    }
    
    public double calculateTotal() {
        return items.stream().mapToDouble(CartItem::getSubtotal).sum();
    }
    
    public void clearCart() {
        items.clear();
        System.out.println(ColorConstants.YELLOW + "Cart cleared!" + ColorConstants.RESET);
    }
    
    public boolean isEmpty() {
        return items.isEmpty();
    }
    
    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println(ColorConstants.YELLOW + "🛒 Your cart is empty!" + ColorConstants.RESET);
            return;
        }
        
        System.out.println(ColorConstants.CYAN_BOLD + "\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                        YOUR SHOPPING CART                        ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════╝" + ColorConstants.RESET);
        System.out.println(ColorConstants.WHITE_BOLD + "No. │ Product              Price    Qty    Subtotal" + ColorConstants.RESET);
        System.out.println(ColorConstants.CYAN + "────┼────────────────────────────────────────────────────" + ColorConstants.RESET);
        
        int index = 1;
        for (CartItem item : items) {
            item.displayCartItem(index++);
        }
        
        System.out.println(ColorConstants.CYAN + "────┼────────────────────────────────────────────────────" + ColorConstants.RESET);
        System.out.println(ColorConstants.GREEN_BOLD + "Total: $" + String.format("%.2f", calculateTotal()) + 
                         ColorConstants.RESET + "\n");
    }
}