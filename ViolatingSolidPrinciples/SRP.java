class Order {
    double total = 0;

    void addItem(double price) {
        total += price;
    }

    void printInvoice() {   // ❌ extra responsibility
        System.out.println("Total: " + total);
    }

    void saveToDB() {       // ❌ extra responsibility
        System.out.println("Order saved");
    }
}

public class SRPViolation {
    public static void main(String[] args) {
        Order order = new Order();
        order.addItem(200);
        order.addItem(100);

        order.printInvoice();
        order.saveToDB();
    }
}