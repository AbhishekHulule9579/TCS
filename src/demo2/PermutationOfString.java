package demo2;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
 
public class PermutationOfString {public static long factorial(int num)
{
	long fact=1;
	for(int i=2;i<=num;i++)
	{
		fact=fact*i;
	}
	return fact;
}

public static long countPermuation(String str)
{
	HashMap<Character,Integer> map=new HashMap<>();
	int n=str.length();
	char arr[]=str.toCharArray();
	for(char mrr:arr)
	{
		if(map.containsKey(mrr))
		{
			map.put(mrr, map.get(mrr)+1);
		}
		else
		{
			map.put(mrr, 1);
		}
	}
	long denominator=1;
	for(int val:map.values())
	{
		denominator=denominator*factorial(val);
	}
	
	return factorial(n)/denominator;
}

public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("Enter the input of String :");
String str=sc.next();
System.out.println("Total Permutation is :"+countPermuation(str));

}

}
