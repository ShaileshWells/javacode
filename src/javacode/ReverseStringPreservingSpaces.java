package javacode;
public class ReverseStringPreservingSpaces {
//Reverse a String while Preserving Spaces
	
	    public static void main(String[] args) {
	        String input = "a b c"; // input string
	        char[] arr = input.toCharArray(); // convert string to char array
	        int left = 0, right = arr.length - 1; // two pointers

	        // process until both pointers meet
	        while (left < right) {
	            if (arr[left] == ' ') {
	                // if left is a space, move left pointer forward
	                left++;
	            } else if (arr[right] == ' ') {
	                // if right is a space, move right pointer backward
	                right--;
	            } else {
	                // swap characters if both are not spaces
	                char temp = arr[left];
	                arr[left] = arr[right];
	                arr[right] = temp;
	                left++;
	                right--;
	            }
	        }

	        // convert char array back to string and print
	        System.out.println(new String(arr)); // Output: "c b a"
	    }
	}