# Day 005 · Building Blocks: Tokens, Keywords, Identifiers, Comments and Naming Conventions

_Introduction_

## Tokens
| Token | Examples |
|-------|----------|
| Keywords | `class`, `public`, `int`, `if`, `return` |
| Identifiers | `totalMarks`, `Student`, `MAX_SIZE` |
| Literals | `42`, `3.14`, `'A'`, `"text"`, `true`, `null` |
| Operators | `+ - * / % == && ++ ->` |
| Separators | `; , . ( ) { } [ ] ::` |

## Keywords (reserved words)
`abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while`
(`const` and `goto` are reserved but unused.) **Literals** `true`, `false`, `null` cannot be names either. **Contextual keywords** such as `var`, `record`, `yield`, `sealed`, `permits`, `non-sealed`, `module` have special meaning only in some places.

## Identifier rules
1. Letters, digits, `_` and `$`; cannot start with a digit.
2. Not a keyword or literal.
3. Case-sensitive. No length limit.
4. Unicode letters are allowed (but stick to English in real code).

## Naming conventions (very important in Java)
| Thing | Convention | Example |
|-------|------------|---------|
| Class, interface, enum, record | **PascalCase** (nouns) | `BankAccount`, `Comparable` |
| Method | **camelCase** (verbs) | `calculateBill()`, `getName()` |
| Variable | camelCase | `totalMarks`, `isActive` |
| Constant (`static final`) | **UPPER_SNAKE_CASE** | `MAX_SPEED`, `PI` |
| Package | all lowercase, reversed domain | `com.nitk.billing` |

## Comments
```java
// single line
/* multi-line */
/** Javadoc: documents classes and methods; the javadoc tool turns it into HTML.
 *  @param name the student's name
 *  @return a greeting */
```

## Examples

### Example 1: Valid and invalid identifiers  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        int marks = 90;
        int Marks = 75;             // different from marks
        int _count = 1;
        int $price = 499;
        int student2 = 2;
        int totalMarks = marks + Marks;
        // int 2student = 2;        invalid: starts with a digit
        // int class = 5;           invalid: keyword
        // int total-marks = 5;     invalid: '-' is an operator
        int var = 10;               // allowed: var is only a contextual keyword
        System.out.println(marks + " " + Marks + " " + _count + " " + $price + " " + student2 + " " + totalMarks + " " + var);
    }
}
```

### Example 2: Javadoc comments and naming conventions in a small class  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    /** Maximum units in the first tariff slab. */
    static final int FIRST_SLAB_UNITS = 100;

    /**
     * Calculates the energy charge for a domestic consumer.
     *
     * @param units units consumed in the month
     * @return the energy charge in rupees
     */
    static double calculateEnergyCharge(int units) {
        if (units <= FIRST_SLAB_UNITS) {
            return units * 3.5;
        }
        return FIRST_SLAB_UNITS * 3.5 + (units - FIRST_SLAB_UNITS) * 5.0;
    }

    public static void main(String[] args) {
        int unitsConsumed = 180;            // camelCase variable
        double billAmount = calculateEnergyCharge(unitsConsumed);
        System.out.println("Bill for " + unitsConsumed + " units = Rs " + billAmount);
    }
}
```

### Example 3: Counting tokens of a statement  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        String statement = "int total = price * quantity ;";
        String[] tokens = statement.trim().split("\\s+");
        System.out.println("The statement \"" + statement + "\" has " + tokens.length + " tokens:");
        for (String t : tokens) {
            String kind = t.equals("int") ? "keyword"
                        : t.matches("[A-Za-z_$][A-Za-z0-9_$]*") ? "identifier"
                        : t.equals(";") ? "separator" : "operator";
            System.out.printf("  %-9s %s%n", t, kind);
        }
    }
}
```

## Practice

1. Which are valid identifiers? `_temp`, `3phase`, `phase3`, `my name`, `voltage$`, `Class`, `class`, `record`.
2. Rename these to follow conventions: `bank_account` (class), `Calculate_Total` (method), `maxsize` (constant).
3. Write a Javadoc comment for a method `double area(double r)` and generate HTML with `javadoc`.
4. Why is `var` allowed as a variable name but not as a class name?

---

[⬅ Day 004](../Day-004-How-Java-Runs-Bytecode-the-JVM-and-the-JIT-Compiler/README.md) · [🏠 Home](../README.md) · [Day 006 ➡](../Day-006-Variables-Declaration-Initialization-Scope-and-var/README.md)
