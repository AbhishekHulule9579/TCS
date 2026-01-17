package demo2;

import java.util.Scanner;

public class SumofInteger {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		int n=sc.nextInt();
		
		int sum=0;
		for(int i=Math.min(m, n);i<=Math.max(m, n);i++) {
			sum +=i;
		}
		System.out.println(sum);
	}

}
/*Given a range [m, n] (both inclusive) where 0 ≤ m, n ≤ 10000,
find the sum of all integers
between m and n.
Example:
Input: 0 3
Output: 6
Explanation: 0+1+2+3 =6*/