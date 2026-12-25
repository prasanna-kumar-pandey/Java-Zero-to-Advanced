// Day 102 · Annotations: Built-in and Custom
// Annotation-driven command dispatcher
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.TreeMap;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Command {
    String value();                      // the name: @Command("status")
    String help() default "";
}

class ControllerCommands {
    @Command(value = "status", help = "show the controller status")
    String status() { return "running, battery 76%"; }

    @Command(value = "island", help = "disconnect from the grid")
    String island() { return "switched to island mode"; }

    @Command("reset")
    String reset() { return "counters cleared"; }

    String helperNotACommand() { return "hidden"; }
}

public class Example3 {
    public static void main(String[] args) throws Exception {
        ControllerCommands target = new ControllerCommands();
        Map<String, Method> commands = new TreeMap<>();
        for (Method m : ControllerCommands.class.getDeclaredMethods()) {
            Command c = m.getAnnotation(Command.class);
            if (c != null) commands.put(c.value(), m);
        }
        System.out.println("available commands:");
        commands.forEach((name, m) -> System.out.println("  " + name + "  " + m.getAnnotation(Command.class).help()));
        for (String input : new String[] {"status", "island", "reboot"}) {
            Method m = commands.get(input);
            System.out.println("> " + input + " : " + (m == null ? "unknown command" : m.invoke(target)));
        }
    }
}
