package javacode;

public class Largestof3Number {
	    public static void main(String[] args) {
	        int a = 15, b = 25, c = 10;

	        // Compare a with b and c
	        if(a >= b && a >= c)
	            System.out.println(a + " is Largest");

	        // Compare b with a and c
	        else if(b >= a && b >= c)
	            System.out.println(b + " is Largest");

	        // If neither a nor b is largest, then c is largest
	        else
	            System.out.println(c + " is Largest");
	    }
	}
