// Day 109 · Design Patterns I: Creational Patterns
// Factory method and abstract factory
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.List;

interface Notification { String send(String to, String msg); }
class SmsNotification implements Notification { public String send(String to, String m) { return "SMS to " + to + ": " + m; } }
class EmailNotification implements Notification { public String send(String to, String m) { return "EMAIL to " + to + ": " + m; } }
class WhatsAppNotification implements Notification { public String send(String to, String m) { return "WHATSAPP to " + to + ": " + m; } }

final class NotificationFactory {                              // factory method
    private NotificationFactory() { }
    static Notification create(String channel) {
        return switch (channel.toLowerCase()) {
            case "sms" -> new SmsNotification();
            case "email" -> new EmailNotification();
            case "whatsapp" -> new WhatsAppNotification();
            default -> throw new IllegalArgumentException("unknown channel " + channel);
        };
    }
}

interface Button { String render(); }
interface Chart { String render(); }
interface UiFactory { Button button(String label); Chart chart(String title); }       // abstract factory

class LightTheme implements UiFactory {
    public Button button(String l) { return () -> "[ " + l + " ] (light)"; }
    public Chart chart(String t) { return () -> "chart '" + t + "' on white"; }
}
class DarkTheme implements UiFactory {
    public Button button(String l) { return () -> "[ " + l + " ] (dark)"; }
    public Chart chart(String t) { return () -> "chart '" + t + "' on black"; }
}

public class Example2 {
    public static void main(String[] args) {
        for (String ch : List.of("sms", "email", "whatsapp")) System.out.println(NotificationFactory.create(ch).send("98xxxxxx10", "bill generated"));
        for (UiFactory ui : List.of(new LightTheme(), new DarkTheme()))      // the whole family changes together
            System.out.println(ui.button("Pay now").render() + " | " + ui.chart("Monthly usage").render());
    }
}
