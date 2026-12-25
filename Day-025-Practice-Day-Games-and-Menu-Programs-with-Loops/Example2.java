// Day 025 · Practice Day: Games and Menu Programs with Loops
// Dice game "Pig" against the computer
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Random;

public class Example2 {
    public static void main(String[] args) {
        Random dice = new Random(7);
        int[] score = new int[2];
        String[] name = {"You", "Computer"};
        int player = 0, round = 0;
        while (score[0] < 50 && score[1] < 50) {
            round++;
            int turnTotal = 0;
            StringBuilder rolls = new StringBuilder();
            while (true) {
                int roll = dice.nextInt(6) + 1;
                rolls.append(roll).append(' ');
                if (roll == 1) { turnTotal = 0; break; }           // a 1 loses the turn's points
                turnTotal += roll;
                int holdAt = player == 0 ? 15 : 20;                 // simple strategies
                if (turnTotal >= holdAt || score[player] + turnTotal >= 50) break;
            }
            score[player] += turnTotal;
            System.out.printf("round %2d %-8s rolls %-22s +%2d -> %d%n", round, name[player], rolls, turnTotal, score[player]);
            player = 1 - player;
        }
        System.out.println(name[score[0] >= 50 ? 0 : 1] + " win(s) " + score[0] + " : " + score[1]);
    }
}
