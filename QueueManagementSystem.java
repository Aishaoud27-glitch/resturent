
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Customer {
    int customerID;
    String customerName;
    String service;

    Customer(int customerID, String customerName,
             String service) {

        this.customerID = customerID;
        this.customerName = customerName;
        this.service = service;
    }

    void displayCustomer() {
        System.out.println("Customer ID: " + customerID);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Service: " + service);
        System.out.println("-------------------------");
    }
}

public class QueueManagementSystem {

    static Queue<Customer> queue = new LinkedList<>();
    static Scanner input = new Scanner(System.in);

    // Add Customer
    static void addCustomer() {

        System.out.print("Enter Customer ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = input.nextLine();

        System.out.print("Enter Service: ");
        String service = input.nextLine();

        Customer customer = new Customer(id, name, service);

        queue.offer(customer);

        System.out.println("Customer Added Successfully!");
    }

    // Display All Customers
    static void displayAllCustomers() {

        if (queue.isEmpty()) {
            System.out.println("Queue is Empty!");
            return;
        }

        for (Customer customer : queue) {
            customer.displayCustomer();
        }
    }

    // Display First Customer
    static void displayFirstCustomer() {

        Customer first = queue.peek();

        if (first == null) {
            System.out.println("No Customers Available!");
        } else {
            System.out.println("First Customer:");
            first.displayCustomer();
        }
    }

    // Display Last Customer
    static void displayLastCustomer() {

        if (queue.isEmpty()) {
            System.out.println("No Customers Available!");
            return;
        }

        Customer last = ((LinkedList<Customer>) queue).getLast();

        System.out.println("Last Customer:");
        last.displayCustomer();
    }

    // Process Next Customer
    static void processCustomer() {

        Customer processed = queue.poll();

        if (processed == null) {
            System.out.println("No Customers to Process!");
        } else {
            System.out.println("Customer Processed:");
            processed.displayCustomer();
        }
    }

    // Search Customer
    static void searchCustomer() {

        System.out.print("Enter Customer ID: ");
        int id = input.nextInt();

        for (Customer customer : queue) {

            if (customer.customerID == id) {
                System.out.println("Customer Found!");
                customer.displayCustomer();
                return;
            }
        }

        System.out.println("Customer Not Found!");
    }

    // Cancel Customer
    static void cancelCustomer() {

        System.out.print("Enter Customer ID: ");
        int id = input.nextInt();

        boolean removed = queue.removeIf(
                customer -> customer.customerID == id
        );

        if (removed) {
            System.out.println("Customer Cancelled!");
        } else {
            System.out.println("Customer Not Found!");
        }
    }

    // Count Customers
    static void countCustomers() {
        System.out.println("Total Customers: " + queue.size());
    }

    // Clear Queue
    static void clearQueue() {
        queue.clear();
        System.out.println("All Customers Cleared!");
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== QUEUE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Display All Customers");
            System.out.println("3. Display First Customer");
            System.out.println("4. Display Last Customer");
            System.out.println("5. Process Next Customer");
            System.out.println("6. Search Customer");
            System.out.println("7. Cancel Customer");
            System.out.println("8. Count Customers");
            System.out.println("9. Clear Queue");
            System.out.println("0. Exit");

            System.out.print("Enter Choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    addCustomer();
                    break;

                case 2:
                    displayAllCustomers();
                    break;

                case 3:
                    displayFirstCustomer();
                    break;

                case 4:
                    displayLastCustomer();
                    break;

                case 5:
                    processCustomer();
                    break;

                case 6:
                    searchCustomer();
                    break;

                case 7:
                    cancelCustomer();
                    break;

                case 8:
                    countCustomers();
                    break;

                case 9:
                    clearQueue();
                    break;

                case 0:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);
    }
}