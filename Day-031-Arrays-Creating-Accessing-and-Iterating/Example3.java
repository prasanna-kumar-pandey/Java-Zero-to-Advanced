// Day 031 · Arrays: Creating, Accessing and Iterating
// Statistics on an array of temperatures
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        double[] maxTemp = {31.2, 33.8, 35.1, 34.0, 29.6, 30.4, 32.9};

        double sum = 0, hottest = maxTemp[0];
        int hottestDay = 0;
        for (int i = 0; i < maxTemp.length; i++) {
            sum += maxTemp[i];
            if (maxTemp[i] > hottest) { hottest = maxTemp[i]; hottestDay = i; }
        }
        double avg = sum / maxTemp.length;
        System.out.printf("average %.2f C, hottest %s (%.1f C)%n", avg, days[hottestDay], hottest);
        System.out.print("above average:");
        for (int i = 0; i < maxTemp.length; i++) if (maxTemp[i] > avg) System.out.print(" " + days[i]);
        System.out.println();
        for (int i = 0; i < maxTemp.length; i++)
            System.out.printf("%s %5.1f %s%n", days[i], maxTemp[i], "*".repeat((int) (maxTemp[i] - 25)));
    }
}
