package com.codegnan.constructorassignment;

public class MenuItem {
	
	    private String name;
	    private double price;
	    private String category;

	    // Constructor with validation
	    public MenuItem(String name, double price, String category) throws Exception {
	        if (name == null || name.trim().isEmpty()) {
	            throw new Exception("Name cannot be empty");
	        }
	        if (price <= 0) {
	            throw new Exception("Price must be positive");
	        }
	        if (category == null || category.trim().isEmpty()) {
	            throw new Exception("Category cannot be empty");
	        }

	        this.name = name;
	        this.price = price;
	        this.category = category;
	    }

	    // Method to display menu item details
	    public void displayDetails() {
	        System.out.printf("Item: %s, Price: %.2f, Category: %s%n", name, price, category);
	    }
	}




