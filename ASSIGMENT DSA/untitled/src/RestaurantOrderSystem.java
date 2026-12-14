import java.util.Scanner;

class Order {
    int id;
    String customer;
    String food;
    double price;

    Order(int id, String customer, String food, double price) {
        this.id = id;
        this.customer = customer;
        this.food = food;
        this.price = price;
    }

    public Order() {

    }
}

public class RestaurantOrderSystem {

    static Order[] queue = new Order[50];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice = 0;

        while (choice != 9) {
            System.out.println();
            System.out.println("Restaurant Order System ");
            System.out.println("1. Add Order");
            System.out.println("2. Display All Orders");
            System.out.println("3. Display First Order");
            System.out.println("4. Display Last Order");
            System.out.println("5. Process Next Order");
            System.out.println("6. Cancel Order");
            System.out.println("7. Remaining Orders");
            System.out.println("8. Clear All Orders");
            System.out.println("9. Exit");
            System.out.print("Choose: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Enter a number 1 - 9");
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1:
                    addOrder();
                    break;
                case 2:
                    displayAll();
                    break;
                case 3:
                    displayFirst();
                    break;
                case 4:
                    displayLast();
                    break;
                case 5:
                    processNext();
                    break;
                case 6:
                    cancelOrder();
                    break;
                case 7:
                    System.out.println("Remaining orders: " + count);
                    break;
                case 8:
                    clearAll();
                    break;
                case 9:
                    System.out.println("Bye");
                    break;
                default:
                    System.out.println("Wrong choice");
                    break;
            }
        }
    }

    static void addOrder() {
        if (count == 500) {
            System.out.println("Queue is full");
            return;
        }

        try {
            Order o = new Order();

            System.out.print("Order ID: ");
            o.id = Integer.parseInt(sc.nextLine());

            if (findIndex(o.id) != -1) {
                System.out.println("This ID is already used");
                return;
            }

            System.out.print("Customer name: ");
            o.customer = sc.nextLine();

            System.out.print("Food name: ");
            o.food = sc.nextLine();

            System.out.print("Price: ");
            o.price = Double.parseDouble(sc.nextLine());

            queue[count] = o;
            count++;
            System.out.println("The Added Oder IS:");
            System.out.println(o.id + " " + o.customer + " " + o.food + " $" + o.price);
        } catch (Exception e) {
            System.out.println("Wrong input, ID and price must be numbers");
        }
    }

    static void displayAll() {
        if (count == 0) {
            System.out.println("There Is No Orders");
            return;
        }


        System.out.println("The remaining orders are:");
        for (int i = 0; i < count; i++) {
            System.out.println(queue[i].id + " " + queue[i].customer + " "
                    + queue[i].food + " $" + queue[i].price);
        }
    }

    static void displayFirst() {
        if (count == 0) {
            System.out.println("There Is No Orders");
            return;
        }
        System.out.println("First Oder Is: " + queue[0].id + " " + queue[0].customer
                + " " + queue[0].food + " $" + queue[0].price);
    }

    static void displayLast() {
        if (count == 0) {
            System.out.println("No orders");
            return;
        }
        System.out.println("The Last Oder Is: " + queue[count - 1].id + " " + queue[count - 1].customer
                + " " + queue[count - 1].food + " $" + queue[count - 1].price);
    }

    static void processNext() {
        if (count == 0) {
            System.out.println("There Is No Orders");
            return;
        }
        System.out.println("The Processed Order IS " + queue[0].id);
        removeAt(0);
    }

    static void cancelOrder() {
        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine());
            int index = findIndex(id);

            if (index == -1) {
                System.out.println("The Oder Wasn't Founded");
            } else {
                removeAt(index);
                System.out.println("The Oder Was Cancelled.");
            }
        } catch (Exception e) {
            System.out.println("Enter a number");
        }
    }

    static void clearAll() {
        for (int i = 0; i < count; i++) {
            queue[i] = null;
        }
        count = 0;
        System.out.println("All Oders Was Cleared. ");
    }

    // look for the id, return -1 if it is not there
    static int findIndex(int id) {
        for (int i = 0; i < count; i++) {
            if (queue[i].id == id) {
                return i;
            }
        }
        return -1;
    }

    /// Deleting order and shifting others
    static void removeAt(int index) {
        for (int i = index; i < count - 1; i++) {
            queue[i] = queue[i + 1];
        }
        queue[count - 1] = null;
        count--;
    }
}
