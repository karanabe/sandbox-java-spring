package io.github.karanabe;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.UUID;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;

class CommandTraceContextTest {

    @AfterEach
    void tearDown() {
        MDC.clear();
    }

    @Test
    void setsUuidTraceIdDuringCommandScopeAndClearsAfterward() {
        String traceId = CommandTraceContext.call(() -> MDC.get(CommandTraceContext.TRACE_ID_KEY));

        assertThat(UUID.fromString(traceId).toString()).isEqualTo(traceId);
        assertThat(MDC.get(CommandTraceContext.TRACE_ID_KEY)).isNull();
    }

    @Test
    void restoresExistingTraceIdAfterCommandScope() {
        MDC.put(CommandTraceContext.TRACE_ID_KEY, "existing-trace");

        String traceId = CommandTraceContext.call(() -> MDC.get(CommandTraceContext.TRACE_ID_KEY));

        assertThat(traceId).isNotEqualTo("existing-trace");
        assertThat(MDC.get(CommandTraceContext.TRACE_ID_KEY)).isEqualTo("existing-trace");
    }
}
