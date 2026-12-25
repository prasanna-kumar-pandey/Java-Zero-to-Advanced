# Day 025 · Practice Day: Games and Menu Programs with Loops

_Control Flow_

## Combining decisions and loops
Small complete programs: a guessing game, a dice game and a converter menu. They use loops, switch, Random with a seed (so the output is repeatable for testing; use `new Random()` for real play), input validation and string formatting.

## Examples

### Example 1: Number guessing game with a score  ([`Example1.java`](Example1.java))

```java
// Input: 50
// Input: 75
// Input: 88
// Input: 81
// Input: 78
// Input: 77
import java.util.Random;
import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int secret = new Random(2025).nextInt(100) + 1;   // new Random() for a different number each time
        int tries = 0, low = 1, high = 100;
        System.out.println("Guess my number between 1 and 100!");
        while (in.hasNextInt()) {
            int g = in.nextInt();
            tries++;
            if (g == secret) {
                System.out.printf("%d: correct in %d tries! Score %d%n", g, tries, Math.max(0, 110 - tries * 10));
                return;
            }
            if (g < secret) low = Math.max(low, g + 1); else high = Math.min(high, g - 1);
            System.out.printf("%d: too %s (try %d-%d)%n", g, g < secret ? "low" : "high", low, high);
        }
        System.out.println("out of guesses, it was " + secret);
    }
}
```

### Example 2: Dice game "Pig" against the computer  ([`Example2.java`](Example2.java))

```java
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
```

### Example 3: Unit converter menu  ([`Example3.java`](Example3.java))

```java
// Input: 1 100
// Input: 2 37.5
// Input: 3 5
// Input: 4 230
// Input: 9
// Input: 0
import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.print("1 km->miles  2 C->F  3 HP->kW  4 Vrms->Vpeak  0 exit: ");
            int c = in.nextInt();
            if (c == 0) break;
            if (c < 1 || c > 4) { System.out.println("\ninvalid"); continue; }
            double v = in.nextDouble();
            String result = switch (c) {
                case 1 -> "%.2f km = %.2f miles".formatted(v, v * 0.621371);
                case 2 -> "%.1f C = %.1f F".formatted(v, v * 9 / 5 + 32);
                case 3 -> "%.1f HP = %.3f kW".formatted(v, v * 0.7457);
                default -> "%.0f V rms = %.2f V peak".formatted(v, v * Math.sqrt(2));
            };
            System.out.println("\n" + result);
        }
        System.out.println("\nbye");
    }
}
```

## Practice

1. Add "play again?" to the guessing game and keep the best score.
2. Make the computer in Pig smarter (hold earlier when it is ahead).
3. Write a rock–paper–scissors game for 5 rounds.
4. Add temperature conversions in Kelvin to the converter.

---

[⬅ Day 024](../Day-024-Number-Programs-Primes-Perfect-Numbers-GCD-LCM-Fibonacci-and-Base-Conversion/README.md) · [🏠 Home](../README.md) · [Day 026 ➡](../Day-026-Methods-Defining-Calling-and-Returning-Values/README.md)
