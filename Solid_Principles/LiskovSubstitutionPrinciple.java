interface Item {
    double getPrice();
}

class Pizza implements Item {
    public double getPrice() { return 200; }
}

class Burger implements Item {
    public double getPrice() { return 100; }
}

class DiscountedItem implements Item {
    public double getPrice() { return 50; }
}

class OrderService {
    void printPrice(Item item) {
        System.out.println("Price: " + item.getPrice());
    }
}

public class LSPExample {
    public static void main(String[] args) {
        OrderService service = new OrderService();

        service.printPrice(new Pizza());
        service.printPrice(new Burger());
        service.printPrice(new DiscountedItem());
    }
}