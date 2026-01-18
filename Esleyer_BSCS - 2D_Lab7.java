import java.util.ArrayList;
import java.util.Iterator;

// ENUM
enum OrderStatus {
    PENDING,
    PAID,
    SHIPPED,
    CANCELLED
}

// INTERFACE
interface Payable {
    void pay();
}

// ABSTRACT CLASS
abstract class Order {

    private int orderId;
    private double amount;
    private OrderStatus status;

    public Order(int orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
        this.status = OrderStatus.PENDING;
    }

    public int getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    protected void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void setAmount(double amount) {
        if (amount < 0) {
            System.out.println("⚠ Warning: Amount cannot be negative. Update ignored.");
            return;
        }
        this.amount = amount;
    }

    public String getOrderSummary() {
        return "Order #" + orderId +
               " | Amount: ₱" + String.format("%.2f", amount) +
               " | Status: " + status;
    }

    public abstract void processOrder();
}

// CONCRETE CLASS
class OnlineOrder extends Order implements Payable {

    public OnlineOrder(int orderId, double amount) {
        super(orderId, amount);
    }

    @Override
    public void processOrder() {
        System.out.println("Processing your order. Please wait...");
    }

    @Override
    public void pay() {
        setStatus(OrderStatus.PAID);
        System.out.println("Payment received successfully. Thank you!");
    }

    public void cancelOrder() {
        setStatus(OrderStatus.CANCELLED);
        System.out.println("The order has been cancelled as requested.");
    }
}

// MAIN CLASS (ONLY PUBLIC CLASS)
public class OrderApp {

    public static void main(String[] args) {

        ArrayList<Order> orders = new ArrayList<>();

        OnlineOrder order1 = new OnlineOrder(101, 850.00);
        OnlineOrder order2 = new OnlineOrder(102, 1200.00);
        OnlineOrder order3 = new OnlineOrder(103, 300.00);

        orders.add(order1);
        orders.add(order2);
        orders.add(order3);

        order1.processOrder();
        order1.pay();

        order2.processOrder();
        order2.pay();

        order3.setAmount(-50);
        order3.cancelOrder();

        System.out.println("\n--- Order Review ---");

        Iterator<Order> iterator = orders.iterator();

        while (iterator.hasNext()) {
            Order currentOrder = iterator.next();
            System.out.println(currentOrder.getOrderSummary());

            if (currentOrder.getStatus() == OrderStatus.CANCELLED) {
                System.out.println("Cancelled order detected. Removing from records.");
                iterator.remove();
            }
        }

        System.out.println("\nRemaining active orders: " + orders.size());
    }
}
