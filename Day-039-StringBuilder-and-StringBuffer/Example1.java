// Day 039 · StringBuilder and StringBuffer
// StringBuilder methods and chaining
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java");
        sb.append(" is").append(' ').append("fun").append('!').append(2026);
        System.out.println("append  : " + sb);
        sb.insert(0, ">> ");
        System.out.println("insert  : " + sb);
        sb.delete(sb.length() - 4, sb.length());
        System.out.println("delete  : " + sb);
        sb.replace(3, 7, "JAVA");
        System.out.println("replace : " + sb);
        sb.setCharAt(sb.length() - 1, '?');
        System.out.println("setChar : " + sb);
        sb.deleteCharAt(0).deleteCharAt(0);
        System.out.println("delChar : [" + sb + "]");
        System.out.println("reverse : " + new StringBuilder("level up").reverse());
        System.out.println("indexOf fun: " + sb.indexOf("fun") + ", length " + sb.length() + ", capacity " + sb.capacity());
        sb.setLength(5);
        System.out.println("setLength(5): [" + sb + "]");
    }
}
