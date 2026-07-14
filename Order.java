import java.util.*;

public class Order {
    private String id;
    private Map<String, Integer> items = new HashMap<>();
    private String status = "PENDING";
    
    public Order(String id) {
        this.id = id;
    }
    
    public void addItem(String item, int qty) {
        items.put(item, qty);
    }
    
    public Map<String, Integer> getItems() {
        return items;
    }
    
    public String getId() { return id; }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return id + " " + items + " [" + status + "]";
    }
}
