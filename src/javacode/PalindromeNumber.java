package javacode;
public class PalindromeNumber {
    public static void main(String[] args) {
        
        int num = 125;       // Number to check
        int org_num = num;   // Store original number to compare later
        int rev = 0;         // Variable to store reversed number

        // Logic: Reverse the number using % and / operations
        while (num != 0) {
            rev = rev * 10 + num % 10; // Extract last digit and build reverse
            num = num / 10;            // Remove last digit
        }

        // Compare reversed number with original
        if (org_num == rev) {
            System.out.println(org_num + " Palindrome Number");
        } else {
            System.out.println(org_num + " Not a Palindrome Number");
        }
    }
}
