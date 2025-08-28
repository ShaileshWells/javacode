package javacode;

public class PrimeFactor {
    public static void main(String[] args) {
        int num = 84;

        System.out.print("Prime Factors of " + num + ": ");
// Prime Factors of 84: 2 2 3 7

        // Loop from 2 to num
        for (int i = 2; i <= num; i++) {
            // Keep dividing num by i while it's divisible
            while (num % i == 0) {   
                System.out.print(i + " "); // Print factor
                num = num / i;             // Reduce num
            }
        }
    }
}
