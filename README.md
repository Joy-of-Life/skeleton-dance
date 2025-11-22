# Skeleton Dance

This small Java Swing project has been upgraded to require Java 21 (LTS).

## Requirements

- Java 21 (JDK 21) installed and available on PATH or set via `JAVA_HOME`.
- Apache Maven (3.9.x recommended).

## Build

```powershell
# set JDK 21 for current session (adjust path if different)
$env:JAVA_HOME = 'C:\\Program Files\\Java\\jdk-21'
$env:Path = "$env:JAVA_HOME\\bin;${env:Path}"

# Build a runnable shaded JAR
mvn -T 1C clean package

# Run the resulting jar
java -jar target\\skeleton-dance-0.1.0-shaded.jar
```

## Notes

- The `Skeleton.png` image is packaged under `src/main/resources/images/` and will be loaded from the classpath at runtime.
- The build enforces JDK 21 via the Maven Enforcer plugin; builds on older JDKs will fail.
- If you want `mvn` available permanently, add Maven's `bin` directory to your PATH or install via your package manager.

## What I changed in this upgrade

- Upgraded compiler target to Java 21 and set `<release>21` in `pom.xml`.
- Added Maven Shade plugin to produce a runnable fat JAR.
- Added Maven Enforcer plugin to require Java 21.
- Moved `Skeleton.png` into `src/main/resources/images/` and load it from the classpath.
- Updated `Main.java` to animate and draw the resource image with fallback drawing.

If you want me to commit these changes to a git branch, I can initialize a repository and create a branch called `upgrade/java-21`.
