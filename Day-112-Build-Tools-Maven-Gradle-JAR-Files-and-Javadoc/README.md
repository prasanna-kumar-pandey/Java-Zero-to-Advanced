# Day 112 · Build Tools: Maven, Gradle, JAR Files and Javadoc

_Advanced Java_

## Why build tools?
Real projects have hundreds of classes and dozens of libraries. Build tools **download dependencies** (from Maven Central), compile, run tests, package JARs and run plugins with one command.

## Maven (XML, convention over configuration)
```
my-app/
├── pom.xml
└── src/
    ├── main/java/com/example/App.java
    ├── main/resources/
    └── test/java/com/example/AppTest.java
```
Lifecycle: `mvn compile` → `test` → `package` (target/my-app-1.0.jar) → `install` → `deploy`. Coordinates: **groupId : artifactId : version**. Scopes: compile, test, provided, runtime.

## Gradle (Groovy/Kotlin DSL, fast incremental builds, used by Android)
`gradle build`, `gradle test`, `gradle run`; dependencies use `implementation` and `testImplementation`.

## JAR files and javadoc
- `jar cfe app.jar com.example.App -C out .` then `java -jar app.jar`.
- A JAR's `META-INF/MANIFEST.MF` holds `Main-Class`.
- **Javadoc** comments (`/** ... */` with `@param`, `@return`, `@throws`) become HTML docs with `javadoc -d docs src/*.java`.

## Examples

### A Maven project file  ([`pom.xml`](pom.xml))

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>in.prasanna.grid</groupId>
    <artifactId>energy-billing</artifactId>
    <version>1.0.0</version>
    <packaging>jar</packaging>

    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <!-- JSON library used by the application -->
        <dependency>
            <groupId>com.fasterxml.jackson.core</groupId>
            <artifactId>jackson-databind</artifactId>
            <version>2.17.2</version>
        </dependency>
        <!-- JUnit 5, only for tests -->
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>5.10.3</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-surefire-plugin</artifactId>
                <version>3.2.5</version>
            </plugin>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-jar-plugin</artifactId>
                <version>3.4.1</version>
                <configuration>
                    <archive>
                        <manifest>
                            <mainClass>in.prasanna.grid.App</mainClass>
                        </manifest>
                    </archive>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

### The same project in Gradle (Kotlin DSL)  ([`build.gradle.kts`](build.gradle.kts))

```kotlin
plugins {
    application
    java
}

group = "in.prasanna.grid"
version = "1.0.0"

java {
    toolchain { languageVersion.set(JavaLanguageVersion.of(21)) }
}

repositories { mavenCentral() }

dependencies {
    implementation("com.fasterxml.jackson.core:jackson-databind:2.17.2")
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application { mainClass.set("in.prasanna.grid.App") }

tasks.test { useJUnitPlatform() }
```

### Example 1: Javadoc comments and reading a JAR manifest  ([`Example1.java`](Example1.java))

```java
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarInputStream;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;

/**
 * Utility methods for electrical calculations.
 *
 * <p>Generate HTML documentation with {@code javadoc -d docs Example3.java}.</p>
 *
 * @author Prasanna Kumar Pandey
 * @version 1.0
 */
public class Example1 {
    /**
     * Calculates three-phase active power.
     *
     * @param lineVoltage line-to-line voltage in volts, must be positive
     * @param lineCurrent line current in amperes
     * @param powerFactor power factor between 0 and 1
     * @return active power in kilowatts
     * @throws IllegalArgumentException if the power factor is outside [0, 1]
     */
    public static double threePhaseKw(double lineVoltage, double lineCurrent, double powerFactor) {
        if (powerFactor < 0 || powerFactor > 1) throw new IllegalArgumentException("power factor must be in [0, 1]");
        return Math.sqrt(3) * lineVoltage * lineCurrent * powerFactor / 1000;
    }

    public static void main(String[] args) throws IOException {
        System.out.printf("415 V, 50 A, pf 0.9 -> %.2f kW%n", threePhaseKw(415, 50, 0.9));

        Manifest mf = new Manifest();                                  // build a JAR in memory
        mf.getMainAttributes().put(Attributes.Name.MANIFEST_VERSION, "1.0");
        mf.getMainAttributes().put(Attributes.Name.MAIN_CLASS, "in.prasanna.grid.App");
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (JarOutputStream jar = new JarOutputStream(bytes, mf)) {
            jar.putNextEntry(new JarEntry("in/prasanna/grid/App.class"));
            jar.write(new byte[] {(byte) 0xCA, (byte) 0xFE, (byte) 0xBA, (byte) 0xBE});
            jar.closeEntry();
        }
        try (JarInputStream in = new JarInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            System.out.println("MAIN_CLASS attribute in the manifest: " + in.getManifest().getMainAttributes().getValue(Attributes.Name.MAIN_CLASS));
            System.out.println("first entry: " + in.getNextJarEntry().getName());
        }
        System.out.println("A JAR is a zip file: its first bytes are 'PK' -> " + (bytes.toByteArray()[0] == 'P' && bytes.toByteArray()[1] == 'K'));
    }
}
```

## Practice

1. Create a Maven project with `mvn archetype:generate` and run `mvn package`.
2. Add a dependency (e.g. Gson) and use it to convert an object to JSON.
3. Build a runnable JAR of one of your projects and run it with `java -jar`.
4. Generate Javadoc for a class with documented methods.

---

[⬅ Day 111](../Day-111-Unit-Testing-Tests-JUnit-5-and-Test-Driven-Development/README.md) · [🏠 Home](../README.md) · [Day 113 ➡](../Day-113-Logging-Debugging-and-Writing-Clean-Java/README.md)
