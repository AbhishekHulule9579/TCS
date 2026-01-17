package demo2;

import java.util.Scanner;

public class MatrixPrimeCheck {
	public static boolean isPrime(int num) {
		if(num<=1)return false;
		if(num==2)return true;
		if(num%2==0)return false;
		for(int i=3;i*i<=num;i+=2) {
			if(num %i==0)return false;
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter rows no");
		int r=sc.nextInt();
		System.out.println("Enter column no");
		int c=sc.nextInt();
		if(r<=0 || c<=0)
		{
			System.out.println("Wrong input");
			return;
		}
		System.out.println("Enter matrix element");
		int[] mat=new int [r*c];
		for(int i=0;i<mat.length;i++) {
			if (!sc.hasNextInt()) {
                System.out.println("Wrong Input");
                return;
            }
            mat[i] = sc.nextInt();
            if (mat[i] < 0) {
                System.out.println("Wrong Input");
                return;
            }
		}
		int index=0;
		for(int i=0;i<r;i++) {
			boolean hasPrime=false;
			for(int j=0;j<c;j++) {
				if(isPrime(mat[index++])) {
					hasPrime=true;
				}
			}
			if(!hasPrime) {
				System.out.println("Not valid");
				return;
			}
		}
		System.out.println();
		
	}

}
