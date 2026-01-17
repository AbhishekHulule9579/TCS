package demo4;

import java.util.Scanner;

public class LeftOverElement {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter lower input");
		int l=sc.nextInt();
		System.out.println("Enter upper input");
		int u=sc.nextInt();
		System.out.println("enter Array Size");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter Array element");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<size;i++) {
			int m=arr[i]-1;
			System.out.println("["+l+" "+m+"]");
			l=arr[i]+l;
		}
		System.out.println("["+l+" "+u+"]");
	}

}
