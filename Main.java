package com.codegnan.constructorassignment;
import java.util.Scanner;
public class Main {

	
		// TODO Auto-generated method stub
		
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        // Taking input
		        String name = sc.nextLine();
		        int rollNumber = sc.nextInt();
		        int grade = sc.nextInt();

		        try {
		            // Creating Student object
		            StudentMain s = new StudentMain(name, rollNumber, grade);
		            s.showProfile();
		        } catch (Exception e) {
		            // Display validation error
		            System.out.println("Error: " + e.getMessage());
		        }
		    
		


	}

}
