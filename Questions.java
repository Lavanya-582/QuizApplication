package com.quizApplication;
import java.util.Scanner;
import java.util.Random;

public class Questions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();  
        String ques[] = {
            "1. Which of these is NOT a primitive data type in Java?",
            "2. What is the default value of an int variable?",
            "3. Which keyword is used to create an object in Java?",
            "4. What is the size of a 'float' variable in Java?",
            "5. Which package contains the Random class?",
            "6. Which method is the entry point for any Java program?",
            "7. Which of these is used to find the length of a String?",
            "8. What is the index of the first element in a Java array?",
            "9. Which keyword is used to inherit a class in Java?",
            "10. Which component is responsible for running Java bytecode?"
        };

        String options[][] = {
            {"A. int", "B. boolean", "C. String", "D. char"},
            {"A. 1", "B. 0", "C. null", "D. -1"},
            {"A. class", "B. new", "C. object", "D. build"},
            {"A. 2 bytes", "B. 4 bytes", "C. 8 bytes", "D. 16 bytes"},
            {"A. java.util", "B. java.io", "C. java.lang", "D. java.net"},
            {"A. start()", "B. init()", "C. main()", "D. run()"},
            {"A. size()", "B. length", "C. count()", "D. length()"},
            {"A. 1", "B. -1", "C. 0", "D. Any number"},
            {"A. extends", "B. implements", "C. includes", "D. import"},
            {"A. JDK", "B. JRE", "C. JVM", "D. JIT"}
        };
        char[] answers = {'C', 'B', 'B', 'B', 'A', 'C', 'D', 'C', 'A', 'C'};
        long[] rew = {1000, 2000, 3000, 4000, 5000, 6000, 7000, 8000, 9000, 10000};
        
        long currentWinnings = 0;
        long safePoint = 0; 
        boolean used5050 = false;
        boolean usedAudience = false;
        boolean usedPhone = false;

        for (int i = 0; i < ques.length; i++) {
            System.out.println("Question " + (i + 1) + " for money " + rew[i]);
            System.out.println(ques[i]);
            for (int j = 0; j < 4; j++) {
                System.out.println(options[i][j]);
            }

            char choice;
            while (true) {
                System.out.println("\nAvailable Lifelines: " + (used5050 ? "" : "[1] 50-50 ") + (usedAudience ? "" : "[2] Audience Poll ") + (usedPhone ? "" : "[3] Phone a Friend"));
                System.out.println("Select: A / B / C / D | L (Lifeline) | Q (Quit)");

                String input = sc.next().toUpperCase();
                choice = input.charAt(0);

                if (choice == 'Q') {
                    System.out.println("You chose to quit. Total Winnings: " + currentWinnings);
                    return;
                }
                if (choice == 'L') {
                    System.out.println("Choose Lifeline Number: ");
                    int lChoice = sc.nextInt();

                    if (lChoice == 1 && !used5050) {
                        System.out.println("50-50: Two wrong options removed.");
                        int correctIdx = answers[i] - 'A';
                        int wrongIdx = (correctIdx + 1) % 4;
                        System.out.println("Remaining options: " + options[i][correctIdx] + " and " + options[i][wrongIdx]);
                        used5050 = true;
                    } else if (lChoice == 2 && !usedAudience) {
                        System.out.println("Audience Poll Results:");
                        System.out.println(answers[i] + ": 70%, others scattered.");
                        usedAudience = true;
                    } else if (lChoice == 3 && !usedPhone) {
                        System.out.println("Your friend says: I'm 80% sure the answer is " + answers[i]);
                        usedPhone = true;
                    } else {
                        System.out.println("Lifeline already used or invalid choice!");
                    }
                    continue;  
                }

                if ((choice >= 'A' && choice <= 'D') && (input.length() == 1)) {
                    break;
                } else {
                    System.out.println("Invalid entry! Please select from given options.");
                }
            }

            if (choice == answers[i]) {
                currentWinnings = rew[i];
                System.out.println("Congratulations!! You have won " + currentWinnings);
                if (i == 4) safePoint = 5000;
                if (i == 7) safePoint = 8000;
            } else {
                System.out.println("Wrong answer. The correct answer is: " + answers[i]);
                System.out.println("You take home: " + safePoint);
                return;
            }
        }
        System.out.println("Congratulations! You have finished the game.");
        sc.close();
    }
}
