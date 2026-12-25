// Day 058 · Sealed Classes and Interfaces (Java 17)
// An expression tree evaluated with sealed types and records
// Run: java Example2.java        (or: javac Example2.java && java Example2)
sealed interface Expr permits Num, Add, Mul, Neg, Var { }
record Num(double value) implements Expr { }
record Add(Expr left, Expr right) implements Expr { }
record Mul(Expr left, Expr right) implements Expr { }
record Neg(Expr inner) implements Expr { }
record Var(String name) implements Expr { }

public class Example2 {
    static double eval(Expr e, double x) {
        return switch (e) {
            case Num n -> n.value();
            case Var v -> x;
            case Add(Expr l, Expr r) -> eval(l, x) + eval(r, x);
            case Mul(Expr l, Expr r) -> eval(l, x) * eval(r, x);
            case Neg(Expr in) -> -eval(in, x);
        };
    }

    static String show(Expr e) {
        return switch (e) {
            case Num n -> String.valueOf(n.value());
            case Var v -> v.name();
            case Add a -> "(" + show(a.left()) + " + " + show(a.right()) + ")";
            case Mul m -> show(m.left()) + " * " + show(m.right());
            case Neg n -> "-" + show(n.inner());
        };
    }

    public static void main(String[] args) {
        Expr p = new Add(new Mul(new Num(3), new Mul(new Var("x"), new Var("x"))), new Add(new Mul(new Num(2), new Var("x")), new Neg(new Num(5))));
        System.out.println("p(x) = " + show(p));
        for (double x : new double[] {0, 1, 2.5}) System.out.println("p(" + x + ") = " + eval(p, x));
    }
}
