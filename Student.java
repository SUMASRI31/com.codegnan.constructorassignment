package com.codegnan.constructorassignment;

public class Student {
	
	    
	    String name;
	    int rollNumber;
	    int[] marks = new int[3];

	    
	    public Student() {
	        name = "Unknown";
	        rollNumber = 0;
	        marks[0] = 0;
	        marks[1] = 0;
	        marks[2] = 0;
	    }

	    // Parameterized Constructor
	    public Student(String name, int rollNumber, int[] marks) {
	        this.name = name;
	        this.rollNumber = rollNumber;
	        // Copy marks to ensure safety from external modifications
	        for (int i = 0; i < 3; i++) {
	            this.marks[i] = marks[i];
	        }
	    }

	   
	    public void displayDetails() {
	        System.out.println("Name: " + name);
	        System.out.println("Roll Number: " + rollNumber);
	        System.out.print("Marks: ");
	        for (int i = 0; i < 3; i++) {
	            System.out.print(marks[i] + " ");
	        }
	        System.out.println();
	    }

	    
	    public int calculateTotal() {
	        int total = 0;
	        for (int i = 0; i < 3; i++) {
	            total += marks[i];
	        }
	        return total;
	    }

	    // Method to calculate average marks
	    public double calculateAverage() {
	        return calculateTotal() / 3.0;
	    }
	}



