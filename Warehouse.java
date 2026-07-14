import java.util.*;

public class Warehouse {
    private int width, height;
    private Map<Location, Integer> inventory = new HashMap<>();
    private List<AMR> robots = new ArrayList<>();
    
    public Warehouse(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    public void addInventory(String item, int quantity) {
        Location loc = new Location((int)(Math.random()*width), (int)(Math.random()*height));
        inventory.put(loc, inventory.getOrDefault(loc, 0) + quantity);
        System.out.println("Added " + quantity + " " + item + " at " + loc);
    }
    
    public Location getRandomLocation() {
        return new Location((int)(Math.random()*width), (int)(Math.random()*height));
    }
    
    public void printInventory() {
        System.out.println("Current Inventory:");
        inventory.forEach((loc, qty) -> System.out.println(loc + " : " + qty + " items"));
    }
}
