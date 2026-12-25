# Day 016 · The Math Class and Number Utilities

_Basics_

## java.lang.Math (no import needed)
| Method | Meaning |
|--------|---------|
| `Math.abs`, `max`, `min` | absolute value, larger, smaller |
| `Math.pow(a, b)`, `sqrt`, `cbrt` | power and roots |
| `Math.exp`, `log` (ln), `log10` | exponentials and logarithms |
| `Math.sin`, `cos`, `tan`, `asin`, `acos`, `atan`, `atan2` | trigonometry in **radians** |
| `Math.toRadians`, `toDegrees` | angle conversion |
| `Math.round`, `floor`, `ceil`, `rint` | rounding |
| `Math.hypot(x, y)` | √(x² + y²) |
| `Math.random()` | 0.0 ≤ r < 1.0 |
| `Math.floorDiv`, `floorMod` | division rounding toward −∞ |
| `Math.addExact`, `multiplyExact`, `toIntExact` | overflow-checked arithmetic |
| `Math.clamp(v, min, max)` | Java 21 |
| `Math.PI`, `Math.E` | constants |

## Wrapper helpers
`Integer.parseInt`, `Integer.valueOf`, `Integer.compare`, `Integer.sum`, `Integer.max`, `Integer.MAX_VALUE`, `Double.compare`, `Double.isNaN`, `Character.isDigit`, `Character.isLetter`, `Character.toUpperCase`.

## Random numbers
`Math.random()` or better `java.util.Random` (`nextInt(bound)`, seeds for repeatable sequences) and `ThreadLocalRandom` in multithreaded code. `SecureRandom` for passwords and keys.

## Examples

### Example 1: Common Math methods  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        System.out.println("abs(-7.5)     = " + Math.abs(-7.5));
        System.out.println("max(3, 9)     = " + Math.max(3, 9));
        System.out.println("pow(2, 10)    = " + Math.pow(2, 10));
        System.out.println("sqrt(2)       = " + Math.sqrt(2));
        System.out.println("cbrt(27)      = " + Math.cbrt(27));
        System.out.println("log(E)        = " + Math.log(Math.E));
        System.out.println("log10(1000)   = " + Math.log10(1000));
        System.out.println("sin(30 deg)   = " + Math.sin(Math.toRadians(30)));
        System.out.println("atan2(1,1)    = " + Math.toDegrees(Math.atan2(1, 1)) + " deg");
        System.out.println("round(2.5)    = " + Math.round(2.5) + ", round(-2.5) = " + Math.round(-2.5));
        System.out.println("floor(-2.5)   = " + Math.floor(-2.5) + ", ceil(-2.5) = " + Math.ceil(-2.5));
        System.out.println("hypot(3, 4)   = " + Math.hypot(3, 4));
        System.out.println("floorDiv(-7,2)= " + Math.floorDiv(-7, 2) + " vs -7/2 = " + (-7 / 2));
        System.out.println("clamp(130, 0, 100) = " + Math.clamp(130, 0, 100));
    }
}
```

### Example 2: Electrical calculations with Math  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        double R = 30, L = 0.1, f = 50, V = 230;
        double XL = 2 * Math.PI * f * L;
        double Z = Math.hypot(R, XL);
        double I = V / Z;
        double phi = Math.atan2(XL, R);
        System.out.printf("XL = %.2f ohm, Z = %.2f ohm, I = %.3f A%n", XL, Z, I);
        System.out.printf("phase angle = %.2f deg, power factor = %.3f%n", Math.toDegrees(phi), Math.cos(phi));
        System.out.printf("P = %.1f W, Q = %.1f VAR, S = %.1f VA%n", V * I * Math.cos(phi), V * I * Math.sin(phi), V * I);
        double vPeak = V * Math.sqrt(2);
        System.out.printf("230 V rms = %.2f V peak; capacitor charge to 63.2%% takes one tau%n", vPeak);
    }
}
```

### Example 3: Random numbers: Math.random, Random with a seed, dice statistics  ([`Example3.java`](Example3.java))

```java
import java.util.Random;

public class Example3 {
    public static void main(String[] args) {
        int dice = (int) (Math.random() * 6) + 1;               // 1..6
        System.out.println("Math.random dice roll is between 1 and 6: " + (dice >= 1 && dice <= 6));

        Random r = new Random(42);                               // seed: same sequence every run
        int[] count = new int[7];
        for (int i = 0; i < 60_000; i++) count[r.nextInt(6) + 1]++;
        for (int face = 1; face <= 6; face++)
            System.out.printf("face %d: %5d %s%n", face, count[face], "#".repeat(count[face] / 500));

        System.out.printf("random double in [10, 20): %.3f%n", 10 + new Random(7).nextDouble() * 10);
        System.out.println("Gaussian noise sample: " + String.format("%.4f", new Random(1).nextGaussian()));
    }
}
```

## Practice

1. Read an angle in degrees and print sin, cos and tan.
2. Compute compound interest with `Math.pow` and round to 2 decimals.
3. Simulate 1000 coin tosses with `Random` and print the percentage of heads.
4. Find the distance between two points and the angle of the line joining them.

---

[⬅ Day 015](../Day-015-Formatted-Output-printf-String-format-and-Formatting-Numbers/README.md) · [🏠 Home](../README.md) · [Day 017 ➡](../Day-017-Practice-Day-Programs-with-Input-Output-and-Operators/README.md)
