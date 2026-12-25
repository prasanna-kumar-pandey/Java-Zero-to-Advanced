// Day 012 · Bitwise and Shift Operators
// Permission flags stored in one int
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    static final int READ = 1;       // 001
    static final int WRITE = 1 << 1; // 010
    static final int EXECUTE = 1 << 2; // 100

    static String describe(int p) {
        return ((p & READ) != 0 ? "r" : "-") + ((p & WRITE) != 0 ? "w" : "-") + ((p & EXECUTE) != 0 ? "x" : "-");
    }

    public static void main(String[] args) {
        int perms = READ | WRITE;
        System.out.println("start      : " + describe(perms));
        perms |= EXECUTE;                       // grant
        System.out.println("grant x    : " + describe(perms));
        perms &= ~WRITE;                        // revoke
        System.out.println("revoke w   : " + describe(perms));
        perms ^= READ;                          // toggle
        System.out.println("toggle r   : " + describe(perms));
        System.out.println("has execute? " + ((perms & EXECUTE) == EXECUTE));
    }
}
