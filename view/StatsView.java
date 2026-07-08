package view;

import java.util.Scanner;

public class StatsView {

    private Scanner sc = new Scanner(System.in);

    public int getRuns() {
        System.out.print("Enter Runs Scored: ");
        return sc.nextInt();
    }

    public int getBalls() {
        System.out.print("Enter Balls Faced: ");
        return sc.nextInt();
    }

    public void displayResult(int runs, int balls, double strikeRate, double runRate) {
        System.out.println("\n--- Cricket Statistics ---");
        System.out.println("Runs        : " + runs);
        System.out.println("Balls       : " + balls);
        System.out.println("Strike Rate : " + strikeRate);
        System.out.println("Run Rate    : " + runRate);
    }
}
