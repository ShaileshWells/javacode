package javacode;

public interface FibonaciSeries {
	    public static void main(String[] args) {
	        // Number of terms we want to print
	    	// Sequence starts with 0, 1, and every next number is the sum of the previous two:
	        int n = 7; 
	        
	        // First two numbers of Fibonacci series
	        int a = 0, b = 1; 

	        // Print the first two numbers directly
	        System.out.print(a + " " + b);

	        // Start loop from 2 because first 2 numbers are already printed
	        for (int i = 2; i < n; i++) {
	            
	            // Next Fibonacci number = sum of previous two
	            int c = a + b;

	            // Print the current Fibonacci number
	            System.out.print(" " + c);

	            // Update 'a' and 'b' for next iteration
	            a = b;  
	            b = c;
	        }
	    }
	}