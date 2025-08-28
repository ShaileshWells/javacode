package javacode;

public class ReveseString {

	public static void main(String[] args) {
		// 1.Using + string Concatenation operator
		
		String str = "abcd";
		
		/*int len= str.length(); //4
		for(int i= len-1; i>=0; i--) //3 2 1 0 -1
		{
			rev= rev +str.charAt(i); // D, C, B, A
		}	
			System.out.println("Reversed String is: "+rev );
			
			*/
		
		//2. Using Character Array
			
		
			/*char a []= str.toCharArray(); // split in words 
		int len = a.length; //4
		for (int i= len-1; i>=0; i--) // 3 2 1 0
		{
			rev= rev+ a[i]; //D 
			
		}
		System.out.println("Reversed String is: "+rev );*/
		
		// 3. Using string Buffer class
		
		StringBuffer sb = new StringBuffer (str);
		System.out.println(sb.reverse());
		}
	}

