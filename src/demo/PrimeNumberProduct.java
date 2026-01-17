package demo;

import java.util.Scanner;

public class PrimeNumberProduct {
	
	public static int findNthPrime(int n) {
		int count = 0;
		int num = 2;

		while (true) {
			if (isPrime(num)) {
				count++;
				if (count == n)
					return num;
			}
			num++;
		}
	}
	
	public static boolean isPrime(int num) {
		if (num < 2)
			return false;
		for (int i = 2; i * i <= num; i++) {
			if (num % i == 0)
				return false;
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		int y = sc.nextInt();

		int xPrime = findNthPrime(x);
		int yPrime = findNthPrime(y);

		int result = (xPrime * yPrime) - 1;

		System.out.println("Prime Number Product is: " + result);
	}
}

/*
Write a program that accepts two integer inputs, X and Y, which denote 
specific positions in the sequence of prime numbers. The program should 
identify the prime numbers at these positions, compute their product, 
subtract 1 from the result, and display the final output.
TestCases:
35 54
Output
Explaination:
3rd prime number → 5
5th prime number → 11
Output (5*11)-1=54
*/