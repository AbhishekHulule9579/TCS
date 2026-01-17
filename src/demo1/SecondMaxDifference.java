package demo1;

import java.util.Arrays;

public class SecondMaxDifference {
	public static int maxdifference(int[] arr) {
		if(arr.length<2)return -1;
		Arrays.sort(arr);
		int maxdiff=arr[arr.length-1]-arr[0];
		int secondmaxdiff1=arr[arr.length-2]-arr[0];
		int secondmaxdiff2=arr[arr.length-1]-arr[1];
		
		return Math.max(secondmaxdiff2, secondmaxdiff1);
	}

	public static void main(String[] args) {
		int[] arr= {2,3,4,5,6,7,88,99};
		int result=maxdifference(arr);
		System.out.println("Second Max Difference is "+result);
	}

}
