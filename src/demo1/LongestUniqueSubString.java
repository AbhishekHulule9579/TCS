package demo1;

import java.util.HashSet;

public class LongestUniqueSubString {
	public static int longestSubstring(String str) {
		int maxlength=0;
		int left=0;
		HashSet<Character>set=new HashSet<>();
		
		for(int right=0;right<str.length();right++) {
			while(set.contains(str.charAt(right))) {
				set.remove(str.charAt(left));
				left++;
			}
			set.add(str.charAt(right));
			maxlength=Math.max(maxlength, right-left+1);
		}
		return maxlength;
	}

	public static void main(String[] args) {
		String str="abcabcbbc";
		int result=longestSubstring(str);
		System.out.println("Length of longest substring without repetition is: "+result);
	}

}
 
