package javacode;
import java.util.HashMap;
public class DuplicateCharString {
    public static void main(String[] args) {
        String str = "programming";
        /*Duplicate Characters:
        	r -> 2
        	g -> 2
        	m -> 2
        	map.getOrDefault(c, 0) is the shortcut to avoid null checks.
        	if (map.get(c) > 1) filters only duplicates.
*/
        // map.keySet() gives all characters in the map
        HashMap<Character, Integer> map = new HashMap<>();

        // Step 1: Traverse through each character
        for(char c : str.toCharArray())  // converts "programming" into an array: ['p','r','o','g','r','a','m','m','i','n','g']
        {
            // Step 2: Count frequency of each character
            map.put(c, map.getOrDefault(c, 0) + 1); // get current count (if not present, return 0).
        }

        // Step 3: Print only duplicates
        System.out.println("Duplicate Characters:");
        for(char c : map.keySet())  // map.keySet() gives all characters in the map.
        {
            if(map.get(c) > 1)
                System.out.println(c + " -> " + map.get(c));
        }
    }
}
