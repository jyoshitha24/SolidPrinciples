interface PaymentSystem {
    void pay(double amount);
    void refund(double amount);
    void applyDiscount(); // ❌ unnecessary
}

class CashPayment implements PaymentSystem {
    public void pay(double amount) {
        System.out.println("Paid cash: " + amount);
    }

    public void refund(double amount) {
        System.out.println("Refund cash: " + amount);
    }

    public void applyDiscount() {
        // ❌ not needed
        System.out.println("No discount");
    }
}

public class ISPViolation {
    public static void main(String[] args) {
        PaymentSystem payment = new CashPayment();
        payment.pay(500);
    }
}