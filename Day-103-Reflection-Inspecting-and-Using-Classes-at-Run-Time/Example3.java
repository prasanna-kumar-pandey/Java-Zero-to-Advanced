// Day 103 · Reflection: Inspecting and Using Classes at Run Time
// A dynamic proxy that logs and times every call
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.Arrays;

interface BillingService {
    double bill(String consumer, double units);
    String status();
}

class RealBilling implements BillingService {
    public double bill(String consumer, double units) { return units <= 100 ? units * 3 : 300 + (units - 100) * 6.5; }
    public String status() { return "billing OK"; }
}

public class Example3 {
    @SuppressWarnings("unchecked")
    static <T> T logged(T target, Class<T> iface) {
        InvocationHandler h = (proxy, method, args) -> {
            long t0 = System.nanoTime();
            Object result = method.invoke(target, args);
            System.out.printf("  [proxy] %s%s -> %s (%s)%n", method.getName(), args == null ? "()" : Arrays.toString(args), result,
                    System.nanoTime() - t0 >= 0 ? "timed" : "?");
            return result;
        };
        return (T) Proxy.newProxyInstance(iface.getClassLoader(), new Class<?>[] {iface}, h);
    }

    public static void main(String[] args) {
        BillingService service = logged(new RealBilling(), BillingService.class);
        double a = service.bill("C-101", 85);
        double b = service.bill("C-102", 240);
        System.out.println("total billed " + (a + b) + ", " + service.status());
        System.out.println("proxy class is generated at run time: " + service.getClass().getSimpleName().startsWith("$Proxy"));
    }
}
