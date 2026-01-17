package infosys;

import java.util.Scanner;

public class I2_Decimal_To_Octal {
	public static void convertToOctal(int n) {
		if(n<=0) {
			System.out.println("0");
			return;
		}
		StringBuilder octal=new StringBuilder();
		while(n>0) {
			octal.append(n%8);
			n/=8;
		}
		System.out.println(octal.reverse().toString());
		
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter decimal number to coinvert into the octal number: ");
		int n=sc.nextInt();
		convertToOctal(n);
		System.out.println();
		sc.close();
	}
}
