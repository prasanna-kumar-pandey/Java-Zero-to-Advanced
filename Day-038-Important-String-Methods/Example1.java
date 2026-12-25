// Day 038 · Important String Methods
// Searching inside strings
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        String s = "the transformer steps the voltage up and the current down";
        System.out.println("length          : " + s.length());
        System.out.println("charAt(4)       : " + s.charAt(4));
        System.out.println("indexOf(\"the\")  : " + s.indexOf("the"));
        System.out.println("indexOf(\"the\",1): " + s.indexOf("the", 1));
        System.out.println("lastIndexOf(the): " + s.lastIndexOf("the"));
        System.out.println("contains volt   : " + s.contains("volt"));
        System.out.println("startsWith the  : " + s.startsWith("the") + ", endsWith down: " + s.endsWith("down"));

        int count = 0;
        for (int i = s.indexOf("the"); i >= 0; i = s.indexOf("the", i + 1)) count++;
        System.out.println("\"the\" occurs " + count + " times");

        System.out.println("\"apple\".compareTo(\"banana\") = " + "apple".compareTo("banana"));
        System.out.println("\"Zebra\".compareToIgnoreCase(\"apple\") = " + "Zebra".compareToIgnoreCase("apple"));
        System.out.println("isBlank on \"   \": " + "   ".isBlank() + ", isEmpty: " + "   ".isEmpty());
    }
}
