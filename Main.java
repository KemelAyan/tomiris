class Main {
    static void main(String[] args) {
        Item item1 = new Item("Headphones", 15000);
        Item item2 = new Item("Keyboard", 12000);

        Customer customer1 = new Customer("Amina", "amina@gmail.com");

        Order order1 = new Order(1, customer1, item1, 2);
        Order order2 = new Order(2, customer1, item2, 1);

        item1.printInfo();
        item2.printInfo();
        customer1.printInfo();

        System.out.println("-----");
        order1.printInfo();
        System.out.println("-----");
        order2.printInfo();

        System.out.println("-----");
        if (order1.getTotalPrice() > order2.getTotalPrice()) {
            System.out.println("Order 1 is more expensive than Order 2.");
        } else if (order1.getTotalPrice() < order2.getTotalPrice()) {
            System.out.println("Order 2 is more expensive than Order 1.");
        } else {
            System.out.println("Orders have the same total price.");
        }
    }
}
