package javacode;

public class PalindromeCheck {
	//Reverse the string.
	//Compare with original string.
	//If equal → palindrome.
	public static void main(String[] args) {
	    String str = "madam";   // Input string to check
	    String rev = "";        // To store the reversed string

	    // Reverse the string by reading characters from end to start
	    for (int i = str.length() - 1; i >= 0; i--) {
	        rev += str.charAt(i);   // Append each character in reverse order
	    }

	    // Compare original and reversed string
	    if (str.equals(rev)) {
	        System.out.println(str + " is Palindrome");
	    } else {
	        System.out.println(str + " is NOT Palindrome");
	    }
	}
}        
        // Way 2
        /*
         * new StringBuilder(str) → create mutable string object.
         * .reverse() → reverses the characters in place.
         * .toString() → converts back to normal String.
         * str.equals(reversed) → checks if original and reversed are the same.
         
        
        // Create StringBuilder, reverse it, and convert back to String
        String reversed = new StringBuilder(str).reverse().toString();

        // Compare original and reversed
        System.out.println("This is palindrome: " + str.equals(reversed));
    }
}
*/