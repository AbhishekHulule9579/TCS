package demo;

import java.util.Scanner;

public class ExerciseTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String exercise[] = new String[7];

        System.out.println("Enter exercise durations:");

        for (int i = 0; i < 7; i++) {
            exercise[i] = sc.nextLine();
        }

        int totalTime = 0;
        for (String day : exercise) {
            String[] parts = day.split(":");  
            String num = parts[1].trim();  
            totalTime += Integer.parseInt(num);
        }

        System.out.println("Average: " + (totalTime / 7.0));
        System.out.println("Sum: " + totalTime);
        
        sc.close();
    }
}
