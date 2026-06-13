package io.github.karanabe;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("demo-failure")
class DemoFailureTest {

    @Test
    void intentionallyFailsForJUnitReportDemo() {
        assertThat("actual JUnit failure output").isEqualTo("expected JUnit failure output");
    }
}
