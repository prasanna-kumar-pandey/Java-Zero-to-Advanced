// Day 102 · Annotations: Built-in and Custom
// A custom annotation for validation, read with reflection
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Range {
    double min();
    double max();
    String unit() default "";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface NotBlank { }

class InverterConfig {
    @NotBlank String name = "INV-01";
    @Range(min = 180, max = 260, unit = "V") double outputVoltage = 275;
    @Range(min = 49.5, max = 50.5, unit = "Hz") double frequency = 50.02;
    @Range(min = 0, max = 100, unit = "%") int maxLoad = 85;
    @NotBlank String site = " ";
}

public class Example2 {
    static List<String> validate(Object obj) throws IllegalAccessException {
        List<String> errors = new ArrayList<>();
        for (Field f : obj.getClass().getDeclaredFields()) {
            f.setAccessible(true);
            Object value = f.get(obj);
            Range r = f.getAnnotation(Range.class);
            if (r != null) {
                double v = ((Number) value).doubleValue();
                if (v < r.min() || v > r.max()) errors.add(f.getName() + " = " + v + r.unit() + " not in [" + r.min() + ", " + r.max() + "]");
            }
            if (f.isAnnotationPresent(NotBlank.class) && value.toString().isBlank()) errors.add(f.getName() + " must not be blank");
        }
        return errors;
    }

    public static void main(String[] args) throws IllegalAccessException {
        List<String> errors = validate(new InverterConfig());
        System.out.println(errors.isEmpty() ? "config valid" : errors.size() + " problems:");
        errors.forEach(e -> System.out.println("  - " + e));
    }
}
