// Day 029 · Recursion
// Classic recursive methods
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static long factorial(int n)       { return n <= 1 ? 1 : n * factorial(n - 1); }
    static int sumDigits(int n)        { return n == 0 ? 0 : n % 10 + sumDigits(n / 10); }
    static int gcd(int a, int b)       { return b == 0 ? a : gcd(b, a % b); }
    static double power(double x, int n) {
        if (n == 0) return 1;
        if (n < 0) return 1 / power(x, -n);
        double half = power(x, n / 2);
        return n % 2 == 0 ? half * half : half * half * x;
    }
    static String reverse(String s)    { return s.isEmpty() ? "" : reverse(s.substring(1)) + s.charAt(0); }
    static boolean isPalindrome(String s) {
        if (s.length() < 2) return true;
        return s.charAt(0) == s.charAt(s.length() - 1) && isPalindrome(s.substring(1, s.length() - 1));
    }
    static String toBinary(int n)      { return n < 2 ? String.valueOf(n) : toBinary(n / 2) + n % 2; }

    public static void main(String[] args) {
        System.out.println("20! = " + factorial(20));
        System.out.println("sumDigits(98765) = " + sumDigits(98765));
        System.out.println("gcd(1071, 462) = " + gcd(1071, 462));
        System.out.println("2^-3 = " + power(2, -3) + ", 3^13 = " + power(3, 13));
        System.out.println("reverse(\"recursion\") = " + reverse("recursion"));
        System.out.println("isPalindrome(\"malayalam\") = " + isPalindrome("malayalam"));
        System.out.println("toBinary(37) = " + toBinary(37));
    }
}
