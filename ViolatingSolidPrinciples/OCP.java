class OrderService {
    double getPrice(String item) {
        if (item.equals("pizza")) return 200;
        else if (item.equals("burger")) return 100;
        else if (item.equals("sandwich")) return 80;
        return 0;
    }
}

public class OCPViolation {
    public static void main(String[] args) {
        OrderService service = new OrderService();
        System.out.println(service.getPrice("pizza"));
    }
}