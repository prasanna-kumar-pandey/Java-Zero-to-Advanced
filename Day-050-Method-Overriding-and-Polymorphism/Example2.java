// Day 050 · Method Overriding and Polymorphism
// Upcasting, downcasting and pattern matching with instanceof
// Run: java Example2.java        (or: javac Example2.java && java Example2)
class Animal { String sound() { return "..."; } }
class Dog extends Animal { @Override String sound() { return "woof"; } void fetch() { System.out.println("  dog fetches the ball"); } }
class Cat extends Animal { @Override String sound() { return "meow"; } void climb() { System.out.println("  cat climbs the tree"); } }

public class Example2 {
    public static void main(String[] args) {
        Animal[] zoo = {new Dog(), new Cat(), new Animal()};
        for (Animal a : zoo) {
            System.out.println(a.getClass().getSimpleName() + " says " + a.sound());
            if (a instanceof Dog d) d.fetch();                 // test and cast in one step
            else if (a instanceof Cat c) c.climb();
        }
        Animal a = new Cat();
        try {
            Dog wrong = (Dog) a;                               // compiles, fails at run time
            wrong.fetch();
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: " + e.getMessage().split(" \\(")[0]);
        }
    }
}
