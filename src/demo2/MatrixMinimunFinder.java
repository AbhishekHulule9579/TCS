package demo2;
import java.util.Scanner;
public class MatrixMinimunFinder {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		int n=sc.nextInt();
		if(m<=0 || n<=0) {
			System.out.println("Invalid Input");
			return;	
		}
		int min=Integer.MAX_VALUE;
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				int val=sc.nextInt();
				if(val<min)
					min=val;
			}
		}
		System.out.println(min);
		sc.close();
	}
}
/*Matrix Minimum Finder
Given a matrix of size `m x n, your task is:
If m <= O or n <= O, print: "invalid input"
Otherwise, find and print the minimum value in the matrix
Input 1: 3 3
1 2 3
3 -3 4
-1 2 3
Output: -3. */