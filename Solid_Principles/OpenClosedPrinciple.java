interface Item {
    double getPrice();
}

class Pizza implements Item {
    public double getPrice() { return 200; }
}

class Burger implements Item {
    public double getPrice() { return 100; }
}

class OrderService {
    double calculate(Item item) {
        return item.getPrice();
    }
}

public class OCPExample {
    public static void main(String[] args) {
        Item item = new Pizza();
        System.out.println("Price: " + new OrderService().calculate(item));
    }
}