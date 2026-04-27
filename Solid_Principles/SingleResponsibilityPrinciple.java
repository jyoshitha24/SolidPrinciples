class Order {
    private double total = 0;

    void addItem(double price) {
        total += price;
    }

    double getTotal() {
        return total;
    }
}

class InvoicePrinter {
    void print(Order order) {
        System.out.println("Total: " + order.getTotal());
    }
}

class DatabaseService {
    void save(Order order) {
        System.out.println("Order saved");
    }
}

public class SRPExample {
    public static void main(String[] args) {
        Order order = new Order();
        order.addItem(200);
        order.addItem(100);

        new InvoicePrinter().print(order);
        new DatabaseService().save(order);
    }
}