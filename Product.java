package com.codegnan.constructorassignment;
import java.util.Scanner;
public class Product {

	
		// TODO Auto-generated method stub
		
		    private String name;
		    private double price;
		    private int quantity;

		    public Product(String name, double price, int quantity) {
		        if (name == null || name.trim().isEmpty()) {
		            throw new IllegalArgumentException("Name cannot be empty");
		        }
		        if (price <= 0) {
		            throw new IllegalArgumentException("Price must be positive");
		        }
		        if (quantity < 0) {
		            throw new IllegalArgumentException("Quantity must be non-negative");
		        }

		        this.name = name;
		        this.price = price;
		        this.quantity = quantity;
		    }

		    public void displayProduct() {
		        System.out.printf("Product: %s, Price: %.2f, Quantity: %d%n", name, price, quantity);
		    }
		

		public class ShopEasy{
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        String name = sc.nextLine();
		        double price = sc.nextDouble();
		        int quantity = sc.nextInt();

		        try {
		            Product p = new Product(name, price, quantity);
		            p.displayProduct();
		        } catch (IllegalArgumentException e) {
		            System.out.println("Error: " + e.getMessage());
		        }

		        sc.close();
		    }
		

		
		}
}



