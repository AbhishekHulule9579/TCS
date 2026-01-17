package infosys;

import java.util.Scanner;

public class I1_Decimal_To_Binary {
	
	public static void convertToBinary(int n) {
		if(n<=0) {
			System.out.println("0");
			return;
		}
		StringBuilder binary=new StringBuilder();
		while(n>0) {
			binary.append(n%2);
			n/=2;
		}
		System.out.print(binary.reverse().toString());
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number to convert into the binary");
		int n=sc.nextInt();
		convertToBinary(n);
		System.out.println();
		sc.close();
	}

}
