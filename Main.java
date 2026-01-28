import java.util.*;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        while(true) {
            System.out.println("Welcome Online Shopping System");
            System.out.println("What service do you need?");
            System.out.println("1.add Customer\n" +
                    "2.add item\n" +
                    "3.add order\n" +
                    "4.sorting tables\n" +
                    "5.delete items in table");
            int a=in.nextInt();
            in.nextLine();
            if (a == 1) {
                System.out.print("Enter name: ");
                String name = in.nextLine();

                System.out.print("Enter email: ");
                String email = in.nextLine();

                System.out.print("Enter phone: ");
                String phone = in.nextLine();

                CustomerDAO.saveCustomer(name, email, phone);

                System.out.println("Data saved to database oop_db");
            }
            if (a == 2) {
                System.out.print("Enter item name: ");
                String itemName = in.nextLine();

                System.out.print("Enter item price: ");
                double price = in.nextDouble();

                ItemDAO.saveItem(itemName, price);

                System.out.println("Item saved to database oop_db");
            }
            if (a == 3) {
                System.out.println("Order ID:");
                int id=in.nextInt();
                in.nextLine();
                System.out.println("Customer name:");
                String customer=in.nextLine();
                System.out.println("Item name:");
                String itemname=in.nextLine();
                System.out.print("Enter quantity: ");
                int quantity = in.nextInt();
                OrderDAO.saveOrder(customer,itemname,quantity);
                System.out.println("Order saved to database oop_db");
            }
            if(a==4){
                System.out.println("Sorting tables:1.Item by Price 2.Customer by Name 3.Order by Quantity");
                int b=in.nextInt();
                in.nextLine();
                if(b==1){
                    ItemDAO.sortItemsByPrice();
                }if(b==2){
                    CustomerDAO.sortCustomersByName();
                }if(b==3){
                    OrderDAO.sortOrdersByQuantity();
                }else{
                    System.out.println("Incorrect");
                }
            }
            if (a == 5) {
                System.out.println("Delete: 1.Item 2.Customer 3.Order");
                int d = in.nextInt();

                System.out.print("Enter ID to delete: ");
                int id = in.nextInt();

                if (d == 1) {
                    ItemDAO.deleteItemById(id);
                } else if (d == 2) {
                    CustomerDAO.deleteCustomerById(id);
                } else if (d == 3) {
                    OrderDAO.deleteOrderById(id);
                } else {
                    System.out.println("Incorrect choice");
                }
            }

        }
    }

}


