// Day 116 · Interview II: Core Java Theory Questions
// How HashMap works: buckets, hashing and resizing
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Example1 {
    static class MiniHashMap<K, V> {                         // a simplified teaching version
        private record Entry<K, V>(K key, V value) { }
        private List<LinkedList<Entry<K, V>>> buckets = newBuckets(4);
        private int size;

        private static <K, V> List<LinkedList<Entry<K, V>>> newBuckets(int n) {
            List<LinkedList<Entry<K, V>>> b = new ArrayList<>();
            for (int i = 0; i < n; i++) b.add(new LinkedList<>());
            return b;
        }

        private int index(Object key, int n) {
            int h = key.hashCode();
            h ^= (h >>> 16);                                   // spread the high bits like java.util.HashMap
            return h & (n - 1);                                // n is a power of two
        }

        void put(K key, V value) {
            LinkedList<Entry<K, V>> bucket = buckets.get(index(key, buckets.size()));
            bucket.removeIf(e -> e.key().equals(key));         // equals decides "same key"
            bucket.add(new Entry<>(key, value));
            if (++size > buckets.size() * 0.75) resize();     // load factor 0.75
        }

        V get(K key) {
            for (Entry<K, V> e : buckets.get(index(key, buckets.size()))) if (e.key().equals(key)) return e.value();
            return null;
        }

        private void resize() {
            List<LinkedList<Entry<K, V>>> old = buckets;
            buckets = newBuckets(old.size() * 2);
            size = 0;
            System.out.println("  resize to " + buckets.size() + " buckets");
            for (LinkedList<Entry<K, V>> b : old) for (Entry<K, V> e : b) put(e.key(), e.value());
        }

        String layout() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < buckets.size(); i++) if (!buckets.get(i).isEmpty()) sb.append(i).append(":").append(buckets.get(i).stream().map(Entry::key).toList()).append(" ");
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        MiniHashMap<String, Integer> m = new MiniHashMap<>();
        String[] keys = {"EE", "CS", "ME", "CE", "ECE", "IT", "CHE"};
        for (int i = 0; i < keys.length; i++) m.put(keys[i], 60 + i * 10);
        m.put("EE", 75);                                       // same key: value replaced
        System.out.println("get EE = " + m.get("EE") + ", get IT = " + m.get("IT") + ", get XX = " + m.get("XX"));
        System.out.println("bucket layout: " + m.layout());
        System.out.println("\"Aa\".hashCode() == \"BB\".hashCode(): " + ("Aa".hashCode() == "BB".hashCode()) + " -> a collision, solved by equals()");
    }
}
