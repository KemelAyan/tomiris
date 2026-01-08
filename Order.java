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

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return item.getPrice() * quantity;
    }

    public void printInfo() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getFullName());
        System.out.println("Item: " + item.getName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Total: " + getTotalPrice());
    }
}
