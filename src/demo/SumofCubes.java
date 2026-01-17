package demo;

import java.util.Scanner;

public class SumofCubes {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter N");
		int n=sc.nextInt();
		System.out.println("Enter M");
		int m=sc.nextInt();
		if(n>m) {
			System.out.println("Invalid input");
			return;
		}
		int sum=0;
		for(int i=n;i<=m;i++) {
			sum+=Math.pow(i,3);
		}
		System.out.println("Sum of cubes from "+n+" to "+m+" is "+sum);
		sc.close();
	}

}
