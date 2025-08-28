package javacode;

public class SwapTwoNumber {

	public static void main(String[] args) {
		
	int a = 10, b= 20;
	
	System.out.println("Before swapping values are.."+a+" "+b);
		
	
	//Logic 1 - With  Third  Variable
	
	/*
 int t = a ;
	a =b;
	b= t;*/
	
	// Logic 2 - use + & - without using Third Variable
	
	
	/*a = a+b; // 30
	b = a-b ; // 30 -20 = 10 
	a= a-b; //  30- 10= 20*/
	
	
	// Logic 3 - use * & / without using Third Variable
	// Here a and b should not be zero
	
	/*a = a*b;  // 10* 20= 200
	b=a/b;   // 200/20= 10
	a= a/b; // 200/10= 20
	*/

	// Logic 4 - bitwise XOR(*)
	
	/* = a ^ b;
	b = a^b;
	a = a*b;*/
	
	//Logic 5 - Single statement
	
	b =  a+b-(a=b);
		
	System.out.println("After swapping values are.."+a+" "+b);


	}

}
