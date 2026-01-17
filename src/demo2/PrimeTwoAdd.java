package demo2;

import java.util.Scanner;

public class PrimeTwoAdd {
	public static int sumMtoNPrime(int m,int n) {
		int sum=0;
		for(int i=m;i<=m+n;i++) {
			sum +=getNthPrime(i);
		}
		return sum;
	}
	public static int getNthPrime(int num){
		int count=0;
		int n=2;
		while(true) {
			if(isPrime(n)) {
				count++;
				if(count==num) {
					return n;
				}
				
			}
			n++;
		}
	}
	private static boolean isPrime(int num) {
		if(num<2)
			return false;
		for(int i=2;i*i<=num;i++) {
			if(num%i==0) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sc.nextInt();
		System.out.println("Enter number upto where finnd prime");
		int num1=sc.nextInt();
		int result=sumMtoNPrime(num,num1);
		System.out.println("Addition od three prime number is"+result);
	}

}
