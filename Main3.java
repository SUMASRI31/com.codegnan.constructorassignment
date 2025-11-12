package com.codegnan.constructorassignment;
import java.util.Scanner;
public class Main3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		   
		        Scanner sc = new Scanner(System.in);

		        // Taking inputs
		        String name = sc.nextLine();
		        double price = sc.nextDouble();
		        sc.nextLine(); // consume newline
		        String category = sc.nextLine();

		        try {
		            MenuItem item = new MenuItem(name, price, category);
		            item.displayDetails();
		        } catch (Exception e) {
		            System.out.println("Error: " + e.getMessage());
		        } finally {
		            sc.close();
		        }
		    }
		

	}


