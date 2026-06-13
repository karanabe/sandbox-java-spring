package io.github.karanabe;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class SkippedResultDemoTest {

    @Disabled("JUnit result demo: this test intentionally appears as skipped.")
    @Test
    void intentionallySkippedForResultDisplayDemo() {}
}
