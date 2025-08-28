package javacode;

public class PerfectNumber {

	public static void main(String[] args) {

// Perfect number = sum of divisors (excluding itself) = number.
		// Example: 28 → divisors = 1+2+4+7+14 = 28
		        int num = 28, sum = 0;  

		        // Loop through numbers from 1 to num/2 because no divisor can be greater than half of number).
		        for(int i = 1; i <= num/2; i++) {
		            if(num % i == 0) {     // check if i is a divisor
		                sum += i;          // add divisor to sum
		            }
		        }

		        // Compare sum of divisors with original number
		        if(sum == num)
		            System.out.println(num + " is a Perfect Number");
		        else
		            System.out.println(num + " is NOT a Perfect Number");
		    }
		}
