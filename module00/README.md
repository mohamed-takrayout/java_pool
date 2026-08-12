**Java Module 00 — Summary & Build Instructions

**Overview**
- **Purpose:** : Learn Java primitive types, basic I/O, Strings, simple arrays and control flow through small exercises.
- **Files in this workspace:**
  - [ex00/Program.java](ex00/Program.java#L1) — Sum of digits (six-digit integer).
  - [ex01/Program.java](ex01/Program.java#L1) — Prime check with iteration count.
  - [ex02/Program.java](ex02/Program.java#L1) — Streaming processing: count queries whose digits-sum is prime.
  - [ex03/Program.java](ex03/Program.java#L1) — Weekly-minimums visualization (console graph).
  - [ex04/Program.java](ex04/Program.java#L1) — Character-frequency histogram (top 10).
  - [ex05/Program.java](ex05/Program.java#L1) — Simple timetable + attendance recording.

**What You Learn (by exercise)**
- **Exercise 00:** : integer arithmetic, digit extraction using modulo and division, printing results.
- **Exercise 01:** : standard input reading with Scanner, loop-based primality test, counting comparison steps, input validation and error handling (Program exits with non-zero code on invalid input).
- **Exercise 02:** : processing a stream of inputs (do/while), breaking criteria (sentinel 42), composing helper logic (digit sum + primality), simple modularization (private static helpers).
- **Exercise 03:** : parsing structured input, minimal data encoding without arrays (the example encodes week minima into a numeric storage), building console charts, input validation and ordered input requirement handling.
- **Exercise 04:** : working with Strings and char arrays, counting occurrences using an indexed frequency array for Unicode BMP, sorting by frequency, building a scalable histogram (height normalization).
- **Exercise 05:** : modeling small fixed-size collections with arrays, parsing multi-stage input (students → schedule → attendance), mapping class occurrences and printing a tabular timetable with attendance markers.

**Notes About The Implementations**
- Several exercises use the default package (no package declaration) and classes named Program. That makes compilation and execution simple for small examples.
- A few Program.java files (ex03, ex04, ex05) provide instance method main (signature void main()) rather than the standard public static void main(String[]). To run them with java you will need to adapt them to the standard signature (or instantiate Program and call main from a public static main wrapper).
- Error messages and exact spelling vary across implementations (e.g., small typos for IllegalArgument). The README documents behavior, not exact output spelling.

**Compile & Run — JVM (standard JDK)**
- Step 1 — compile (place class files under out/):

```bash
javac -d out ex00/Program.java
javac -d out ex01/Program.java
javac -d out ex02/Program.java
javac -d out ex03/Program.java
javac -d out ex04/Program.java
javac -d out ex05/Program.java
```

- Step 2 — run an exercise (example: ex02):

```bash
# run from repository root
java -cp out Program    # when class is in default package and declared public
```

- Notes:
  - If a Program file does not expose a public static void main(String[]), add a small launcher class or change the signature:

```java
public class Runner {
    public static void main(String[] args) {
        new Program().main(); // call the instance main if implemented that way
    }
}
```

**Compile & Run — GraalVM Native Image (AOT)**
- GraalVM can run code as a regular JVM (like OpenJDK) and can produce a native executable with native-image. Advantages/disadvantages are discussed below.

- Prerequisites:
  - Install GraalVM distribution matching your JDK (e.g. GraalVM CE). Put graalvm/bin on PATH or set JAVA_HOME to GraalVM root.
  - Install native-image tool if not present:

```bash
# using graalvm's gu tool
gu install native-image
```

- Build steps (example for ex02):

```bash
# compile to classes
javac -d out ex02/Program.java
# produce native image (from GraalVM's native-image)
native-image --no-fallback -cp out Program -H:Name=ex02-native
# run the produced binary
./ex02-native
```

- Important native-image notes:
  - Native images perform ahead-of-time (AOT) compilation; the result is a platform-specific native executable.
  - Reflection, dynamic class loading, proxies and other JVM dynamic features require explicit configuration (reflection config files) to be available in the native image.
  - native-image may fail or produce unexpected results if the program relies on runtime bytecode generation or heavy reflection unless configured.

**Useful compile/run flags (OpenJDK 25 + GraalVM native-image)**

- javac (compile)
  - `-d <dir>` : output directory for .class files (use `-d out`).
  - `--release <N>` : compile against a specific Java release (useful when targeting a lower baseline).
  - `-g` : include debug info.
  - `-encoding UTF-8` : set source file encoding.
  - `-classpath` / `-cp` : classpath for additional jars.
  - Example:

    ```bash
    javac -d out --release 25 -g -encoding UTF-8 ex02/Program.java
    ```

- java (run)
  - `-cp <path>` or `--class-path` : classpath.
  - `-Xmx<size>` / `-Xms<size>` : heap sizes, e.g. `-Xmx1G`.
  - `-D<name>=<value>` : system properties.
  - `--enable-preview` : enable preview language features if used.
  - Example:

    ```bash
    java -cp out -Xmx512M Program
    printf "198131\n12901212\n11122\n42\n" | java -cp out Program
    ```

- jar (package)
  - Create a jar from compiled classes:

    ```bash
    jar --create --file app.jar -C out .
    ```

  - Run a jar that contains a `Main-Class` manifest entry:

    ```bash
    java -jar app.jar
    ```

- native-image (GraalVM AOT) — common flags
  - `--no-fallback` : fail build rather than creating a fallback image (recommended for clean builds).
  - `-H:Name=<name>` : set output binary name.
  - `-H:Class=<main-class>` : specify main class explicitly (useful when classpath/jar ambiguity exists).
  - `-H:ConfigurationFileDirectories=<dir>` : load reflection/resource config files generated by the native-image agent or by hand.
  - `-J-Xmx<size>` : pass JVM options to the native-image builder (e.g. `-J-Xmx6G`).
  - `-H:+ReportExceptionStackTraces` : improve build error diagnostics.
  - Example (from compiled classes):

    ```bash
    native-image --no-fallback -cp out Program -H:Name=ex02-native
    ./ex02-native
    ```

  - Example (from jar):

    ```bash
    jar --create --file ex02.jar -C out/ex02 .
    native-image --no-fallback -jar ex02.jar -H:Name=ex02-native
    ```

- native-image agent (generate reflection/resource config)
  - Run the JVM program with the agent to record reflective/resource usage:

    ```bash
    java -agentlib:native-image-agent=config-output-dir=./native-image-config -cp out Program
    ```

  - Then build using the generated config directory:

    ```bash
    native-image --no-fallback -cp out Program -H:Name=ex02-native -H:ConfigurationFileDirectories=./native-image-config
    ```

- Useful native-image builder/troubleshooting flags
  - `-J-Xmx6G` : increase builder heap if builds fail due to memory.
  - `-H:Log=registerResource:ALL` : trace resource registration problems.
  - `-H:+TraceClassInitialization` : help diagnose class initialization/runtime-init issues.
  - If `native-image` is not found: ensure GraalVM `bin` is on `PATH` and run `gu install native-image` using the GraalVM `gu` tool.

**Quick recommendations**
- Use `--release` when compiling to target an older Java baseline; prefer matching GraalVM and compile target versions for native-image builds.
- Use the native-image agent to capture reflection/resource needs for non-trivial programs before building.
- Prefer the standard JVM for development and debugging; use native-image for faster startup and single-binary distribution when dynamic features are limited.

**Differences: JVM vs GraalVM Native Image (summary)**
- **Compilation model:** : JVM uses bytecode with JIT compilation at runtime; GraalVM native-image performs AOT compilation into a native binary.
- **Startup time:** : JVM startup is slower than a native image for short-lived processes (native image starts almost instantly); JVM has JIT warmup overhead for peak performance.
- **Peak throughput:** : JVM with a good JIT often achieves higher peak throughput after warmup; native image may not reach the same peak performance on long-running, highly-optimized workloads.
- **Memory footprint:** : native images typically use less memory at runtime (no full JVM), while JVM heap and metaspace increase memory usage.
- **Compatibility:** : JVM runs standard Java bytecode and supports dynamic features; native-image restricts certain dynamic behaviors or requires configuration to support reflection and dynamic classloading.
- **Binary size:** : native image produces a standalone binary (often tens of megabytes), while JVM approach needs JRE/JDK present and uses class files/jar distribution.
- **Debugging & Tooling:** : JVM supports full debugging, profiling and attachable tooling; native image has different tooling and limited dynamic attach capability.

**Practical Recommendations for these exercises**
- Use standard JVM for development, quick iteration and debugging. Compile and run with javac/java while editing.
- If you need faster startup or want to distribute a single executable, try GraalVM native-image — but first adapt code to avoid unsupported dynamic behaviors and provide reflection configuration if necessary.
- For the workspace examples: if a Program uses an instance main, add a small static wrapper (Runner) for easy running and for native-image compatibility.

**Quick Troubleshooting**
- If java reports no main method: create a public static main wrapper or change the Program signature to public static void main(String[] args).
- If native-image fails: run native-image with -H:Log=registerResource:ALL or examine the error — it commonly demands reflection configuration for libraries that use reflection.

**Next Steps (optional)**
- I can:
  - Add public static main wrappers for ex03, ex04 and ex05 so they run immediately with java and native-image.
  - Build and test native images locally (requires GraalVM available in the environment).


