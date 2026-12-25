// Day 104 · JVM Internals: Class Loading, Memory Areas and Garbage Collection
// Watching the heap and garbage collectors with the management API
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.util.ArrayList;
import java.util.List;

public class Example3 {
    public static void main(String[] args) {
        MemoryMXBean mem = ManagementFactory.getMemoryMXBean();
        MemoryUsage before = mem.getHeapMemoryUsage();
        List<double[]> garbage = new ArrayList<>();
        for (int round = 0; round < 200; round++) {
            garbage.add(new double[50_000]);                 // ~400 KB each
            if (garbage.size() > 20) garbage.remove(0);       // older ones become garbage
        }
        MemoryUsage after = mem.getHeapMemoryUsage();
        System.out.println("heap used grew while allocating: " + (after.getUsed() != before.getUsed()) + ", max heap set: " + (after.getMax() > 0));
        long collections = 0;
        for (GarbageCollectorMXBean gc : ManagementFactory.getGarbageCollectorMXBeans()) {
            System.out.println("collector: " + gc.getName());
            collections += gc.getCollectionCount();
        }
        System.out.println("garbage collections happened: " + (collections > 0) + ", live arrays kept " + garbage.size());
        System.out.println("JVM flags you can try: -Xmx256m -XX:+UseG1GC -Xlog:gc");
    }
}
