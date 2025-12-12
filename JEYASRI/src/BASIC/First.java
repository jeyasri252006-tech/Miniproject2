package BASIC;

import java.util. Scanner;

public class First{
	

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Scanner sc =new Scanner (System.in);
		System.out.println("Enter your scanner:");
		char surname = sc.next().charAt(0);
		sc.nextLine();
		System.out.println("Enter your name");
		String name = sc.nextLine();
		
		System.out.println("Enter your age");
		int age =Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter a float");
		float f=Float.parseFloat(sc.nextLine());
		
		System.out.println("enter a double");
		double d=Double.parseDouble(sc.nextLine());
		
		
		
		
		
		
		

	}

}
