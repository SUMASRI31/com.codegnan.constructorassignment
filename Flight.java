package com.codegnan.constructorassignment;
import java.util.Scanner;
public class Flight {

	
		// TODO Auto-generated method stub
		
		    private String flightNumber;
		    private String destination;
		    private double fare;

		    public Flight(String flightNumber, String destination, double fare) {
		        if (flightNumber == null || flightNumber.trim().isEmpty()) {
		            throw new IllegalArgumentException("Flight number cannot be empty");
		        }
		        if (destination == null || destination.trim().isEmpty()) {
		            throw new IllegalArgumentException("Destination cannot be empty");
		        }
		        if (fare <= 0) {
		            throw new IllegalArgumentException("Fare must be positive");
		        }

		        this.flightNumber = flightNumber;
		        this.destination = destination;
		        this.fare = fare;
		    }

		    public void displayFlight() {
		        System.out.printf("Flight: %s, Destination: %s, Fare: %.2f%n", flightNumber, destination, fare);
		    }
		

		public class SkyHighAirlines {
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        String flightNumber = sc.nextLine();
		        String destination = sc.nextLine();
		        double fare = sc.nextDouble();

		        try {
		            Flight f = new Flight(flightNumber, destination, fare);
		            f.displayFlight();
		        } catch (IllegalArgumentException e) {
		            System.out.println("Error: " + e.getMessage());
		        }

		        sc.close();
		    }
		}


	}


