package infosys;

import java.util.Scanner;

public class I4_Swap_number_without_Temp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number a:");
		int a=sc.nextInt();
		System.out.println("Enter number b:");
		int b=sc.nextInt();
		System.out.println("The Original number are a: "+a+ " ,b: "+b);
		System.out.println("The swapping of the number without the temp ");
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("Thwe swapped number are a: "+a+" ,b: "+b);
	}

}
