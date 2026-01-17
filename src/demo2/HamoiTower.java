package demo2;

import java.math.*;
import java.util.Scanner;

public class HamoiTower {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		BigInteger result=BigInteger.valueOf(2).pow(n).subtract(BigInteger.ONE);
		System.out.println(result);
	}

}
