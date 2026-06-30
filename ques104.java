import java.util.Scanner;

public class q104
{
    static Scanner sc = new Scanner(System.in);
    static int score = 0;

    public static void main(String[] args)
    {
        System.out.println("===== Java Quiz =====");
        System.out.println("Type A, B, C or D for each question\n");

        // Question 1
        askQuestion(
            "1. Which of these is not a Java keyword?",
            "A: class", "B: int", "C: get", "D: if",
            'C'
        );

        // Question 2
        askQuestion(
            "2. What is the size of int in Java?",
            "A: 16 bit", "B: 32 bit", "C: 64 bit", "D: 8 bit",
            'B'
        );

        // Question 3
        askQuestion(
            "3. Which method is the entry point of a Java program?",
            "A: start()", "B: main()", "C: run()", "D: init()",
            'B'
        );
        
        // Question 4
        askQuestion(
            "4. Which of these is used for inheritance in Java?",
            "A: extends", "B: implements", "C: inherits", "D: using",
            'A'
        );

        // Question 5
        askQuestion(
            "5. What does JVM stand for?",
            "A: Java Variable Machine", "B: Java Virtual Machine", 
            "C: Java Verified Machine", "D: Java Very-slow Machine",
            'B'
        );

        showResult();
    }

    static void askQuestion(String question, String optA, String optB, 
                           String optC, String optD, char correct) {
        System.out.println(question);
        System.out.println(optA);
        System.out.println(optB);
        System.out.println(optC);
        System.out.println(optD);
        System.out.print("Your answer: ");
        
        char ans = sc.next().toUpperCase().charAt(0);
        
        if (ans == correct) {
            System.out.println("Correct!\n");
            score++;
        } else {
            System.out.println("Wrong! Correct answer: " + correct + "\n");
        }
    }

    static void showResult() {
        System.out.println("===== Quiz Over =====");
        System.out.println("Your score: " + score + "/5");
        
        if (score == 5) System.out.println("Perfect! You're a Java pro");
        else if (score >= 3) System.out.println("Good job!");
        else System.out.println("Keep practicing!");
    }
}