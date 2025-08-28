package javacode;

public class MinandMax {

	    public static void main(String[] args) {
	        // Input array
	        int[] arr = {10, 2, 45, 7, 99, -1};

	        // Assume first element is both min and max initially
	        int min = arr[0], max = arr[0];

	        // Traverse each number in the array
	        for (int num : arr) {
	            
	            // If current number is smaller than min → update min
	            if (num < min) 
	                min = num;

	            // If current number is greater than max → update max
	            if (num > max) 
	                max = num;
	        }

	        // Print the results
	        System.out.println("Min: " + min + ", Max: " + max); // Min = -1, Max = 99
	    }
	}
