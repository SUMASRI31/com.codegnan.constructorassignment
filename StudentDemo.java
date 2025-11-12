package com.codegnan.constructorassignment;

public class StudentDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        // Create object using default constructor
		        Student s1 = new Student();

		        // Create object using parameterized constructor
		        int[] marks = {85, 90, 80};
		        Student s2 = new Student("Alice", 101, marks);

		        // Display details for both students
		        System.out.println("=== Student 1 Details ===");
		        s1.displayDetails();
		        System.out.println("Total Marks: " + s1.calculateTotal());
		        System.out.println("Average Marks: " + s1.calculateAverage());
		        System.out.println();

		        System.out.println("=== Student 2 Details ===");
		        s2.displayDetails();
		        System.out.println("Total Marks: " + s2.calculateTotal());
		        System.out.println("Average Marks: " + s2.calculateAverage());
		    
		


	}

}
