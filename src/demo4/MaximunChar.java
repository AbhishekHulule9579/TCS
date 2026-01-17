package demo4;

import java.util.Scanner;

public class MaximunChar {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter word");
		String s=sc.next();
		int count[]=new int[256];
		for(char c:s.toCharArray())
			count[c]++;
		char max=s.charAt(0);
		for(char c:s.toCharArray())
			if(count[c]>count[max])
				max=c;
		System.out.println(max);
	}

}
