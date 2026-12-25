// Day 105 · The Java Platform Module System (JPMS)
// The application uses its own internal package and reports module information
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
