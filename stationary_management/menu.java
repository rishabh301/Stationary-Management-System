package stationary_management;

import java.util.ArrayList;
import java.util.Scanner;

//Product class
class Product {
 int id;
 String name;
 double price;
 int quantity;

 Product(int id, String name, double price, int quantity) {
     this.id = id;
     this.name = name;
     this.price = price;
     this.quantity = quantity;
 }
}

public class menu {

	static ArrayList<Product> products = new ArrayList<>();
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=============================");
            System.out.println(" Stationary Management System");
            System.out.println("=============================");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. update Product details");
            System.out.println("4. Generate Bill");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct(sc);
                    break;

                case 2:
                    viewProducts();
                    break;
                    
                case 3:
                	updateProduct(sc,products);
                	break;
                	
                case 4:
                	generateBill(sc,products);
                	break;
                	
//                case 5:
//                	System.out.println("Please Enter total amount :");
//                	int amt = sc.nextInt();
//                	paymentMethod(sc,amt);

                case 0:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
        
     
        

       
	}
	
	// Add Product
	static void addProduct(Scanner sc) {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        sc.nextLine(); // clear buffer

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        products.add(new Product(id, name, price, quantity));
        System.out.println("Product added successfully!");
    }
	

	// View Products
    static void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        System.out.println("\nID\tName\tPrice\tQty");
        for (Product p : products) {
            System.out.println(p.id + "\t" + p.name + "\t" + p.price + "\t" + p.quantity);
        }
    }
    
    static void updateProduct(Scanner sc, ArrayList<Product> products) {

        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();

        boolean found = false;

        for (Product p : products) {
            if (p.id == id) {

                found = true;
                System.out.println("\nWhat do you want to update?");
                System.out.println("1. Name");
                System.out.println("2. Price");
                System.out.println("3. Quantity");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                switch (choice) {
                    case 1:
                        System.out.print("Enter new name: ");
                        p.name = sc.nextLine();
                        System.out.println("Product name updated successfully!");
                        break;

                    case 2:
                        System.out.print("Enter new price: ");
                        p.price = sc.nextDouble();
                        System.out.println("Product price updated successfully!");
                        break;

                    case 3:
                        System.out.print("Enter new quantity: ");
                        p.quantity = sc.nextInt();
                        System.out.println("Product quantity updated successfully!");
                        break;

                    default:
                        System.out.println("Invalid option!");
                }
                break;
            }
        }

        if (!found) {
            System.out.println("Product with given ID not found!");
        }
    }
    
    static void generateBill(Scanner sc,ArrayList<Product> products) {

        if (products.isEmpty()) {
            System.out.println("No products available for billing.");
            return;
        }

        double subtotal = 0;

        System.out.println("\n========= BILL =========");
        System.out.println("ID\tName\tPrice\tQty\tTotal");

        for (Product p : products) {
            double total = p.price * p.quantity;
            subtotal += total;

            System.out.println(
                    p.id + "\t" +
                    p.name + "\t" +
                    p.price + "\t" +
                    p.quantity + "\t" +
                    total
            );
        }

        double gst = subtotal * 0.18;
        double finalAmount = subtotal + gst;

        System.out.println("------------------------");
        System.out.println("Subtotal : " + subtotal);
        System.out.println("GST (18%): " + gst);
        System.out.println("Total Payable: " + finalAmount);
        System.out.println("========================");
        
        System.out.println("would you like to proceed with Payment : Enter (y/n)");
        char value = sc.next().charAt(0);
        if(value == 'y')
        {
        	paymentMethod(sc,finalAmount);
        }
        else
        {
        	System.out.println("you have to make payment ;)");
        	paymentMethod(sc,finalAmount);
        }
    }
    
    
    static void paymentMethod(Scanner sc, double amount) {

        System.out.println("\nSelect Payment Method");
        System.out.println("1. UPI");
        System.out.println("2. Debit Card");
        System.out.println("3. Credit Card");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();
        sc.nextLine(); // clear buffer

        switch (choice) {

            case 1:
                System.out.print("Enter UPI ID: ");
                String upiId = sc.nextLine();

                System.out.print("Enter UPI Password: ");
                String upiPwd = sc.nextLine();

                System.out.println("UPI Payment Successful!");
                break;

            case 2:
                System.out.print("Enter Debit Card Number: ");
                String debitNo = sc.nextLine();

                System.out.print("Enter CVV: ");
                String debitCvv = sc.nextLine();

                System.out.println("Debit Card Payment Successful!");
                break;

            case 3:
                System.out.print("Enter Credit Card Number: ");
                String creditNo = sc.nextLine();

                System.out.print("Enter CVV: ");
                String creditCvv = sc.nextLine();

                System.out.println("Credit Card Payment Successful!");
                break;

            default:
                System.out.println("Invalid payment option!");
                return;
        }

        System.out.println("Amount Paid: " + amount);
        System.out.println("Thank you for shopping!");
    }



	
}
