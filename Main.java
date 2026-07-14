public class Main {
    public static void main(String[] args) {
        System.out.println("Starting Autonomous Warehouse Management System (AWMS) - Java Edition");
        
        Warehouse wh = new Warehouse(10, 5);
        InventoryManager invManager = new InventoryManager(wh);
        
        // Add inventory
        String[] items = {"WidgetA", "GadgetB", "ToolC"};
        for (String item : items) {
            wh.addInventory(item, (int)(Math.random() * 40) + 10);
        }
        
        // Create robots
        AMR[] robots = new AMR[3];
        for (int i = 0; i < 3; i++) {
            robots[i] = new AMR("R" + i, wh);
        }
        
        // Create orders
        for (int i = 0; i < 5; i++) {
            Order order = new Order("ORD-" + (i+1));
            order.addItem(items[(int)(Math.random()*items.length)], (int)(Math.random()*5)+1);
            order.addItem(items[(int)(Math.random()*items.length)], (int)(Math.random()*4)+1);
            
            System.out.println("\nProcessing " + order);
            invManager.fulfillOrder(order);
            
            // Assign to a robot
            AMR robot = robots[(int)(Math.random()*robots.length)];
            robot.assignTask(order);
            
            for (String item : order.getItems().keySet()) {
                Location loc = wh.getRandomLocation();
                robot.pickItem(loc, item, order.getItems().get(item));
            }
            robot.deliver(new Location(9, 4));
            order.setStatus("COMPLETED");
            System.out.println("Order " + order.getId() + " completed by " + robot.getId());
        }
        
        System.out.println("\n=== Simulation Complete ===");
        wh.printInventory();
    }
}
