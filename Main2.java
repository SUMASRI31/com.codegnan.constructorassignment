package com.codegnan.constructorassignment;
import java.util.Scanner;
public class Main2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		   
		        Scanner sc = new Scanner(System.in);

		        int id = sc.nextInt();
		        sc.nextLine(); 
		        String name = sc.nextLine();
		        String status = sc.nextLine();

		        try {
		            Attendence student = new Attendence(id, name, status);
		            student.displayAttendence();
		        } catch (Exception e) {
		            System.out.println("Error: " + e.getMessage());
		        } finally {
		            sc.close();
		        }
		    }
		


	}


