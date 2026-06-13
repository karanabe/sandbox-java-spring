package io.github.karanabe;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.springframework.stereotype.Service;

@Service
public final class CommandProcessor {

    private static final String HELP =
            """
            Commands:
              greet <name>          Print a greeting.
              add <left> <right>    Add two integers.
              history               Show successful command history.
              help                  Show this help.
              exit | quit           Exit interactive mode.
            """
                    .stripTrailing();

    private final GreetingService greetingService;
    private final CalculationService calculationService;
    private final HistoryService historyService;

    public CommandProcessor(
            GreetingService greetingService,
            CalculationService calculationService,
            HistoryService historyService) {
        this.greetingService = Objects.requireNonNull(greetingService, "greetingService");
        this.calculationService = Objects.requireNonNull(calculationService, "calculationService");
        this.historyService = Objects.requireNonNull(historyService, "historyService");
    }

    public CommandResult process(String input) {
        return CommandTraceContext.call(() -> processCommand(input));
    }

    private CommandResult processCommand(String input) {
        String[] tokens = tokenize(input);
        if (tokens.length == 0) {
            return error("command is required.");
        }

        return switch (tokens[0].toLowerCase(Locale.ROOT)) {
            case "greet" -> greet(tokens);
            case "add" -> add(tokens);
            case "history" -> history(tokens);
            case "help" -> help(tokens);
            case "exit", "quit" -> exit(tokens);
            default -> error("unknown command: " + tokens[0]);
        };
    }

    private CommandResult greet(String[] tokens) {
        if (tokens.length != 2) {
            return usage("greet <name>");
        }

        try {
            String output = greetingService.greet(tokens[1]);
            historyService.record(String.join(" ", tokens), output);
            return CommandResult.continueWith(output);
        } catch (IllegalArgumentException exception) {
            return error(exception.getMessage());
        }
    }

    private CommandResult add(String[] tokens) {
        if (tokens.length != 3) {
            return usage("add <left> <right>");
        }

        try {
            int left = parseInt(tokens[1], "left");
            int right = parseInt(tokens[2], "right");
            int sum = calculationService.add(left, right);
            String output = "%d + %d = %d".formatted(left, right, sum);
            historyService.record(String.join(" ", tokens), output);
            return CommandResult.continueWith(output);
        } catch (IllegalArgumentException | ArithmeticException exception) {
            return error(exception.getMessage());
        }
    }

    private CommandResult history(String[] tokens) {
        if (tokens.length != 1) {
            return usage("history");
        }

        List<HistoryEntry> entries = historyService.snapshot();
        if (entries.isEmpty()) {
            return CommandResult.continueWith("No history.");
        }

        StringBuilder output = new StringBuilder();
        for (int index = 0; index < entries.size(); index++) {
            HistoryEntry entry = entries.get(index);
            if (!output.isEmpty()) {
                output.append(System.lineSeparator());
            }
            output.append(index + 1)
                    .append(". ")
                    .append(entry.command())
                    .append(" -> ")
                    .append(entry.result());
        }
        return CommandResult.continueWith(output.toString());
    }

    private CommandResult help(String[] tokens) {
        if (tokens.length != 1) {
            return usage("help");
        }
        return CommandResult.continueWith(HELP);
    }

    private CommandResult exit(String[] tokens) {
        if (tokens.length != 1) {
            return usage("exit");
        }
        return CommandResult.exit("Bye.");
    }

    private static String[] tokenize(String input) {
        if (input == null || input.isBlank()) {
            return new String[0];
        }
        return Arrays.stream(input.trim().split("\\s+"))
                .filter(token -> !token.isBlank())
                .toArray(String[]::new);
    }

    private static int parseInt(String token, String label) {
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(label + " must be an integer.", exception);
        }
    }

    private static CommandResult usage(String expected) {
        return error("usage: " + expected);
    }

    private static CommandResult error(String message) {
        return CommandResult.continueWith("ERROR: " + message);
    }
}
