// Day 075 · Comparable and Comparator
// Natural ordering with Comparable
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

class Version implements Comparable<Version> {
    final int major, minor, patch;
    Version(String s) {
        String[] p = s.split("\\.");
        major = Integer.parseInt(p[0]); minor = Integer.parseInt(p[1]); patch = Integer.parseInt(p[2]);
    }
    @Override public int compareTo(Version o) {
        if (major != o.major) return Integer.compare(major, o.major);
        if (minor != o.minor) return Integer.compare(minor, o.minor);
        return Integer.compare(patch, o.patch);
    }
    @Override public boolean equals(Object o) { return o instanceof Version v && compareTo(v) == 0; }
    @Override public int hashCode() { return (major * 1000 + minor) * 1000 + patch; }
    @Override public String toString() { return major + "." + minor + "." + patch; }
}

public class Example1 {
    public static void main(String[] args) {
        List<Version> versions = new ArrayList<>();
        for (String s : new String[] {"1.10.0", "1.2.9", "2.0.0", "1.2.10", "0.9.5"}) versions.add(new Version(s));
        Collections.sort(versions);
        System.out.println("sorted: " + versions + "  (string sort would put 1.10.0 before 1.2.9)");
        System.out.println("latest: " + Collections.max(versions) + ", TreeSet: " + new TreeSet<>(versions));
    }
}
