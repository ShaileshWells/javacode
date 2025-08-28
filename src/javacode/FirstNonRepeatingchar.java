package javacode;
import java.util.*;
public class FirstNonRepeatingchar {

	    public static void main(String[] args) {
	        String input = "aabbcdeff";

	        // Step 1: Use LinkedHashMap to store character -> frequency
	        Map<Character, Integer> map = new LinkedHashMap<>();

	        // Step 2: Count frequency of each character
	        for (char c : input.toCharArray()) {
	            map.put(c, map.getOrDefault(c, 0) + 1);
	        }

	        // Step 3: Traverse map in insertion order and find first char with frequency = 1
	        for (char c : map.keySet()) {
	            if (map.get(c) == 1) {
	                System.out.println("First non-repeating: " + c);
	                break; // stop once we find the first
	            }
	        }
	    }
	}
