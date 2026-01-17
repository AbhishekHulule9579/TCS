package demo1;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class CharacterOccurence {
	public static void countCharacter(String input) {
		HashMap<Character,Integer>countCharMap=new HashMap<>();
		for(char ch:input.toCharArray()) {
			countCharMap.put(ch,countCharMap.getOrDefault(ch,0)+1);
		}
		for(char ch:countCharMap.keySet()) {
			System.out.println("'"+ch+"' "+": "+countCharMap.get(ch));
		}
	}
	public static void main(String[] args) {
		String input="Hello, World!";
		countCharacter(input);
		
	}

}
