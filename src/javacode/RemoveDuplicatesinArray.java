package javacode;
import java.util.*;
public class RemoveDuplicatesinArray {

//Logic:
	// • Use a HashSet (stores unique elements).
	// • Insert elements into set → duplicates automatically removed.
	    public static void main(String[] args) {
	        int[] arr = {1, 2, 2, 3, 4, 4, 5};   // array with duplicates
	        Set<Integer> set = new LinkedHashSet<>();
	        // Set in Java stores only unique values (no duplicates)
	        // LinkedHashSet maintains the **insertion order** 
	        // (so output is in the same order as original array)
	        for(int num : arr) {
	            set.add(num); 
	            // when duplicate is added (e.g., 2 again), Set ignores it
	        }

	        System.out.println("Array without Duplicates: " + set);
	        // Output: [1, 2, 3, 4, 5]
	    }
	}