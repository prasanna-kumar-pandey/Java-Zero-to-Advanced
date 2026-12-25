// Day 060 · SOLID Principles
// Liskov substitution and interface segregation
// Run: java Example3.java        (or: javac Example3.java && java Example3)
interface Readable { String read(); }
interface Writable { void write(String data); }

class ReadOnlyConfig implements Readable {                // only what it can really do
    public String read() { return "voltage=230"; }
}

class LogFile implements Readable, Writable {
    private final StringBuilder content = new StringBuilder();
    public String read() { return content.toString(); }
    public void write(String data) { content.append(data).append(';'); }
}

class Bird { String move() { return "walks"; } }
class FlyingBird extends Bird { String fly() { return "flies"; } }
class Sparrow extends FlyingBird { }
class Penguin extends Bird { @Override String move() { return "waddles and swims"; } }   // no fly() to break

public class Example3 {
    static void backup(Readable source, Writable target) { target.write(source.read()); }

    public static void main(String[] args) {
        LogFile log = new LogFile();
        backup(new ReadOnlyConfig(), log);
        backup(new ReadOnlyConfig(), log);
        System.out.println("log: " + log.read());

        Bird[] birds = {new Sparrow(), new Penguin()};
        for (Bird b : birds) {                             // every Bird works where a Bird is expected
            String s = b.getClass().getSimpleName() + " " + b.move();
            if (b instanceof FlyingBird f) s += " and " + f.fly();
            System.out.println(s);
        }
    }
}
