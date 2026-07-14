public class InventoryManager {
    private Warehouse warehouse;
    
    public InventoryManager(Warehouse warehouse) {
        this.warehouse = warehouse;
    }
    
    public void fulfillOrder(Order order) {
        System.out.println("Fulfilling order: " + order.getId());
        // Simplified fulfillment
        for (String item : order.getItems().keySet()) {
            System.out.println("  Fulfilled " + order.getItems().get(item) + " " + item);
        }
    }
}
