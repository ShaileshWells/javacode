package javacode;
public class PrimeRange {
	    public static void main(String[] args) {
	        int start = 10, end = 30;
	        //Prime Numbers: 11 13 17 19 23 29 
	        System.out.print("Prime Numbers: ");
	        // Loop from start → end
	        for (int i = start; i <= end; i++) {
	            boolean isPrime = true;   // Assume i is prime
	            // Prime numbers must be greater than 1
	            if (i <= 1) continue;     // Skip 0, 1, and negatives
	            // Check divisibility from 2 → i/2
	            for (int j = 2; j <= i / 2; j++) {
	                if (i % j == 0) {     // If divisible → not prime
	                    isPrime = false;
	                    break;            // No need to check further
	                }
	            }
	         // If still prime → print it
	            if (isPrime)
	                System.out.print(i + " ");
	        }
	    }
	}