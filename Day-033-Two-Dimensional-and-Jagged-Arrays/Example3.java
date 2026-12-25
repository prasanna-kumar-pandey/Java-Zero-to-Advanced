// Day 033 · Two-Dimensional and Jagged Arrays
// A 3D array: hourly energy of buildings over days
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        int days = 2, buildings = 3, hours = 4;
        double[][][] kwh = new double[days][buildings][hours];
        java.util.Random r = new java.util.Random(5);
        for (int d = 0; d < days; d++)
            for (int b = 0; b < buildings; b++)
                for (int h = 0; h < hours; h++)
                    kwh[d][b][h] = 20 + b * 15 + r.nextInt(10);

        String[] names = {"Hostel", "Academic", "Workshop"};
        for (int b = 0; b < buildings; b++) {
            double total = 0;
            for (double[][] day : kwh)
                for (double v : day[b]) total += v;
            System.out.printf("%-9s %.0f kWh over %d days%n", names[b], total, days);
        }
        System.out.println("day 2, Workshop, hour 3: " + kwh[1][2][2] + " kWh");
    }
}
