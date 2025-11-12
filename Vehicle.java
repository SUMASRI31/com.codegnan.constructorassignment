package com.codegnan.constructorassignment;
import java.util.Scanner;
public class Vehicle {

	
		    private String type;
		    private String licensePlate;
		    private int hoursParked;

		    public Vehicle(String type, String licensePlate, int hoursParked) {
		        if (type == null || type.trim().isEmpty()) {
		            throw new IllegalArgumentException("Type cannot be empty");
		        }
		        if (licensePlate == null || licensePlate.trim().isEmpty()) {
		            throw new IllegalArgumentException("License plate cannot be empty");
		        }
		        if (hoursParked < 0) {
		            throw new IllegalArgumentException("Hours parked must be non-negative");
		        }

		        this.type = type;
		        this.licensePlate = licensePlate;
		        this.hoursParked = hoursParked;
		    }

		    public void displayVehicle() {
		        System.out.printf("Type: %s, License: %s, Hours Parked: %d%n", type, licensePlate, hoursParked);
		    }
		

		public class CityParkingServices {
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        String type = sc.nextLine();
		        String license = sc.nextLine();
		        int hours = sc.nextInt();

		        try {
		            Vehicle v = new Vehicle(type, license, hours);
		            v.displayVehicle();
		        } catch (IllegalArgumentException e) {
		            System.out.println("Error: " + e.getMessage());
		        }

		        sc.close();
		    }
		}


	}


