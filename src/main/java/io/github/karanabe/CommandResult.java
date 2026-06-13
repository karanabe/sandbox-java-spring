package io.github.karanabe;

import java.util.Objects;

public record CommandResult(boolean exitRequested, String output) {

    public CommandResult {
        output = Objects.requireNonNull(output, "output");
    }

    public static CommandResult continueWith(String output) {
        return new CommandResult(false, output);
    }

    public static CommandResult exit(String output) {
        return new CommandResult(true, output);
    }
}
