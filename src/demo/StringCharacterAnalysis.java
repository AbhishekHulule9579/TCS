package demo;

import java.util.*;

public class StringCharacterAnalysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        sc.close();
        if (input.isEmpty()) {
            System.out.println("Invalid Input");
            return;
        }

        Map<Character, Integer> frequencyMap = new LinkedHashMap<>();
        for (char ch : input.toCharArray()) {
            frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0) + 1);
        }

        Character firstNonRepeating = null;
        for (char ch : input.toCharArray()) {
            if (frequencyMap.get(ch) == 1) {
                firstNonRepeating = ch;
                break;
            }
        }

        int maxFrequency = Collections.max(frequencyMap.values());
        char mostRepeated = input.charAt(0);
        for (char ch : frequencyMap.keySet()) {
            if (frequencyMap.get(ch) == maxFrequency) {
                mostRepeated = ch;
                break;
            }
        }

        if (firstNonRepeating == null) {
            System.out.println("First Non-Repeating Character: None");
        } else {
            System.out.println("First Non-Repeating Character: " + firstNonRepeating);
        }
        System.out.println("Most Repeated Character: " + mostRepeated + " (appears " + maxFrequency + " times)");
    }
}



/*Write a program that processes a given string to determine:
1. The first non-repeating character (if present).
2. The most repeated character in the string.
3. If multiple characters have the same highest frequency, print the first non-repeating character first, then the most repeated character.
4. If the input string is empty, print "Invalid Input".
5. If all characters in the string are repeating, print "None" followed by the most repeating
character.
TestCases:
Enter a string: swissmississippi
Output
**First Non-Repeating Character: w 
**Most Repeated Character: s (appears 7 times)
Enter a string: aabbcc
Output
First Non-Repeating Character: None Most Repeated Character: a (appears 2 times)*/