interface Payment {
    void pay(double amount);
}

interface Refundable {
    void refund(double amount);
}

class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid via Cash: " + amount);
    }
}

class CardPayment implements Payment, Refundable {
    public void pay(double amount) {
        System.out.println("Paid via Card: " + amount);
    }

    public void refund(double amount) {
        System.out.println("Refund to Card: " + amount);
    }
}

public class ISPExample {
    public static void main(String[] args) {
        Payment payment = new CashPayment();
        payment.pay(500);
    }
}