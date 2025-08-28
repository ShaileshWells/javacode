package javacode;

public class SumofDigit {

    public static void main(String[] args) {
        int num = 987;   // Number to find sum of digits
        int sum = 0;     // Variable to store the sum

        // Logic: Keep extracting the last digit using % 10,
        // add it to sum, then remove the last digit using / 10
        while (num > 0) {
            sum += num % 10;   // Extract last digit and add to sum
            num = num / 10;    // Remove last digit from number
        }
        System.out.println("Sum of Digits = " + sum);
    }
}
