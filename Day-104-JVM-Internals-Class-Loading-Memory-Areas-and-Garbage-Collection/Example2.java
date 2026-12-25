// Day 104 · JVM Internals: Class Loading, Memory Areas and Garbage Collection
// Stack vs heap, reachability and weak references
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

public class Example2 {
    static int depth = 0;
    static void recurse() { depth++; recurse(); }

    public static void main(String[] args) throws InterruptedException {
        int localPrimitive = 5;                     // lives in main's stack frame
        int[] heapArray = new int[1000];            // reference on the stack, array on the heap
        heapArray[0] = localPrimitive;

        try { recurse(); } catch (StackOverflowError e) { System.out.println("stack depth reached about " + (depth / 1000) * 1000 + " frames"); }

        byte[] big = new byte[10_000_000];
        WeakReference<byte[]> weak = new WeakReference<>(big);
        System.out.println("weak ref before GC: " + (weak.get() != null));
        big = null;                                 // no strong reference left -> unreachable
        for (int i = 0; i < 5 && weak.get() != null; i++) { System.gc(); Thread.sleep(20); }
        System.out.println("weak ref after GC : " + (weak.get() != null ? "still there (GC is only a hint)" : "cleared"));

        Map<Object, String> cache = new WeakHashMap<>();
        Object key = new Object();
        cache.put(key, "session data");
        key = null;
        for (int i = 0; i < 5 && !cache.isEmpty(); i++) { System.gc(); Thread.sleep(20); }
        System.out.println("WeakHashMap entry removed after its key became unreachable: " + cache.isEmpty() + ", array[0] = " + heapArray[0]);
    }
}
