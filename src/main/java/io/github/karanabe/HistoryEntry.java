package io.github.karanabe;

public record HistoryEntry(String command, String result) {

    public HistoryEntry {
        command = requireText(command, "command");
        result = requireText(result, "result");
    }

    private static String requireText(String value, String label) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " is required.");
        }
        return value;
    }
}
