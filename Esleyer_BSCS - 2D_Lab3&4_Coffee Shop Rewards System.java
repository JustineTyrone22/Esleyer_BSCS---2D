import java.util.ArrayList;
import java.util.Scanner;

public class CoffeeShop {

    // ===== Customer Class (Inner Class) =====
    static class Customer {
        String name;
        int points;
        static int totalCustomers = 0;

        // Constructor
        public Customer(String n, int p) {
            name = n;
            points = p;
            totalCustomers++;
        }

        // Add points to the customer
        public void addPoints(int amount) {
            points += amount;
            System.out.println("Nice one, " + name + "! You just earned " + amount + " points.");
        }

        // Redeem a reward if the customer has at least 100 points
        public void redeemReward() {
            if (points >= 100) {
                points -= 100;
                System.out.println("Woohoo! Free coffee for you, caffeine hero, " + name + "!");
            } else {
                System.out.println(name + ", you need at least 100 points for a reward. Keep sipping!");
            }
        }

        // Calculate how many rewards the customer can redeem
        public int getRewardsAvailable() {
            return points / 100;
        }

        // Display customer's information
        public void displayCustomerInfo() {
            System.out.println("Name: " + name);
            System.out.println("Points: " + points);
            System.out.println("Rewards Available: " + getRewardsAvailable());
            System.out.println("--------------------------");
        }

        // Show total number of customers
        public static void displayTotalCustomers() {
            System.out.println("Total customers so far: " + totalCustomers);
        }
    }

    // ===== Main Program =====
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Customer> customers = new ArrayList<>();

        // Pre-loaded customers
        customers.add(new Customer("Tyrone", 80));
        customers.add(new Customer("Aira", 120));
        customers.add(new Customer("Rica", 60));
        customers.add(new Customer("Justine", 200));

        int choice = 0;

        System.out.println("=== ☕ Café’s Justine Rewards System ===");

        // Menu loop
        while (choice != 6) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. View All Customers");
            System.out.println("2. Add New Customer");
            System.out.println("3. Add Points to a Customer");
            System.out.println("4. Redeem Reward");
            System.out.println("5. View Rewards Available");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            switch (choice) {
                case 1:
                    System.out.println("\n--- Customer List ---");
                    for (Customer c : customers) {
                        c.displayCustomerInfo();
                    }
                    Customer.displayTotalCustomers();
                    break;

                case 2:
                    System.out.print("Enter new customer name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter starting points: ");
                    int pts = sc.nextInt();
                    customers.add(new Customer(name, pts));
                    System.out.println("Customer " + name + " added successfully!");
                    break;

                case 3:
                    System.out.print("Enter customer name: ");
                    String addName = sc.nextLine();
                    boolean foundAdd = false;
                    for (Customer c : customers) {
                        if (c.name.equalsIgnoreCase(addName)) {
                            System.out.print("Enter points to add: ");
                            int addPts = sc.nextInt();
                            c.addPoints(addPts);
                            foundAdd = true;
                            break;
                        }
                    }
                    if (!foundAdd) {
                        System.out.println("Customer not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter customer name: ");
                    String redeemName = sc.nextLine();
                    boolean foundRedeem = false;
                    for (Customer c : customers) {
                        if (c.name.equalsIgnoreCase(redeemName)) {
                            c.redeemReward();
                            foundRedeem = true;
                            break;
                        }
                    }
                    if (!foundRedeem) {
                        System.out.println("Customer not found!");
                    }
                    break;

                case 5:
                    System.out.println("\n--- Rewards Overview ---");
                    for (Customer c : customers) {
                        System.out.println(c.name + " can redeem " + c.getRewardsAvailable() + " reward(s).");
                    }
                    break;

                case 6:
                    System.out.println("\nThank you for using Café’s Justine Rewards System!");
                    System.out.println("Have a great day and enjoy your coffee ☕");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again!");
            }
        }

        sc.close();
    }
}
