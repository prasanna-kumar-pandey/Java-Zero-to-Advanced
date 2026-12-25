// Day 008 · Literals, Constants and Number Formats
// char literals, escapes and Unicode
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        char rupee = '₹';
        char tab = '\t';
        char quote = '\'';
        char[] om = {'ॐ'};
        System.out.println("Price: " + rupee + "499" + tab + "(rupee sign is U+20B9)");
        System.out.println("Quote char: " + quote + ", Om: " + new String(om));
        System.out.println("'A' + 1 as int  = " + ('A' + 1));
        System.out.println("'A' + 1 as char = " + (char) ('A' + 1));
        System.out.println("\"A\" + 1         = " + "A" + 1 + "  (String concatenation!)");
    }
}
