import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Item item1 = new Item("Headphones", 15000);
        Item item2 = new Item("Keyboard", 12000);

        Customer customer = new Customer("Amina", "amina@gmail.com");

        ArrayList<Order> orders = new ArrayList<>();
        orders.add(new Order(1, customer, item1, 2));
        orders.add(new Order(2, customer, item2, 1));

        System.out.println("Filtered orders:");
        for (Order o : orders) {
            if (o.getTotalPrice() > 13000) {
                System.out.println(o);
            }
        }

        System.out.print("Enter order ID to search: ");
        int id = scanner.nextInt();

        for (Order o : orders) {
            if (o.equals(new Order(id, null, null, 0))) {
                System.out.println("Found: " + o);
            }
        }

        orders.sort(Comparator.comparingDouble(Order::getTotalPrice));

        System.out.println("Sorted orders:");
        for (Order o : orders) {
            System.out.println(o);
        }
    }
}

