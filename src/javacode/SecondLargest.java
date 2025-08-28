package javacode;

public class SecondLargest {
	    public static void main(String[] args) {
	        int[] arr = {10, 20, 4, 45, 99};

	        // Initialize first and second largest as very small values
	        int first = Integer.MIN_VALUE;   // stores the largest number
	        int second = Integer.MIN_VALUE;  // stores the second largest number

	        // Traverse through the array
	        for (int num : arr) {
	            
	            // Case 1: Found a new largest number
	            if (num > first) {
	                second = first;  // update second largest before overwriting
	                first = num;     // update largest
	            } 
	            
	            // Case 2: num is smaller than first but greater than second
	            else if (num > second && num != first) {
	                second = num;    // update second largest
	            }
	        }

	        System.out.println("Second largest: " + second);
	    }
}
