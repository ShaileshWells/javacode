package javacode;
import java.util.*;

public class RepetativeCharCount {
	    public static void main(String[] args) {
	        String s = "Hi are you Shailesh and what are you doing today";

	        // Convert to lowercase and remove spaces for character counting
	        s = s.toLowerCase().replaceAll("\\s+", "");

	        Map<Character, Integer> map = new LinkedHashMap<>();

	        for (char c : s.toCharArray()) {
	            map.put(c, map.getOrDefault(c, 0) + 1);
	        }

	        System.out.println("Repeated characters with count:");
	        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
	            if (entry.getValue() > 1) {
	                System.out.println(entry.getKey() + " : " + entry.getValue());
	            }
	        }
	    }
	}
