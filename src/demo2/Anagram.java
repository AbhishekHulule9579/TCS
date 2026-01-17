package demo2;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
	public static boolean isAnagram(String str1,String str2) {
		str1=str1.replace("\\s","").toLowerCase();
		str2=str2.replace("\\s","").toLowerCase();
		
		if(str1.length()!=str2.length()) {
			System.out.println("Invalid Input");
		}
		char[] charArray1=str1.toCharArray();
		char[] charArray2=str2.toCharArray();
		
		Arrays.sort(charArray1);
		Arrays.sort(charArray2);
		
		return Arrays.equals(charArray1,charArray2);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first string");
		String str1=sc.next();
		System.out.println("Enter second String");
		String str2=sc.next();
		if(isAnagram(str1,str2)) {
			System.out.println("Entered String is anagram");
		}
		else {
			System.out.println("Entered String is not anagram");
		}
	}

}
