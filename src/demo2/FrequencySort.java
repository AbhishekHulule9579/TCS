package demo2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class FrequencySort {
	public static void sortByFrequency(int[] arr) {
		Map<Integer,Integer>freqMap=new HashMap<>();
		for(int num:arr) {
			freqMap.put(num,freqMap.getOrDefault(num,0)+1);
		}
		List<Integer>list=new ArrayList<Integer>();
		for(int num:arr) {
			list.add(num);
		}
		Collections.sort(list,(a,b)->{
			int freqA=freqMap.get(a);
			int freqB=freqMap.get(b);
			if(freqA!=freqB) {
				return freqB-freqA;
			}
			else
				return a-b;
		});
		System.out.println(list);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Array size");
		int n=sc.nextInt();
		System.out.println("Enter array element");
		int [] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		sortByFrequency(arr);
		
	}

}
