package infosys;

import java.util.Scanner;

public class I8_Remove_Duplicate {
	public static int removeDuplicate(int num[]) {
		if(num.length==0)
			return 0;
		int j=0;
		for(int i=1;i<num.length;i++) {
			if(num[i]!=num[j]) {
				j++;
				num[j]=num[i];
			}
		}
		return j+1;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num[]=new int[8];
		for(int i=0;i<8;i++) {
			num[i]=sc.nextInt();
		}
		int n=removeDuplicate(num);
		for(int i=0;i<n;i++) {
			System.out.println(num[i]+" ");
		}
		System.out.println();
		sc.close();
	}

}
