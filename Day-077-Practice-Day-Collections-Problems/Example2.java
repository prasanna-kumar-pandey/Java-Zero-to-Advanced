// Day 077 · Practice Day: Collections Problems
// An LRU cache with LinkedHashMap
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.LinkedHashMap;
import java.util.Map;

class LruCache<K, V> extends LinkedHashMap<K, V> {
    private static final long serialVersionUID = 1L;
    private final int capacity;

    LruCache(int capacity) {
        super(16, 0.75f, true);                 // accessOrder = true: get() moves an entry to the end
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) { return size() > capacity; }
}

public class Example2 {
    public static void main(String[] args) {
        LruCache<String, String> cache = new LruCache<>(3);
        cache.put("/home", "<home page>");
        cache.put("/courses", "<courses>");
        cache.put("/java", "<java notes>");
        cache.get("/home");                     // /home becomes most recently used
        cache.put("/python", "<python notes>"); // evicts the least recently used: /courses
        System.out.println("cache order (LRU -> MRU): " + cache.keySet());
        System.out.println("has /courses? " + cache.containsKey("/courses"));
    }
}
