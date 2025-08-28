package javacode;
public class CountVowelsandConsonants {
	    public static void main(String[] args) {
	        String str = "Java Programming";   // Input string
	        int vowels = 0, consonants = 0;    // Counters
	        
	       /* Logic:
	        	• Traverse string character by character.
	        	• If char ∈ {a, e, i, o, u} → vowel.
	        	• Else if alphabet → consonant */
	        str = str.toLowerCase();   
	        
	        // Traverse each character
	        for(char c : str.toCharArray()) {
	            // Check if character is an alphabet (ignore spaces, digits, special chars)
	            if(c >= 'a' && c <= 'z') {
	                
	                // Check if it’s a vowel
	                if("aeiou".indexOf(c) != -1)
	                    vowels++;
	                else
	                    consonants++;
	            }
	        }
	        System.out.println("Vowels: " + vowels);
	        System.out.println("Consonants: " + consonants);
	    }
	}