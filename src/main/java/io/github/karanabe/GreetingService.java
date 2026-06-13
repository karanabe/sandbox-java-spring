package io.github.karanabe;

import org.springframework.stereotype.Service;

@Service
public final class GreetingService {

    public String greet(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name is required.");
        }
        return "Hello, " + name.trim() + "!";
    }
}
