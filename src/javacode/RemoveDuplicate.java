package javacode;
import java.util.*;
public class RemoveDuplicate {

	    public static void main(String[] args) {
	        // Input string with duplicate characters
	        String input = "aabbccde";

	        // StringBuilder is used to build the final string efficiently
	        StringBuilder result = new StringBuilder();

	        // HashSet to keep track of characters we have already seen
	        // (Set does not allow duplicates)
	        Set<Character> seen = new HashSet<>();

	        // Convert string to character array and iterate through each char
	        for (char c : input.toCharArray()) {

	            // Check if character is already present in the set
	            if (!seen.contains(c)) {
	                // If not present, add it to the set (mark as seen)
	                seen.add(c);

	                // And append it to the result (only first occurrence is added)
	                result.append(c);
	            }
	            // If character already exists in 'seen', we skip it (removes duplicate)
	        }

	        // Convert StringBuilder to string and print the result
	        System.out.println(result.toString()); // Output: "abcde"
	    }
	}
