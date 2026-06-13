package io.github.karanabe;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Scanner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(
        prefix = "app.cli",
        name = "enabled",
        havingValue = "true",
        matchIfMissing = true)
public final class ConsoleCliRunner implements ApplicationRunner {

    private final CommandProcessor commandProcessor;
    private final InputStream input;
    private final PrintStream output;

    @Autowired
    public ConsoleCliRunner(CommandProcessor commandProcessor) {
        this(commandProcessor, System.in, System.out);
    }

    ConsoleCliRunner(CommandProcessor commandProcessor, InputStream input, PrintStream output) {
        this.commandProcessor = Objects.requireNonNull(commandProcessor, "commandProcessor");
        this.input = Objects.requireNonNull(input, "input");
        this.output = Objects.requireNonNull(output, "output");
    }

    @Override
    public void run(ApplicationArguments args) {
        String[] sourceArgs = args.getSourceArgs();
        if (sourceArgs.length > 0) {
            print(commandProcessor.process(String.join(" ", sourceArgs)));
            return;
        }

        output.println("Type 'help' for commands.");
        Scanner scanner = new Scanner(input, StandardCharsets.UTF_8);
        while (true) {
            output.print("> ");
            output.flush();

            if (!scanner.hasNextLine()) {
                output.println();
                return;
            }

            CommandResult result = commandProcessor.process(scanner.nextLine());
            print(result);
            if (result.exitRequested()) {
                return;
            }
        }
    }

    private void print(CommandResult result) {
        if (!result.output().isBlank()) {
            output.println(result.output());
        }
    }
}
