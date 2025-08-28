package javacode;
import java.util.*;
public class BubbleSortArray {
	
	    public static void main(String[] args) {
	        int[] arr = {5, 2, 9, 10, 3, 4,1};

	        // Outer loop -> controls number of passes
	        for (int i = 0; i < arr.length - 1; i++) {

				/*
				 * // Inner loop -> compares adjacent elements // arr.length-1-i because after
				 * each pass, // the largest element is placed at the end for (int j = 0; j <
				 * arr.length - 1 - i; j++) {
				 * 
				 * // If left element is bigger than right, swap them if (arr[j] > arr[j + 1]) {
				 * int temp = arr[j]; arr[j] = arr[j + 1]; arr[j + 1] = temp; } } }
				 * 
				 * // Print sorted array System.out.println(Arrays.toString(arr)); } } }
				 */
  // 2. Selection Sort code   

            // Assume the current position (i) is the smallest
            int minIndex = i;

            // Inner loop -> find the actual smallest element
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;  // update minIndex if smaller element found
                }
            }

            // Swap the found minimum element with the element at index i
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

        // Print sorted array
        System.out.println(Arrays.toString(arr));
	    }
}