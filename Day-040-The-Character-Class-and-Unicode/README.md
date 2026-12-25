# Day 040 · The Character Class and Unicode

_Strings_

## char is a 16-bit Unicode value
```java
char c = 'A';            // 65
char hindi = 'अ';   // अ
int code = c;            // 65 (widening)
char next = (char) (c + 1);  // 'B'
```

## java.lang.Character helpers
| Method | |
|--------|--|
| `isLetter`, `isDigit`, `isLetterOrDigit` | classification |
| `isUpperCase`, `isLowerCase`, `isWhitespace` | |
| `toUpperCase`, `toLowerCase` | conversion |
| `getNumericValue('7')` | 7 |
| `Character.toString(c)`, `String.valueOf(c)` | to String |

## Digit/letter arithmetic
`c - '0'` → digit value; `(char) ('a' + 2)` → 'c'; `c - 'a'` → index 0..25 (frequency arrays).

## Beyond 16 bits
Emoji and some scripts need two `char`s (a **surrogate pair**). `length()` counts chars, `codePointCount` counts real characters; `codePoints()` streams them.

## Examples

### Example 1: Classifying characters in a password checker  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static String check(String pw) {
        int upper = 0, lower = 0, digit = 0, special = 0;
        for (char c : pw.toCharArray()) {
            if (Character.isUpperCase(c)) upper++;
            else if (Character.isLowerCase(c)) lower++;
            else if (Character.isDigit(c)) digit++;
            else if (!Character.isWhitespace(c)) special++;
        }
        int score = (pw.length() >= 8 ? 1 : 0) + (upper > 0 ? 1 : 0) + (lower > 0 ? 1 : 0) + (digit > 0 ? 1 : 0) + (special > 0 ? 1 : 0);
        String strength = score == 5 ? "STRONG" : score >= 3 ? "MEDIUM" : "WEAK";
        return String.format("%-14s U%d L%d D%d S%d -> %s", pw, upper, lower, digit, special, strength);
    }

    public static void main(String[] args) {
        for (String pw : new String[] {"abc", "password123", "Grid@2026", "NITK#ee77"}) System.out.println(check(pw));
    }
}
```

### Example 2: Character arithmetic: frequency, Caesar cipher and digit sums  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        String text = "microgrid controller";
        int[] freq = new int[26];
        for (char c : text.toCharArray()) if (Character.isLetter(c)) freq[c - 'a']++;
        StringBuilder f = new StringBuilder();
        for (int i = 0; i < 26; i++) if (freq[i] > 0) f.append((char) ('a' + i)).append(freq[i]).append(' ');
        System.out.println("frequencies: " + f);

        int shift = 3;
        StringBuilder enc = new StringBuilder();
        for (char c : "Attack at Dawn".toCharArray()) {
            if (Character.isUpperCase(c)) enc.append((char) ('A' + (c - 'A' + shift) % 26));
            else if (Character.isLowerCase(c)) enc.append((char) ('a' + (c - 'a' + shift) % 26));
            else enc.append(c);
        }
        System.out.println("Caesar +3: " + enc);

        String digits = "4096-2048";
        int sum = 0;
        for (char c : digits.toCharArray()) if (Character.isDigit(c)) sum += c - '0';
        System.out.println("digit sum of " + digits + " = " + sum + ", getNumericValue('7') = " + Character.getNumericValue('7'));
    }
}
```

### Example 3: Unicode: Hindi text, emoji and code points  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        String hindi = "भारत";           // भारत
        System.out.println("Hindi word: " + hindi + ", chars: " + hindi.length());
        for (char c : hindi.toCharArray()) System.out.printf("U+%04X ", (int) c);
        System.out.println();

        String smile = "ok 😀";                     // emoji outside the 16-bit range
        System.out.println("length() = " + smile.length() + ", codePointCount = " + smile.codePointCount(0, smile.length()));
        smile.codePoints().forEach(cp -> System.out.printf("U+%X ", cp));
        System.out.println();
        System.out.println("'A' + 1 = " + ('A' + 1) + ", (char) ('A' + 1) = " + (char) ('A' + 1));
        System.out.println("Character.isLetter on Hindi: " + Character.isLetter('भ'));
    }
}
```

## Practice

1. Count uppercase, lowercase, digits and spaces in a sentence.
2. Implement ROT13.
3. Convert "hello world" to "Hello World" using Character methods.
4. Why can `charAt` split an emoji into two halves?

---

[⬅ Day 039](../Day-039-StringBuilder-and-StringBuffer/README.md) · [🏠 Home](../README.md) · [Day 041 ➡](../Day-041-Classic-String-Problems/README.md)
