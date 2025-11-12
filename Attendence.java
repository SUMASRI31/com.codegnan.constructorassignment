package com.codegnan.constructorassignment;

public class Attendence {
	
	    private int id;
	    private String name;
	    private String status;

	    // Constructor with validation
	    public Attendence(int id, String name, String status) throws Exception {
	        if (id <= 0) {
	            throw new Exception("ID must be positive");
	        }
	        if (name == null || name.trim().isEmpty()) {
	            throw new Exception("Name cannot be empty");
	        }
	        if (!status.equalsIgnoreCase("Present") && !status.equalsIgnoreCase("Absent")) {
	            throw new Exception("Status must be \"Present\" or \"Absent\"");
	        }

	        this.id = id;
	        this.name = name;
	        this.status = capitalizeFirst(status);
	    }

	    // Helper method to format status text properly (Present/Absent)
	    private String capitalizeFirst(String text) {
	        return text.substring(0, 1).toUpperCase() + text.substring(1).toLowerCase();
	    }

	    // Method to display student attendance details
	    public void displayAttendence() {
	        System.out.println("ID: " + id + ", Name: " + name + ", Status: " + status);
	    }
	}



