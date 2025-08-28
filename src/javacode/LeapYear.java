package javacode;

public class LeapYear {
	    public static void main(String[] args) {
	        int year = 2024; // Year to check
	        // 1. Divisible by 400 (e.g., 2000, 2400), OR
	        // 2. Divisible by 4 but NOT divisible by 100 (e.g., 2024, 2028)
	        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
	            System.out.println(year + " is a Leap Year");
	        } else {
	            System.out.println(year + " is NOT a Leap Year");
	        }
	    }
	}
