package demo;

import java.util.Scanner;

public class PrimeSum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of N");
		int n=sc.nextInt();
		System.out.println("Enter value of M");
		int m=sc.nextInt();
		int sum=0;
		sc.close();
		for(int i=n;i<=m;i++) {
			if(isPrime(i)) {
				sum +=i;
			}
		}
		System.out.println("Sum of the prime number from "+n+"to "+m+"is sum "+sum);
	}
	public static boolean isPrime(int num) {
		if(num<=1) {
			return false;
		}
		for(int i=2;i<=Math.sqrt(num);i++) {
			if(num %i==0) {
				return false;
			}
		}
		return true;
	}
}
