package demo;

import java.util.LinkedHashMap;
import java.util.Map;

public class characterAnalysis {

    public static void main(String[] args) {
        analyzeString("Swadesh");
        analyzeString("aabbcc");
    }

    public static void analyzeString(String s) {
        s = s.toLowerCase();

        Map<Character, Integer> freq = new LinkedHashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        
        String firstNonRepeat = "None";
        for (char c : s.toCharArray()) {
            if (freq.get(c) == 1) {
                firstNonRepeat = String.valueOf(c);
                break;
            }
        }

       
        char mostFrequent = s.charAt(0);
        int maxFreq = 1;
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }

        if (maxFreq == 1) {
            mostFrequent = s.charAt(0);
        }

        System.out.println(firstNonRepeat + " " + Character.toUpperCase(mostFrequent));
    }

}
