package javacode;
import java.util.*;
public class FindDuplicateinArray {
	    public static void main(String[] args) {
	        // Input array with some duplicates
	        int[] arr = {1, 2, 3, 2, 4, 5, 1};

	        // 'seen' will store all unique elements we encounter
	        Set<Integer> seen = new HashSet<>();

	        // 'duplicates' will store elements that appear more than once
	        Set<Integer> duplicates = new HashSet<>();

	        // Loop through each number in the array
	        for (int num : arr) {
	            
	            // Try to add 'num' into 'seen'
	            // HashSet.add() returns:
	            //   - true if element is NOT present (successfully added)
	            //   - false if element already exists
	            if (!seen.add(num)) {
	                // If add() returned false → num already exists → it's a duplicate
	                duplicates.add(num);
	            }
	        }

	        // Print all duplicates found
	        System.out.println("Duplicates: " + duplicates);
	    }
}

