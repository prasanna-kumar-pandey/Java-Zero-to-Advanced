// Day 027 · Parameters: Java is Always Pass-by-Value
// Why swap does not work, and what does
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    static void swap(int a, int b) { int t = a; a = b; b = t; }        // swaps the copies only

    static void swap(int[] arr, int i, int j) { int t = arr[i]; arr[i] = arr[j]; arr[j] = t; }

    static class Box { int value; Box(int v) { value = v; } }
    static void swapContents(Box p, Box q) { int t = p.value; p.value = q.value; q.value = t; }

    public static void main(String[] args) {
        int x = 1, y = 2;
        swap(x, y);
        System.out.println("primitive swap: x=" + x + " y=" + y + " (unchanged)");

        int[] nums = {1, 2};
        swap(nums, 0, 1);
        System.out.println("array swap: " + nums[0] + " " + nums[1]);

        Box b1 = new Box(1), b2 = new Box(2);
        swapContents(b1, b2);
        System.out.println("box contents swap: " + b1.value + " " + b2.value);
    }
}
