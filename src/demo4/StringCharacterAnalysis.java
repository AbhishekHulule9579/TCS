package demo4;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class StringCharacterAnalysis {
	public static String firstNonRepeating(String str) {
		Map<Character,Integer>freqMap=new LinkedHashMap<Character, Integer>();
		for(char c:str.toCharArray())
			freqMap.put(c,freqMap.getOrDefault(c,0)+1);
		for(char c:str.toCharArray())
			if(freqMap.get(c)==1)
				return String.valueOf(c);
		return "None";
	}
	
	public static String mostNonRepeating(String str) {
		Map<Character,Integer>freqMap=new LinkedHashMap<Character, Integer>();
		for(char c:str.toCharArray())
			freqMap.put(c,freqMap.getOrDefault(c,0)+1);
		int max=0;
		char result=str.charAt(0);
		for(char c:freqMap.keySet()) {
			if(freqMap.get(c)>max) {
				max=freqMap.get(c);
				result=c;
			}
		}
		return String.valueOf(result);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		String str=sc.next();
		System.out.println(firstNonRepeating(str));
		System.out.println(mostNonRepeating(str));
	}

}
