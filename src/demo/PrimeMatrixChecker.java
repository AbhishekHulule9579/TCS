package demo;

import java.util.Arrays;
import java.util.Scanner;

public class PrimeMatrixChecker {
	public static boolean prime(int num)
	{
		boolean flag=true;
		for(int i=2;i<num;i++)
		{
			if(num%i==0)
			{
				flag=false;	
			}
		}
		return flag;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String :");
		String str=sc.next();
		int size=str.length();
		int num=Integer.parseInt(str);
		int arr[]=new int[size];
		for(int i=0;i<arr.length;i++)
		{
			int temp=num%10;
			arr[i]=temp;
			num=num/10;
		}
		boolean flag=false;
		if(arr[size-1]*arr[size-2]==size-2)
		{
			for(int i=0;i<arr.length-2;i++)
			{
				if(prime(arr[i]))
				{
					flag=true;
					break;
				}
				
			}
			if(flag)
			{
				System.out.println("Valid..!");
			}
			else
			{
				System.out.println("Ivalid Prime..!");
			}
		}
		else
		{
			System.out.println("Invalid Input..!");
		}
		
		
		 

	}

}