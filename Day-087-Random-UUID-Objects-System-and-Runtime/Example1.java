// Day 087 · Random, UUID, Objects, System and Runtime
// Random, seeds, ThreadLocalRandom and SecureRandom
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Example1 {
    public static void main(String[] args) {
        Random a = new Random(2026), b = new Random(2026);
        System.out.println("same seed, same numbers: " + a.nextInt(100) + "=" + b.nextInt(100) + ", " + a.nextInt(100) + "=" + b.nextInt(100));

        Random r = new Random(7);
        int[] dice = new int[7];
        for (int i = 0; i < 60_000; i++) dice[r.nextInt(6) + 1]++;
        StringBuilder sb = new StringBuilder("dice counts:");
        for (int face = 1; face <= 6; face++) sb.append(' ').append(face).append('=').append(dice[face]);
        System.out.println(sb);

        double sum = 0, sumSq = 0;
        for (int i = 0; i < 100_000; i++) { double g = 230 + 2.5 * r.nextGaussian(); sum += g; sumSq += g * g; }
        double mean = sum / 100_000;
        System.out.printf("gaussian voltage: mean %.2f, sd %.2f%n", mean, Math.sqrt(sumSq / 100_000 - mean * mean));

        int roll = ThreadLocalRandom.current().nextInt(1, 7);
        System.out.println("ThreadLocalRandom roll in 1..6: " + (roll >= 1 && roll <= 6));

        SecureRandom secure = new SecureRandom();
        String otp = String.format("%06d", secure.nextInt(1_000_000));
        System.out.println("6-digit OTP generated, length " + otp.length());
    }
}
