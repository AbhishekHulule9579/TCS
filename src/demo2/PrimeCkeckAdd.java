package demo2;

import java.util.Scanner;

public class PrimeCkeckAdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int x=sc.nextInt();
		int y=sc.nextInt();
		int a=findNthPrime(x);
		int b=findNthPrime(y);
		int c=(a+b)-1;
		System.out.println(c);
		sc.close();
	}
	private static int findNthPrime(int n) {
		int count=0;
		int num=1;
		while(count<n) {
			num++;
			if(isPrime(num)) {
				count++;
			}
			
		}
		return num;
	}
	private static boolean isPrime(int num) {
		if(num<=1)return false;
		for(int i=2;i<=Math.sqrt(num);i++) {
			if(num % i==0)
				return false;
		}
		return true;
	}
}
/*You are given two numbers X and Y.

Your task is to:

Find the Xth prime number → call it A

• Find the Yth prime number → call it B

calculate:

C = (A+ B) -1

Input: 2,3

Output: 7

Input: 5,3

output: 15.*/
