interface Item {
    double getPrice();
}

class Pizza implements Item {
    public double getPrice() { return 200; }
}

class FreeItem implements Item {
    public double getPrice() {
        throw new RuntimeException("No price"); // ❌ breaks behavior
    }
}

class OrderService {
    void printPrice(Item item) {
        System.out.println("Price: " + item.getPrice());
    }
}

public class LSPViolation {
    public static void main(String[] args) {
        OrderService service = new OrderService();

        service.printPrice(new Pizza());
        service.printPrice(new FreeItem()); // ❌ error
    }
}