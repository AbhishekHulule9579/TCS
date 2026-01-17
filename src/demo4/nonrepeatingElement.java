package demo4;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class nonrepeatingElement {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr= {10,20,30,40,50,60,10,20,30};
		Map<Integer,Integer>freqmap=new HashMap<Integer, Integer>();
		for(int num:arr) {
			freqmap.put(num, freqmap.getOrDefault(num,0)+1);
		}
		for(int num:arr) {
			if(freqmap.get(num)==1) {
				System.out.print(num+" ");
			}
		}
		
	}

}
