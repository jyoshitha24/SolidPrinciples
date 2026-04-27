public class Main {
    public static void main(String[] args) {

        Item pizza = new Pizza();
        Item burger = new Burger();

        Order order = new Order();
        order.calculateTotal(pizza.getPrice());
        order.calculateTotal(burger.getPrice());

        InvoicePrinter printer = new InvoicePrinter();
        printer.printInvoice(order);

        Discount discount = new FestivalDiscount();
        PaymentService payment = new PaymentService(discount);
        payment.pay(order.getTotal());
    }
}