package org.example;
import java.util.Random;
import java.util.Scanner;

public class StonePaperScissors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Your turn: ");
        String input = sc.nextLine();
        Random rand = new Random();
        int r = rand.nextInt(1, 4);
        if (r == 1) {
            System.out.println("Stone");
            if (input.equals("stone") || input.equals("Stone") || input.equals("Rock") || input.equals("rock")) {
                System.out.println("Draw!");
            } else if (input.equals("scissors") || input.equals("Scissors") || input.equals("Scissor") || input.equals("scissor")) {
                System.out.println("You lose!");
            } else if (input.equals("paper") || input.equals("Paper")) {
                System.out.println("Congratulations! You win!");
            } else {
                System.out.println("Disqualified!");
            }
        } else if (r == 2) {
            System.out.println("Scissors");
            if (input.equals("stone") || input.equals("Stone") || input.equals("Rock") || input.equals("rock")) {
                System.out.println("Congratulations! You win!");
            } else if (input.equals("scissors") || input.equals("Scissors") || input.equals("Scissor") || input.equals("scissor")) {
                System.out.println("Draw!");
            } else if (input.equals("paper") || input.equals("Paper")) {
                System.out.println("You lose!");
            } else {
                System.out.println("Disqualified!");
            }
        }  else if (r == 3) {
            System.out.println("Paper");
            if (input.equals("stone") || input.equals("Stone") || input.equals("Rock") || input.equals("rock")) {
                System.out.println("You lose!");
            } else if (input.equals("scissors") || input.equals("Scissors") || input.equals("Scissor") || input.equals("scissor")) {
                System.out.println("Congratulations! You win!");
            } else if (input.equals("paper") || input.equals("Paper")) {
                System.out.println("Draw!");
            } else {
                System.out.println("Disqualified!");
            }
        }
    }
}
