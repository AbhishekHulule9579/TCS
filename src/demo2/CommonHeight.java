package demo2;

import java.util.Scanner;

public class CommonHeight {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st height");
		int num1=sc.nextInt();
		System.out.println("Enter 2nd height");
		int num2=sc.nextInt();
		System.out.println("Enter 3rd heigth");
		int num3=sc.nextInt();
		System.out.println("Enter 4th height");
		int num4=sc.nextInt();
		
		int diff1=num2-num1;
		int diff2=num3-num2;
		int diff3=num4-num3;
		
		if(num1<0 || num2<0 ||num3<0 || num4<0) {
			System.out.println("Invalid input");
		}
		else {
			if(diff1==diff2 || diff1==diff3) {
				System.out.println(diff1);
			}
			if(diff2==diff3) {
				System.out.println(diff2);
			}
			if(diff1!=diff2 && diff1!=diff3 || diff2!=diff1 && diff2!=diff3) {
				System.out.println("None");
			}
		}
	}

}
