package javacode;
public class PrimeNumberCheck {
	    public static void main(String[] args) {
	        int num = 29;           // Number to check if prime
	        boolean isPrime = true; // Assume number is prime initially

	        // Prime numbers are greater than 1
	        if (num <= 1) {
	            isPrime = false;    // Numbers <= 1 are NOT prime
	        } else {
	            // Logic: A prime number has no divisors other than 1 and itself
	            // So we only check divisibility from 2 to sqrt(num)
	            // Why sqrt(num)? -> If a number has a factor greater than sqrt(num),
	            // the corresponding smaller factor will already be checked
	            for (int i = 2; i <= Math.sqrt(num); i++) {
	                if (num % i == 0) {   // If divisible, then it's not prime
	                    isPrime = false;
	                    break;            // No need to check further
	                }
	            }
	        }

	        // Final result
	        if (isPrime)
	            System.out.println(num + " is Prime");
	        else
	            System.out.println(num + " is NOT Prime");
	    }
	}
