package javacode;

public class LargestElement {
	 /* Logic:
	 *  Initialize max as first element. • Traverse array, update max if larger element found.
	 */
	public static void main(String[] args) {
		        int[] arr = {5, 9, 3, 15, 7};   // Input array
		        int max = arr[0];               // Step 1: Assume first element is max

		        // Step 2: Traverse array from index 1 (since arr[0] is already taken)
		        for(int i = 1; i < arr.length; i++) {
		            
		            // Step 3: If current element is greater than max, update max
		            if(arr[i] > max) {
		                max = arr[i];
		            }
		        }
		        System.out.println("Largest Element = " + max);
		    }
		
	}
