package javacode;
public class PrintEvenOdd {
	    public static void main(String[] args) {
	        int n = 10; // We want to check numbers from 1 to 10

	        // First loop: Print all even numbers
	        System.out.println("Even numbers:");
	        for (int i = 1; i <= n; i++) {
	            if (i % 2 == 0)
	                System.out.print(i + " "); // Print even number
	        }
	        // Second loop: Print all odd numbers
	        System.out.println("\nOdd numbers:");
	        for (int i = 1; i <= n; i++) {
	            if (i % 2 != 0)
	                System.out.print(i + " "); // Print odd number
	        }
	    }
	}
