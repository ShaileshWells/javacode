package javacode;

// Import should always be at the top, outside the class
import java.util.*;

public class OccurnaceofString {

    // Count Occurrences of Each Character in a String
    public static void main(String[] args) {
        // Input string
        String str = "automation";

        // HashMap to store character as key and count as value
        Map<Character, Integer> map = new HashMap<>();

        // Convert string to character array and iterate
        for (char c : str.toCharArray()) {
            // getOrDefault(c, 0) → if 'c' not present, returns 0
            // then add +1 to increase count
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        System.out.println(map);  // {a=2, t=2, u=1, i=1, m=1, n=1, o=2}
        }
        }


