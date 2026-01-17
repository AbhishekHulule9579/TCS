package demo2;

import java.util.Scanner;

public class TemeperatureClassifier {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two temeperatures");
		int t1=sc.nextInt();
		int t2=sc.nextInt();
		String c1=t1<10? "it's very cool":(t1<=20 ? "it's cold":"it's warm");
		String c2=t2<10? "it's very cool":(t2<=20 ? "it's cold": "it's warm");
		double avg=(t1+t2)/2.0;
		System.out.println(c1+", "+c2+", "+avg+", "+t2+", "+t1+".");
	}

}
/*Temperature Classifier + Average
Given two temperatures, classify each based on the following:
< 10 → "it's very cool"
10 to 20 → "it's cold"
• > 20 → "it's warm"
Then:
Print the category for each temperature
Print their average (as a double)
Print both temperatures in reverse order
input1: 5 25
Output: it's very cool, it's warm, 15.0, 25, 5.*/