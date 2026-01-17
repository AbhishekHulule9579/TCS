package infosys;

import java.util.Scanner;

public class I9_Check_Palindrome {
	public static boolean isPalindrome(int n) {
		int original=n,reversed=0;
		while(n>0) {
			reversed=reversed*10+n%10;
			n/=10;
		}
		return original==reversed;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number to check the palindrome: ");
		int n=sc.nextInt();
		if(isPalindrome(n)) {
			System.out.println("Yes");
		}
		else {
			System.out.println("No");
		}
	}
}
