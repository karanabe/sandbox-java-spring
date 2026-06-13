# sandbox-java-spring

This is a Spring Boot and JUnit sandbox project. It runs as a CLI application and supports the `greet`, `add`, and `history` commands. Its main purpose is to inspect how JUnit/Surefire reports successful, skipped, and failed tests.

## Requirements

- JDK 25
- Maven 3.9.11

The project includes `.mvn/jvm.config` to suppress the Maven-internal `sun.misc.Unsafe` warning that appears with JDK 25.

## Build And Test

Run the normal test suite. The intentionally failing test tagged with `demo-failure` is excluded by default.

```sh
mvn test
```

Clean the project and build the executable jar.

```sh
mvn clean package
```

Apply formatting with Spotless.

```sh
mvn spotless:apply
```

Check for formatting violations.

```sh
mvn spotless:check
```

Run the normal tests, package the jar, and run the Spotless check.

```sh
mvn verify
```

## JUnit Failure Demo

Use the `demo-failure` profile when you want to inspect JUnit failure output. This command is expected to fail.

```sh
mvn -Pdemo-failure test
```

Test reports are written to `target/surefire-reports/`.

## Run The CLI

Run one command and exit:

```sh
mvn spring-boot:run -Dspring-boot.run.arguments="greet Taro"
```

Run in interactive mode:

```sh
mvn spring-boot:run
```

Available commands:

- `greet <name>`: print a greeting
- `add <left> <right>`: add two integers
- `history`: show the successful command history for the current session
- `help`: show help
- `exit` / `quit`: exit interactive mode
