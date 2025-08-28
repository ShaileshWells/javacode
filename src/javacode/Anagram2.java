package javacode;
import java.util.*;
public class Anagram2 {
	
	/*
	 * What is an anagram? Two strings are anagrams if they have exactly the same
	 * characters with the same frequency, but possibly in a different order.
	 * 
	 * Example: "listen" → rearranged → "silent".
	 * 
	 * Not anagram: "hello" and "world".
	 */
	
	    public static void main(String[] args) {
	        String s1 = "listen", s2 = "silent";

	        // Convert both strings to character arrays
	        char[] arr1 = s1.toCharArray();
	        char[] arr2 = s2.toCharArray();

	        // Sort the characters in both arrays
	        Arrays.sort(arr1);
	        Arrays.sort(arr2);

	        // Compare the sorted arrays
	        System.out.println(Arrays.equals(arr1, arr2)); // true
	    }
	}
