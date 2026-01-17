package demo2;

import java.util.Scanner;

public class SumOfCubes {
     public static void main(String[] args) {
    	 Scanner sc=new Scanner(System.in);
    	 System.out.println("Enter value of a");
    	 int a=sc.nextInt();
    	 System.out.println("ERnter value of b");
    	 int b=sc.nextInt();
    	 int sum=0;
    	 for(int i=a;i<=b;i++) {
    		 sum +=i*i*i;
    	 }
    	 System.out.println("The cube sum is "+sum);
}
}
