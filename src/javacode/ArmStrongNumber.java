package javacode;

public class ArmStrongNumber {

	    public static void main(String[] args) {
	        int num = 153;             // Number to check
	        int original = num;        // Store original number for comparison
	        int result = 0;            // To store sum of powers
	        int digits = String.valueOf(num).length(); 
	        // Find total digits (e.g., 153 has 3 digits)

	        // Logic: Extract each digit and raise it to the power of digits
	        while (num > 0) {
	            int digit = num % 10;  // Extract last digit
	            result += Math.pow(digit, digits); 
	            // Add digit^digits to result
	            num = num / 10;        // Remove last digit
	        }

	        // Compare sum with original number
	        if (result == original) {
	            System.out.println(original + " is an Armstrong Number");
	        } else {
	            System.out.println(original + " is NOT an Armstrong Number");
	        }
	    }
	}