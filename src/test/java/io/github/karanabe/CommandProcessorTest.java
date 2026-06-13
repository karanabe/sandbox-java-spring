package io.github.karanabe;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;

class CommandProcessorTest {

    private CommandProcessor commandProcessor;

    @BeforeEach
    void setUp() {
        commandProcessor =
                new CommandProcessor(
                        new GreetingService(), new CalculationService(), new HistoryService());
    }

    @AfterEach
    void tearDown() {
        MDC.clear();
    }

    @Test
    void processesGreetingAndRecordsHistory() {
        CommandResult greeting = commandProcessor.process("greet Taro");
        CommandResult history = commandProcessor.process("history");

        assertThat(greeting).isEqualTo(CommandResult.continueWith("Hello, Taro!"));
        assertThat(history.output()).isEqualTo("1. greet Taro -> Hello, Taro!");
    }

    @Test
    void processesAdditionAndRecordsHistory() {
        CommandResult addition = commandProcessor.process("add 7 35");
        CommandResult history = commandProcessor.process("history");

        assertThat(addition).isEqualTo(CommandResult.continueWith("7 + 35 = 42"));
        assertThat(history.output()).isEqualTo("1. add 7 35 -> 7 + 35 = 42");
    }

    @Test
    void reportsEmptyHistory() {
        assertThat(commandProcessor.process("history").output()).isEqualTo("No history.");
    }

    @Test
    void returnsHelpText() {
        assertThat(commandProcessor.process("help").output())
                .contains("greet <name>", "add <left> <right>", "history");
    }

    @Test
    void exitsInteractiveMode() {
        assertThat(commandProcessor.process("quit")).isEqualTo(CommandResult.exit("Bye."));
    }

    @Test
    void returnsErrorForInvalidInputWithoutRecordingHistory() {
        CommandResult result = commandProcessor.process("add one 2");
        CommandResult history = commandProcessor.process("history");

        assertThat(result.output()).isEqualTo("ERROR: left must be an integer.");
        assertThat(history.output()).isEqualTo("No history.");
    }

    @Test
    void returnsErrorForUnknownCommand() {
        assertThat(commandProcessor.process("unknown").output())
                .isEqualTo("ERROR: unknown command: unknown");
    }

    @Test
    void clearsTraceIdAfterSuccessfulCommand() {
        commandProcessor.process("greet Taro");

        assertThat(MDC.get(CommandTraceContext.TRACE_ID_KEY)).isNull();
    }

    @Test
    void clearsTraceIdAfterInvalidCommand() {
        commandProcessor.process("add one 2");

        assertThat(MDC.get(CommandTraceContext.TRACE_ID_KEY)).isNull();
    }
}
