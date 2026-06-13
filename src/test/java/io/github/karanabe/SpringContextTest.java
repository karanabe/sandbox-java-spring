package io.github.karanabe;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(
        properties = {
            "app.cli.enabled=false",
            "debug=false",
            "logging.level.org.springframework=warn"
        })
class SpringContextTest {

    @Autowired private GreetingService greetingService;

    @Autowired private CalculationService calculationService;

    @Autowired private HistoryService historyService;

    @Test
    void loadsServicesFromSpringContainer() {
        assertThat(greetingService.greet("Spring")).isEqualTo("Hello, Spring!");
        assertThat(calculationService.add(20, 22)).isEqualTo(42);
        assertThat(historyService.snapshot()).isEmpty();
    }
}
