package infosys;

import java.util.Scanner;

public class I3_Decimal_To_HexaDecimal {
	public static void convertToHexa(int n) {
		if(n<=0) {
			System.out.println("0");
			return;
		}
		StringBuilder hexa=new StringBuilder();
		while(n!=0) {
			int rem=n%16;
			if(rem<10) {
				hexa.append(n);
			}
			else {
				hexa.append((char)(rem-10+'A'));
			}
			n/=16;
		}
		System.out.println(hexa.reverse().toString());
		
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter decimal number to convert into the Hexadeciaml number: ");
		int n=sc.nextInt();
		convertToHexa(n);
		System.out.println();
		sc.close();
	}

}
