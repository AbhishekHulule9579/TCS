package infosys;

import java.util.Scanner;

public class I6_Nth_Fibonacci {
	public static void printFibonacci(int n) {
		int a=0,b=1;
		for(int i=0;i<n;i++) {
			System.out.println(a+" ");
			int c=a+b;
			a=b;
			b=c;
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		printFibonacci(n);
		System.out.println();
		sc.close();
	}

}
