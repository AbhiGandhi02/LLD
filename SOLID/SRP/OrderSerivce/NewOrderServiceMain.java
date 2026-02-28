package OrderSerivce;
import java.util.*;

// Before: One class doing three unrelated jobs
// class OrderService {
//     private Map<String, Integer> inventory = new HashMap<>();
//     private List<String> orders = new ArrayList<>();

//     public OrderService() {
//         inventory.put("LAPTOP", 10);
//         inventory.put("PHONE", 25);
//         inventory.put("TABLET", 15);
//     }

//     public void placeOrder(String productId, int quantity, String customerEmail) {
//         // Responsibility 1: Inventory check
//         Integer stock = inventory.get(productId);
//         if (stock == null || stock < quantity) {
//             System.out.println("Insufficient stock for " + productId);
//             return;
//         }

//         // Responsibility 2: Order processing
//         double pricePerUnit = 100.0; // Simplified pricing
//         double total = pricePerUnit * quantity;
//         String orderId = "ORD-" + (orders.size() + 1);
//         orders.add(orderId);

//         // Responsibility 3: Update inventory
//         inventory.put(productId, stock - quantity);

//         // Responsibility 4: Send notification
//         System.out.println("Email to " + customerEmail + ": Order " + orderId
//             + " confirmed. Total: $" + total);
//     }
// }

// TODO: Refactor into OrderProcessor, InventoryManager, and NotificationService.
class InventoryManager{
    private Map<String, Integer> inventory = new HashMap<>();

    public InventoryManager() {
        inventory.put("LAPTOP", 10);
        inventory.put("PHONE", 25);
        inventory.put("TABLET", 15);
    }

    public boolean hasStock(String productId, int quantity){
        Integer stock = inventory.get(productId);
        return stock != null && quantity <= stock;
    }

    public void reduceStock(String productId, int quantity){
        inventory.put(productId, inventory.get(productId)-quantity);
    }
}

class NotificationService{
    public void sendConfirmationEmail(String email, String orderId, double total){
        System.out.println("Email to " + email + ": Order " + orderId
            + " confirmed. Total: $" + total);
    }
}

class OrderProcessor{
    InventoryManager inventoryManager;
    NotificationService notificationService;
    List<String> orders = new ArrayList<>();

    OrderProcessor(InventoryManager inventoryManager, NotificationService notificationService){
        this.inventoryManager = inventoryManager;
        this.notificationService = notificationService;
    }

    public void placeOrder(String productId, int quantity, String customerEmail){
        if(!inventoryManager.hasStock(productId, quantity)){
            System.out.println("Insufficient stock for " + productId);
            return;
        }

        double pricePerUnit = 100.0; 
        double total = pricePerUnit * quantity;
        String orderId = "ORD-" + (orders.size() + 1);
        orders.add(orderId);    

        inventoryManager.reduceStock(productId, quantity);

        notificationService.sendConfirmationEmail(customerEmail, orderId, total);    
    }
}

public class NewOrderServiceMain {
    public static void main(String[] args) {
        // After refactoring, usage should look like:
        InventoryManager inventory = new InventoryManager();
        NotificationService notifications = new NotificationService();
        OrderProcessor processor = new OrderProcessor(inventory, notifications);
        processor.placeOrder("LAPTOP", 2, "alice@example.com");
    }
}