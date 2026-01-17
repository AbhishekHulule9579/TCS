package infosys;

import java.util.HashMap;
import java.util.Scanner;

public class I7_First_Non_Repeating {
	public static Character firstNonRepeating(String str) {
		HashMap<Character,Integer>map=new HashMap<Character, Integer>();
		for(char c:str.toCharArray()) {
			map.put(c,map.getOrDefault(c,0)+1);
		}
		for(char c:str.toCharArray()) {
			if(map.get(c)==1) {
				return c;
			}
		}
		return '\0';
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String: ");
		String str=sc.next();
		char result=firstNonRepeating(str);
		if(result !='\0') {
			System.out.println("First non Repaeting Character in the string is: "+result);
		}
		else {
			System.out.println("There is not non repeating element");
		}
	}

}
