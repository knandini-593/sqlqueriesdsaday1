
import java.util.ArrayList;

class MenuItem {
    String name;
    double price;

    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Customer {
    String name;

    Customer(String name) {
        this.name = name;
    }
}

class Order {
    Customer customer;
    ArrayList<MenuItem> items = new ArrayList<>();

    Order(Customer customer) {
        this.customer = customer;
    }

    void addItem(MenuItem m) {
        items.add(m);
    }

    void bill() {
        double total = 0;
        System.out.println("Customer: " + customer.name);

        for (MenuItem m : items) {
            System.out.println(m.name + " " + m.price);
            total += m.price;
        }

        if (total >= 1000) {
            total = total - total * 0.10;
            System.out.println("10% Discount Applied");
        }

        System.out.println("Final Bill: " + total);
    }
}

class Restaurant {
    public static void main(String[] args) {
        Customer c = new Customer("Nandini");
        Order o = new Order(c);

        o.addItem(new MenuItem("Pizza", 500));
        o.addItem(new MenuItem("Burger", 300));
        o.addItem(new MenuItem("Biryani", 400));

        o.bill();
    }
}
