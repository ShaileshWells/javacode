package javacode;

public class FactorialNumber {

    public static void main(String[] args) {
        int num = 5;        // Number for which we want to calculate factorial
        long fact = 1;      // Variable to store the factorial result, initialized as 1

        // Logic: Factorial of a number n = 1 * 2 * 3 * ... * n
        // Example: 5! = 1 * 2 * 3 * 4 * 5 = 120

        for (int i = 1; i <= num; i++) {
            fact = fact * i;  
            // On each iteration, multiply current fact with i
            // Iteration 1: fact = 1 * 1 = 1
            // Iteration 2: fact = 1 * 2 = 2
            // Iteration 3: fact = 2 * 3 = 6
            // Iteration 4: fact = 6 * 4 = 24
            // Iteration 5: fact = 24 * 5 = 120
        }

        // Finally, print the result
        System.out.println("Factorial of " + num + " = " + fact);
    }
}
