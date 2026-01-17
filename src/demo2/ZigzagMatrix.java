package demo2;
import java.util.*;

/*
 * Zigzag Matrix Printing Given a matrix of size m x n, 
 * print its elements in zigzag row-wise pattern.
 *  Even rows: Left → Right Odd rows: Right → Left  
 * Input: 33 123 456 789 Output: 123 654 789.*/
public class ZigzagMatrix {
	public static void printzigzag(int[][] mat) {
		for(int i=0;i<mat.length;i++) {
			if(i%2==0) {
				for(int j=0;j<mat[i].length;j++) {
					System.out.print(mat[i][j]+" ");
				}
			}
			else {
				for(int j=mat[i].length-1;j>=0;j--) {
					System.out.print(mat[i][j]+" ");
				}
			}
		}
		
		System.out.println();
	}
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of rows");
		int m=sc.nextInt();
		System.out.println("Enter no of columns");
		int n=sc.nextInt();
		System.out.println("enter matrix element");
		int[][]mat=new int[m][n];
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				mat[i][j]=sc.nextInt();
			}
		}
		printzigzag(mat);
		
	}
}
