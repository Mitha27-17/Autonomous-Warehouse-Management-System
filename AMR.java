public class AMR {
    private String id;
    private Warehouse warehouse;
    private Location position;
    private int battery = 100;
    private String status = "IDLE";
    
    public AMR(String id, Warehouse warehouse) {
        this.id = id;
        this.warehouse = warehouse;
        this.position = new Location(0, 0);
    }
    
    public void pickItem(Location loc, String item, int qty) {
        System.out.println("Robot " + id + " picking " + qty + " " + item + " at " + loc);
        moveTo(loc);
    }
    
    public void deliver(Location destination) {
        System.out.println("Robot " + id + " delivering to " + destination);
        moveTo(destination);
    }
    
    private void moveTo(Location target) {
        System.out.println("  Moving from " + position + " to " + target);
        position = target;
        battery -= 10;
        if (battery < 30) {
            charge();
        }
    }
    
    private void charge() {
        System.out.println("  " + id + " charging battery...");
        battery = 100;
    }
    
    public void assignTask(Order order) {
        status = "BUSY";
        System.out.println(id + " assigned task: " + order.getId());
    }
    
    public String getId() { return id; }
}
