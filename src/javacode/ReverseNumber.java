package javacode;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter a Number: ");
		
		int num = sc.nextInt();//1234
		
		// 1. Using Algorithum
		
		/*int  rev = 0;
		while (num!=0)
		{
			
			rev = rev*10 + num%10;  // 0*10 + 1234%10 =4
			num = num/10;
		}*/
		
		//2 using StringBuffer class & reverse method
		
		/*StringBuffer  sb = new StringBuffer(String.valueOf(num));
		StringBuffer rev= sb.reverse();				
			System.out.println("Reverse Number is :" +rev);*/
		
		//3 using StringBuilder class  append method
		
		StringBuilder  sbl = new StringBuilder();
		//sbl.append(num);
		StringBuilder rev =sbl.reverse();
		System.out.println("Reverse Number is :" +rev);
					
		}
		
}
		
