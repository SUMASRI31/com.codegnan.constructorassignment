package com.codegnan.constructorassignment;
import java.util.Scanner;
public class Membership {

	
		    private String name;
		    private String planType;
		    private double fee;

		    public Membership(String name, String planType, double fee) {
		        if (name == null || name.trim().isEmpty()) {
		            throw new IllegalArgumentException("Name cannot be empty");
		        }
		        if (planType == null || planType.trim().isEmpty()) {
		            throw new IllegalArgumentException("Plan type cannot be empty");
		        }
		        if (fee <= 0) {
		            throw new IllegalArgumentException("Fee must be positive");
		        }

		        this.name = name;
		        this.planType = planType;
		        this.fee = fee;
		    }

		    public void displayMembership() {
		        System.out.printf("Member: %s, Plan: %s, Fee: %.1f%n", name, planType, fee);
		    }
		

		public class PowerFitGym {
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        String name = sc.nextLine();
		        String plan = sc.nextLine();
		        double fee = sc.nextDouble();

		        try {
		            Membership m = new Membership(name, plan, fee);
		            m.displayMembership();
		        } catch (IllegalArgumentException e) {
		            System.out.println("Error: " + e.getMessage());
		        }

		        sc.close();
		    }
		}


	}


