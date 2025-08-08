package ex3_2;

import java.util.Scanner;

public class Ex3_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LiveScoreBean liveScore = new LiveScoreBean();

        Subscriber sub1 = new Subscriber("Subscriber A");
        Subscriber sub2 = new Subscriber("Subscriber B");

        liveScore.addPropertyChangeListener(sub1);
        liveScore.addPropertyChangeListener(sub2);

        while (true) {
            System.out.print("Enter Score: ");
            String input = sc.nextLine();

            if (input.isEmpty()) {
                System.out.println("Exiting...");
                break;
            }

            liveScore.setScoreLine(input);
        }

        sc.close();
    }
}

