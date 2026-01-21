import java.util.Objects;

public class Order {
    private int orderId;
    private Customer customer;
    private Item item;
    private int quantity;

    public Order(int orderId, Customer customer, Item item, int quantity) {
        this.orderId = orderId;
        this.customer = customer;
        this.item = item;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return item.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return "Order{id=" + orderId +
                ", customer=" + customer.getFullName() +
                ", item=" + item.getName() +
                ", quantity=" + quantity +
                ", total=" + getTotalPrice() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order)) return false;
        Order order = (Order) o;
        return orderId == order.orderId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId);
    }
}
