// Day 022 · Nested Loops, Labelled break and continue
// Labelled break and continue
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        int[][] readings = {
            {230, 231, 229, 232},
            {228, -1, 230, 231},            // -1 = sensor fault in this row
            {233, 236, 262, 229},           // 262 = over-voltage
            {230, 230, 231, 230},
        };

        scan:
        for (int row = 0; row < readings.length; row++) {
            for (int col = 0; col < readings[row].length; col++) {
                int v = readings[row][col];
                if (v < 0) {
                    System.out.println("row " + row + ": faulty sensor, skipping the rest of this row");
                    continue scan;                  // next row
                }
                if (v > 253) {
                    System.out.println("row " + row + " col " + col + ": over-voltage " + v + " V, stopping the scan");
                    break scan;                     // leave both loops
                }
            }
            System.out.println("row " + row + ": all readings OK");
        }
    }
}
