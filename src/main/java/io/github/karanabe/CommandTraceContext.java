package io.github.karanabe;

import java.util.UUID;
import java.util.function.Supplier;
import org.slf4j.MDC;

final class CommandTraceContext {

    static final String TRACE_ID_KEY = "traceid";

    private CommandTraceContext() {}

    static <T> T call(Supplier<T> supplier) {
        String previousTraceId = MDC.get(TRACE_ID_KEY);
        MDC.put(TRACE_ID_KEY, UUID.randomUUID().toString());
        try {
            return supplier.get();
        } finally {
            if (previousTraceId == null) {
                MDC.remove(TRACE_ID_KEY);
            } else {
                MDC.put(TRACE_ID_KEY, previousTraceId);
            }
        }
    }
}
