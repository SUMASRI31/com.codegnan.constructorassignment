package com.codegnan.constructorassignment;
import java.util.Scanner;
public class FitLifeGym {
	public static void main(String[] args) {
	

	
	        Scanner sc = new Scanner(System.in);

	        String name = sc.nextLine();
	        int steps = sc.nextInt();
	        double calories = sc.nextDouble();

	        try {
	            validateInput(name, steps, calories);
	            System.out.printf("User: %s, Steps: %d, Calories Burned: %.2f", name, steps, calories);
	        } catch (IllegalArgumentException e) {
	            System.out.println("Error: " + e.getMessage());
	        }

	        sc.close();
	    }

	    public static void validateInput(String name, int steps, double calories) {
	        if (name == null || name.trim().isEmpty()) {
	            throw new IllegalArgumentException("Name cannot be empty");
	        }
	        if (steps < 0) {
	            throw new IllegalArgumentException("Steps must be non-negative");
	        }
	        if (calories < 0) {
	            throw new IllegalArgumentException("Calories burned must be non-negative");
	        }
	    }
	    }



