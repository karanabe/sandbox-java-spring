package io.github.karanabe;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class GreetingServiceTest {

    private final GreetingService greetingService = new GreetingService();

    @Test
    void greetsTrimmedName() {
        assertThat(greetingService.greet(" Taro ")).isEqualTo("Hello, Taro!");
    }

    @Test
    void rejectsBlankName() {
        assertThatThrownBy(() -> greetingService.greet(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("name is required.");
    }
}
