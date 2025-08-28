package javacode;

public class ReverseEachWordSentence {
	    public static void main(String[] args) {
	        String str = "Hello World Java";   // Input sentence
// Reversed Words: olleH dlroW avaJ
	        // Step 1: Split the sentence into words using space delimiter
	        String[] words = str.split(" ");  

	        String result = "";   // To store the final reversed words

	        // Step 2: Loop through each word
	        for (String word : words) {
	            String rev = "";  // Store reversed word

	            // Step 3: Reverse current word using charAt
	            for (int i = word.length() - 1; i >= 0; i--) {
	                rev += word.charAt(i);  // Append chars in reverse order
	            }

	            // Step 4: Add reversed word to final result
	            result += rev + " ";
	        }

	        // Step 5: Print final string (trim to remove last extra space)
	        System.out.println("Reversed Words: " + result.trim());
	    }
}

//way 2
       /* StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(new StringBuilder(word).reverse()).append(" ");
        }

        System.out.println("Reversed Words: " + result.toString().trim());
    }
    } */
