package infosys;

import java.util.Scanner;

public class I11_Prime_Check {
	public static boolean isPrime(int n) {
		if (n<=1)
			return false;
		for(int i=2;i<=Math.sqrt(n);i++) {
			if(n%i==0)
				return false;
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter the number to check the prime number: ");
		int n=sc.nextInt();
		if(isPrime(n)) {
			System.out.println("Yes");
		}
		else {
			System.out.println("No");
		}
	}

}
