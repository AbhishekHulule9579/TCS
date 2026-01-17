package demo2;

import java.util.Scanner;

public class PrimeNumAddMul {
	public static int  getMthPrime(int m) {
		int count=0;
		int num=2;
		while(true) {
			if(isPrime(num)) {
				count++;
				if(count==m)
					return num;
			}
			num++;
		}
	}
	private static boolean isPrime(int num) {
		if(num<2)
			return false;
		for(int i=2;i*i<=num;i++) {
			if(num %i==0)
				return false;
		}
		return true;
	}
	public static int getSingleDigit(int num) {
		while(num>=10) {
			int sum=0;
			while(num>0) {
				sum +=num%10;
				num /=10;
			}
			num=sum;
		}
		return num;
	}
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int m=sc.nextInt();
		int prime=getMthPrime(m);
		int digit=getSingleDigit(prime);
		int result=prime*digit;
		System.out.println(result);
	}

}
