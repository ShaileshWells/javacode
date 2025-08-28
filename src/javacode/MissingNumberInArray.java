package javacode;

public class MissingNumberInArray {
	    public static void main(String[] args) {
	        // Given array from 1 to 5 but missing one number
	        int[] arr = {1, 2, 4, 5};

	        // n = highest number in the range (1 to 5)
	        int n = 5;

	        // Formula for sum of first n natural numbers = n*(n+1)/2
	        // Example: 1+2+3+4+5 = 15
	        int sum = n * (n + 1) / 2;

	        // Variable to store sum of array elements
	        int arrSum = 0;

	        // Add all numbers present in the array
	        for (int num : arr) 
	            arrSum += num; // arrSum = 1+2+4+5 = 12

	        // Missing number = (Expected Sum - Actual Sum)
	        System.out.println("Missing number: " + (sum - arrSum)); // 15 - 12 = 3
	    }
	}
