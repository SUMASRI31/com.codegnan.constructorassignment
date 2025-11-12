package com.codegnan.constructorassignment;
import java.util.Scanner;
public class Main1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  
		        Scanner sc = new Scanner(System.in);

		        // Taking input
		        String brand = sc.nextLine();
		        String model = sc.nextLine();
		        double price = sc.nextDouble();

		        try {
		            Car c = new Car(brand, model, price);
		            c.displayCarInfo();
		        } catch (Exception e) {
		            System.out.println("Error: " + e.getMessage());
		        } finally {
		            sc.close();
		        }
		    }
		


	}


