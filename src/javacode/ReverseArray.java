package javacode;

import java.util.Arrays;
public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};   // original array

        int start = 0, end = arr.length - 1;  
        // 'start' points to the first element (index 0)
        // 'end' points to the last element (index arr.length-1)
        //Logic:
        	//Use two pointers (start, end).
        	//• Swap elements until start < end.
        while(start < end) {  
            // run loop until start crosses end
            // ensures every element is swapped only once

            // Step 1: Swap arr[start] and arr[end]
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            // Step 2: Move start forward and end backward
            start++;  
            end--;    
        }

        System.out.println("Reversed Array: " + Arrays.toString(arr));
    }
}
