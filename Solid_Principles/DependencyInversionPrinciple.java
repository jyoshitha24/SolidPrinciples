interface Payment {
    void pay(double amount);
}

class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid via Cash: " + amount);
    }
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid via Card: " + amount);
    }
}

class OrderService {
    private Payment payment;

    OrderService(Payment payment) {
        this.payment = payment;
    }

    void checkout(double amount) {
        payment.pay(amount);
    }
}

public class DIPExample {
    public static void main(String[] args) {
        Payment payment = new CardPayment();
        OrderService order = new OrderService(payment);
        order.checkout(1000);
    }
}