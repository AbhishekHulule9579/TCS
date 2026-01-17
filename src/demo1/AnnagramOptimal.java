package demo1;

public class AnnagramOptimal {
	public static boolean areAnagram(String str1,String str2) {
		if(str1.length()!=str2.length())return false;
		int[] count=new int[26];
		for(int i=0;i<str1.length();i++) {
			count[str1.charAt(i)-'a']++;
			count[str2.charAt(i)-'a']--;
		}
		for(int value:count) {
			if(value!=0)return false;
		}
		return true;
	}

	public static void main(String[] args) {
		String str1="silent";
		String str2="lentsi";
		if(areAnagram(str1,str2)) {
			System.out.println(str1+" and "+str2+" are anagram");
		}
		else {
			System.out.println(str1+" and "+str2+" are not anagram");
		}
	}

}
