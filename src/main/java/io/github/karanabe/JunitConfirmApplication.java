package io.github.karanabe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JunitConfirmApplication {

    public static void main(String[] args) {
        // Avoid accidental Spring debug output when a shell exports DEBUG for another tool.
        System.setProperty("debug", System.getProperty("debug", "false"));
        SpringApplication.run(JunitConfirmApplication.class, args);
    }
}
