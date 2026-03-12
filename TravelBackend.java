import java.util.Scanner;

public class TravelBackend {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Login
        System.out.println("----- SMART TRAVEL LOGIN -----");
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.println("Login Successful!\n");

        // Step 2: Destination Selection
        System.out.println("----- SELECT DESTINATION -----");
        System.out.println("1. Goa");
        System.out.println("2. Kerala");
        System.out.println("3. Paris");
        System.out.println("4. Bali");

        System.out.print("Choose destination: ");
        int dest = sc.nextInt();

        String destination = "";

        switch(dest){
            case 1: destination="Goa"; break;
            case 2: destination="Kerala"; break;
            case 3: destination="Paris"; break;
            case 4: destination="Bali"; break;
        }

        // Step 3: Package Selection
        System.out.println("\n----- SELECT PACKAGE -----");
        System.out.println("1. Basic Package - 5000");
        System.out.println("2. Standard Package - 8000");
        System.out.println("3. Premium Package - 12000");

        System.out.print("Choose package: ");
        int pack = sc.nextInt();

        int price = 0;

        switch(pack){
            case 1: price=5000; break;
            case 2: price=8000; break;
            case 3: price=12000; break;
        }

        System.out.print("Enter number of persons: ");
        int persons = sc.nextInt();

        int total = price * persons;

        // Step 4: Payment
        System.out.println("\n----- PAYMENT PROCESS -----");
        System.out.println("Total Amount: " + total);

        System.out.print("Enter Card Number: ");
        long card = sc.nextLong();

        System.out.println("Payment Successful!\n");

        // Step 5: View Ticket
        System.out.println("----- TRAVEL TICKET -----");
        System.out.println("Email: " + email);
        System.out.println("Destination: " + destination);
        System.out.println("Persons: " + persons);
        System.out.println("Amount Paid: " + total);

        // Step 6: Quotation
        System.out.println("\n----- QUOTATION -----");
        System.out.println("Thank you for booking with Smart Travel.");
        System.out.println("Have a safe and happy journey!");
    }
}