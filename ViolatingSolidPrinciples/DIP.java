class CashPayment {
    void pay(double amount) {
        System.out.println("Paid via Cash: " + amount);
    }
}

class OrderService {
    private CashPayment payment = new CashPayment(); // ❌ tightly coupled

    void checkout(double amount) {
        payment.pay(amount);
    }
}

public class DIPViolation {
    public static void main(String[] args) {
        OrderService order = new OrderService();
        order.checkout(1000);
    }
}