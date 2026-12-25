// Day 014 · Keyboard Input: Scanner and BufferedReader
// Fast input with BufferedReader and StringTokenizer
// Run: java Example3.java        (or: javac Example3.java && java Example3)
// Input: 5
// Input: 230 231 229 232 228
// Input: EM-07 Hostel 2
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Example3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());
        long sum = 0;
        for (int i = 0; i < n; i++) sum += Long.parseLong(st.nextToken());
        String meterLine = br.readLine();
        String[] parts = meterLine.split(" ");
        System.out.println("average voltage = " + (double) sum / n + " V");
        System.out.println("meter " + parts[0] + " in " + parts[1] + " " + parts[2]);
        System.out.println("next readLine() at end of input: " + br.readLine());
    }
}
