package demo1;

public class RemoveDuplicate {
	public static String removeDuplicate(String str) {
		StringBuilder result=new StringBuilder();
		boolean[] seen=new boolean[26];
		for(char ch:str.toCharArray()) {
			if(!seen[ch-'a']) {
				seen[ch-'a']=true;
				result.append(ch);
			}
		}
		return result.toString();
	}

	public static void main(String[] args) {
		String str="helper";
		String str1=removeDuplicate(str);
		System.out.println("String without repetition is "+str1);
	}

}
