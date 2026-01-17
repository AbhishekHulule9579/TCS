package demo1;

import java.util.Arrays;

public class CoinChange {
	public static int minCoin(int[] arr,int amt) {
		int[] dp=new int[amt+1];
		Arrays.fill(dp, amt+1);
		dp[0]=0;
		for(int i=0;i<=amt;i++) {
			for(int arrs:arr) {
				if(arrs<=i) {
					dp[i]=Math.min(dp[i],dp[i-arrs]+1);
				}
			}
		}
		return dp[amt]>amt?-1:dp[amt];
	}

	public static void main(String[] args) {
		int[] arr1= {1,2,5};
		int amount1=11;
		System.out.println("minimum coin for "+amount1+" is "+minCoin(arr1,amount1));
		
		int[] arr2= {2,6};
		int amount2=7;
		System.out.println("minimum coin for "+amount2+" is "+minCoin(arr2,amount2));
	}

}
