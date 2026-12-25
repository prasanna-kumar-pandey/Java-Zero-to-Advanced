# Day 105 · The Java Platform Module System (JPMS)

_Advanced Java_

## Modules (Java 9)
A module is a named group of packages with a descriptor `module-info.java`:
```java
module com.grid.billing {
    requires java.net.http;              // dependencies
    requires transitive com.grid.model;  // users of this module get model too
    exports com.grid.billing.api;        // packages other modules may use
    opens com.grid.billing.dto to com.fasterxml.jackson.databind;   // allow reflection
    uses com.grid.spi.TariffProvider;    // services
    provides com.grid.spi.TariffProvider with com.grid.billing.DefaultTariff;
}
```
- **Strong encapsulation**: packages not exported are invisible to other modules, even if classes are public.
- **Reliable configuration**: missing modules are detected at startup.
- The JDK itself is split into ~70 modules (`java --list-modules`); `jlink` builds a small custom runtime.

## Running
```
javac -d out --module-source-path src -m com.grid.app
java --module-path out -m com.grid.app/com.grid.app.Main
```
Code on the classpath lives in the **unnamed module** (it can read everything). Most applications still use the classpath; libraries and large systems benefit most from modules.

## Examples

### A module descriptor  ([`module-info.java`](module-info.java))

```java
module com.grid.app {
    requires java.logging;          // a JDK module we depend on
    exports com.grid.app;           // the only package visible to other modules
}
```

### A class in an internal package (not exported)  ([`com/grid/internal/Calibration.java`](com/grid/internal/Calibration.java))

```java
package com.grid.internal;

public class Calibration {                  // public, but hidden outside the module because the package is not exported
    public static double correct(double raw) { return raw * 0.9975 + 0.12; }
}
```

### The application uses its own internal package and reports module information  ([`com/grid/app/Main.java`](com/grid/app/Main.java))

```java
// Compile: javac module-info.java com/grid/internal/Calibration.java com/grid/app/Main.java
// Main-Class: com.grid.app.Main
package com.grid.app;

import com.grid.internal.Calibration;
import java.util.logging.Logger;

public class Main {
    private Main() { }                          // javac -Xlint: exported classes should not rely on the default constructor

    public static void main(String[] args) {
        Logger log = Logger.getLogger("grid");
        double v = Calibration.correct(231.0);
        System.out.printf("calibrated voltage %.3f V%n", v);
        Module m = Main.class.getModule();
        System.out.println("running as named module? " + m.isNamed() + " (on the classpath everything is the unnamed module)");
        System.out.println("String lives in module " + String.class.getModule().getName() + ", Logger in " + Logger.class.getModule().getName());
        System.out.println("run as a module with: java --module-path out -m com.grid.app/com.grid.app.Main");
        log.fine("not printed at the default INFO level");
    }
}
```

## Practice

1. Compile and run this example as a real module using `--module-path`.
2. Split it into two modules (`com.grid.model` and `com.grid.app`) and export the model package.
3. Try to use a non-exported package from another module and read the error.
4. Use `jlink` to build a runtime that contains only java.base and java.logging.

---

[⬅ Day 104](../Day-104-JVM-Internals-Class-Loading-Memory-Areas-and-Garbage-Collection/README.md) · [🏠 Home](../README.md) · [Day 106 ➡](../Day-106-Networking-Sockets-URLs-and-a-TCP-Client-Server/README.md)
