// Day 041 · Classic String Problems
// Palindromes, anagrams and rotation check
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.Arrays;

public class Example1 {
    static boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            char a = s.charAt(i), b = s.charAt(j);
            if (!Character.isLetterOrDigit(a)) { i++; continue; }
            if (!Character.isLetterOrDigit(b)) { j--; continue; }
            if (Character.toLowerCase(a) != Character.toLowerCase(b)) return false;
            i++; j--;
        }
        return true;
    }

    static boolean anagram(String a, String b) {
        int[] count = new int[26];
        for (char c : a.toLowerCase().toCharArray()) if (Character.isLetter(c)) count[c - 'a']++;
        for (char c : b.toLowerCase().toCharArray()) if (Character.isLetter(c)) count[c - 'a']--;
        return Arrays.stream(count).allMatch(x -> x == 0);
    }

    public static void main(String[] args) {
        for (String s : new String[] {"Madam", "A man, a plan, a canal: Panama", "Java"})
            System.out.println("\"" + s + "\" palindrome? " + isPalindrome(s));
        System.out.println("listen/silent anagram? " + anagram("listen", "silent"));
        System.out.println("Dormitory/Dirty room anagram? " + anagram("Dormitory", "Dirty room"));
        String s1 = "ABCDE", s2 = "CDEAB";
        System.out.println(s2 + " is a rotation of " + s1 + "? " + (s1.length() == s2.length() && (s1 + s1).contains(s2)));
    }
}
